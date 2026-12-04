const { test } = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const vm = require("node:vm");
const { randomUUID } = require("node:crypto");

class Sheet {
  constructor() {
    this.rows = Array.from({ length: 100 }, () => []);
    this.columns = 45;
  }

  cell(row, column) {
    return this.rows[row - 1][column - 1] ??= { value: "", note: "", formula: "" };
  }

  getRange(row, column, height = 1, width = 1) {
    const cells = Array.from({ length: height }, (_, y) =>
      Array.from({ length: width }, (_, x) => this.cell(row + y, column + x)));
    const cell = cells[0][0];
    const display = entry => String(entry.value);
    const range = {
      getDisplayValue: () => display(cell),
      getDisplayValues: () => cells.map(line => line.map(display)),
      getNotes: () => cells.map(line => line.map(entry => entry.note)),
      getNote: () => cell.note,
      getFormulas: () => cells.map(line => line.map(entry => entry.formula)),
      isBlank: () => cells.flat().every(entry => !entry.value && !entry.formula),
      setValue: value => { cell.value = value; return range; },
      setNote: note => { cell.note = note; return range; },
      setValues: values => {
        values.forEach((line, y) => line.forEach((value, x) => { cells[y][x].value = value; }));
        return range;
      },
      setRichTextValue: rich => {
        if (this.failMarker) {
          this.failMarker = false;
          throw Error("QA marker failure after reservation");
        }
        cell.value = rich.text;
        cell.color = rich.color;
        return range;
      },
      clearContent: () => {
        cells.flat().forEach(entry => { entry.value = ""; });
        return range;
      },
      createTextFinder: value => ({
        matchEntireCell() {
          return { findNext: () => {
            const offset = cells.findIndex(line => line[0].value === value);
            return offset < 0 ? null : { getRow: () => row + offset };
          } };
        }
      }),
      row,
      height
    };
    for (const method of ["setFontWeight", "setFontSize", "setNumberFormat", "setWrap", "setBorder",
      "setBackground", "setFontColor", "breakApart", "merge", "setVerticalAlignment",
      "setHorizontalAlignment"]) {
      range[method] = () => range;
    }
    return range;
  }

  getLastRow() {
    return this.rows.findLastIndex(row => row.some(cell => cell.value !== "" || cell.formula)) + 1;
  }

  getLastColumn() {
    return Math.max(...this.rows.map(row => row.findLastIndex(cell =>
      cell && (cell.value !== "" || cell.formula)) + 1));
  }

  getMaxRows() { return this.rows.length; }
  getMaxColumns() { return this.columns; }
  insertRowsBefore(row, count) {
    this.rows.splice(row - 1, 0, ...Array.from({ length: count }, () => []));
  }
  insertRowsAfter(row, count) { this.insertRowsBefore(row + 1, count); }
  moveRows(range, destination) {
    const moved = this.rows.splice(range.row - 1, range.height);
    this.rows.splice(destination - 1, 0, ...moved);
  }
  setFrozenRows() {}
  setHiddenGridlines() {}
  setRowHeight() {}
  setColumnWidth() {}
  autoResizeColumns() {}
}

function fixture() {
  const sheets = new Map();
  const errors = [];
  const book = {
    getSheetByName: name => sheets.get(name),
    insertSheet: name => {
      const sheet = new Sheet();
      sheets.set(name, sheet);
      return sheet;
    },
    getSpreadsheetTimeZone: () => "America/Sao_Paulo"
  };
  const styled = () => {
    const builder = {
      setForegroundColor: color => { builder.color = color; return builder; },
      setText: text => { builder.text = text; return builder; },
      setTextStyle: (_, __, style) => builder.setForegroundColor(style.color),
      setBold: () => builder,
      setFontSize: () => builder,
      build: () => builder
    };
    return builder;
  };
  const properties = { SPREADSHEET_ID: "qa-workbook", SUMMARY_STUDENTS: '["QA Test"]' };
  const api = vm.createContext({
    console: { error: error => errors.push(error) },
    LockService: { getScriptLock: () => ({ waitLock() {}, releaseLock() {} }) },
    PropertiesService: { getScriptProperties: () => ({ getProperty: key => properties[key] }) },
    ContentService: { MimeType: { JSON: "JSON" }, createTextOutput: content => ({
      setMimeType: () => JSON.parse(content)
    }) },
    SpreadsheetApp: { openById: id => {
      assert.equal(id, "qa-workbook");
      return book;
    }, flush() {}, newTextStyle: styled, newRichTextValue: styled, BorderStyle: { SOLID: 1 } },
    Utilities: { getUuid: randomUUID, formatDate: (date, timeZone, pattern) => {
      const parts = Object.fromEntries(new Intl.DateTimeFormat("en-GB", {
        timeZone, year: "numeric", month: "2-digit", day: "2-digit",
        hour: "2-digit", minute: "2-digit", second: "2-digit", hourCycle: "h23"
      }).formatToParts(date).map(part => [part.type, part.value]));
      return pattern.replace(/yyyy|MM|dd|HH|mm|ss/g, token =>
        parts[{ yyyy: "year", MM: "month", dd: "day", HH: "hour", mm: "minute", ss: "second" }[token]]);
    } }
  });
  vm.runInContext(fs.readFileSync(`${__dirname}/MyEnglishAPI.gs`, "utf8"), api);
  function post(data) { return api.doPost({ parameter: data }); }
  function report(homeworkType, lesson, timestamp) {
    return { studentName: "QA Test", lessonName: `Lesson ${lesson}`, homeworkType,
      completedAtMillis: String(Date.parse(timestamp)),
      scoreText: "1 / 1", report: "QA synthetic report", submissionId: randomUUID() };
  }
  return { book, api, errors, post, report };
}

test("reports all activity types once, placing late submissions in their completion weeks", () => {
  const { book, post, report, errors } = fixture();
  const cases = [
    ["Written practice", 8, "2026-11-27T00:00:00Z"],
    ["Listening practice", 8, "2026-12-03T00:00:00Z"],
    ["Spoken practice", 5, "2026-11-29T01:00:00Z"], // Still Saturday in Sao Paulo.
    ["Written homework", 8, "2026-11-15T15:00:00Z"],
    ["Listening homework", 5, "2026-12-03T00:15:00Z"],
    ["Spoken homework", 4, "2026-12-03T00:30:00Z"]
  ];
  const data = cases.map(args => report(...args));
  for (const entry of data) {
    for (let attempt = 0; attempt < 2; attempt++) {
      assert.deepEqual(post(entry), { status: "success", submissionId: entry.submissionId }, errors.at(-1));
    }
  }
  const student = book.getSheetByName("QA Test");
  assert.equal(student.getLastRow(), cases.length + 1);
  assert.equal(student.cell(4, 1).value.toISOString(), cases[2][2].replace("Z", ".000Z"));
  const summary = book.getSheetByName("General");
  assert.deepEqual([1, 5, 9].map(row => summary.cell(row, 1).note),
    ["myenglish-week:2026-11-29", "myenglish-week:2026-11-22", "myenglish-week:2026-11-15"]);
  assert.deepEqual([summary.cell(3, 26).color, summary.cell(7, 26).color, summary.cell(7, 27).color],
    ["#1565C0", "#2E7D32", "#C62828"]);
  const notes = summary.rows.flat().map(cell => cell.note);
  for (const entry of data) {
    assert.equal(notes.flatMap(note => note.split("\n")).filter(line =>
      line === `Submission ID: ${entry.submissionId}`).length, 1);
  }
});

test("a partial sheet failure rejects the report and retry completes it without duplicates", () => {
  const { book, post, report } = fixture();
  const summary = book.insertSheet("General");
  summary.failMarker = true;
  const entry = report("Spoken practice", 8, "2026-12-03T00:00:00Z");
  assert.equal(post(entry).status, "error");
  assert.equal(book.getSheetByName("QA Test").getLastRow(), 2);
  assert.equal(summary.cell(3, 26).value, "");
  assert.match(summary.cell(3, 26).note, new RegExp(entry.submissionId));
  assert.deepEqual(post(entry), { status: "success", submissionId: entry.submissionId });
  assert.equal(book.getSheetByName("QA Test").getLastRow(), 2);
  assert.equal(summary.cell(3, 26).value, "⑧");
  assert.equal(summary.cell(3, 27).value, "");
});

test("moves historical blocks as whole rows and preserves old cells, notes, and formulas", () => {
  const { book, api, post, report } = fixture();
  const summary = book.insertSheet("General");
  for (const [row, key] of [[1, "2026-11-15"], [5, "2026-11-22"]]) {
    summary.getRange(row, 1).setValue(key).setNote(`myenglish-week:${key}`);
    summary.getRange(row + 2, 1).setValue("QA Test");
    summary.getRange(row + 2, 2).setValue("⑤").setNote("Historical note");
    summary.cell(row + 2, 2).color = "#2E7D32";
    summary.cell(row + 2, 45).formula = "=COUNT(B3:C3)";
  }
  summary.cell(9, 1).value = "Totals";
  summary.cell(9, 2).formula = "=SUM(B3,B7)";
  api.reorderGeneralWeeks();
  api.reorderGeneralWeeks();
  assert.equal(summary.cell(1, 1).note, "myenglish-week:2026-11-22");
  assert.equal(summary.cell(5, 1).note, "myenglish-week:2026-11-15");
  assert.equal(summary.cell(7, 2).value, "⑤");
  assert.equal(summary.cell(7, 2).color, "#2E7D32");
  assert.ok(summary.cell(7, 45).formula);
  assert.equal(summary.cell(9, 1).value, "Totals");
  assert.ok(summary.cell(9, 2).formula);
  const late = report("Written homework", 8, "2026-11-15T15:00:00Z");
  assert.equal(post(late).status, "success");
  assert.equal(post(late).status, "success");
  assert.equal(summary.cell(7, 2).value, "⑤");
  assert.ok(summary.cell(7, 2).note.startsWith("Historical note"));
  assert.equal(summary.cell(7, 2).note.split(late.submissionId).length, 2);
});
