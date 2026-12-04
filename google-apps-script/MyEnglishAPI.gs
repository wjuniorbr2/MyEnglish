const MY_ENGLISH_GENERAL_SHEET = "General";
const MY_ENGLISH_BUG_REPORT_SHEET = "Bug Reports";

const MY_ENGLISH_LAYOUT_NOTE = "myenglish-summary-layout-v3";
const MY_ENGLISH_HOMEWORK_SLOTS = 8;
const MY_ENGLISH_PRACTICE_SLOTS = 20;

const MY_ENGLISH_WRITTEN_FIRST_COLUMN = 2;
const MY_ENGLISH_LISTENING_FIRST_COLUMN =
  MY_ENGLISH_WRITTEN_FIRST_COLUMN + MY_ENGLISH_HOMEWORK_SLOTS;
const MY_ENGLISH_SPOKEN_FIRST_COLUMN =
  MY_ENGLISH_LISTENING_FIRST_COLUMN + MY_ENGLISH_HOMEWORK_SLOTS;
const MY_ENGLISH_PRACTICE_FIRST_COLUMN =
  MY_ENGLISH_SPOKEN_FIRST_COLUMN + MY_ENGLISH_HOMEWORK_SLOTS;
const MY_ENGLISH_SUMMARY_TOTAL_COLUMNS =
  MY_ENGLISH_PRACTICE_FIRST_COLUMN + MY_ENGLISH_PRACTICE_SLOTS - 1;

function summaryStudents_() {
  const names = JSON.parse(PropertiesService.getScriptProperties().getProperty("SUMMARY_STUDENTS") || "[]");
  if (!Array.isArray(names) || !names.length || names.some(name => typeof name !== "string" || !name.trim())) {
    throw new Error("Configure SUMMARY_STUDENTS in Script Properties");
  }
  const keys = names.map(name => normalizeSummaryText_(name).split(" ")[0]);
  if (new Set(keys).size !== keys.length) throw new Error("Summary roster needs distinct first names");
  return names;
}

const MY_ENGLISH_SUMMARY_TYPES = {
  "written homework": {
    firstColumn: MY_ENGLISH_WRITTEN_FIRST_COLUMN,
    slots: MY_ENGLISH_HOMEWORK_SLOTS,
    color: "#2E7D32"
  },
  "listening homework": {
    firstColumn: MY_ENGLISH_LISTENING_FIRST_COLUMN,
    slots: MY_ENGLISH_HOMEWORK_SLOTS,
    color: "#1565C0"
  },
  "spoken homework": {
    firstColumn: MY_ENGLISH_SPOKEN_FIRST_COLUMN,
    slots: MY_ENGLISH_HOMEWORK_SLOTS,
    color: "#C62828"
  },
  "written practice": {
    firstColumn: MY_ENGLISH_PRACTICE_FIRST_COLUMN,
    slots: MY_ENGLISH_PRACTICE_SLOTS,
    color: "#2E7D32"
  },
  "listening practice": {
    firstColumn: MY_ENGLISH_PRACTICE_FIRST_COLUMN,
    slots: MY_ENGLISH_PRACTICE_SLOTS,
    color: "#1565C0"
  },
  "spoken practice": {
    firstColumn: MY_ENGLISH_PRACTICE_FIRST_COLUMN,
    slots: MY_ENGLISH_PRACTICE_SLOTS,
    color: "#C62828"
  }
};

function doPost(e) {
  const lock = LockService.getScriptLock();
  let locked = false;

  try {
    lock.waitLock(30000);
    locked = true;

    const data = readMyEnglishRequest_(e);
    const type = normalizeSummaryText_(data.homeworkType);
    if (type === "bug report" || normalizeSummaryText_(data.reportType) === "bug report") {
      appendBugReport_(data, new Date());
    } else {
      if (!Object.prototype.hasOwnProperty.call(MY_ENGLISH_SUMMARY_TYPES, type) ||
          !/\d+/.test(data.lessonName) || !data.studentName || data.report.length > 49000) {
        throw new Error("Invalid activity report");
      }

      const completedAt = completionDate_(data);
      appendDetailedStudentReport_(data, completedAt);
      SpreadsheetApp.flush();
      updateWeeklyGeneralSummary_(data, completedAt);
    }

    SpreadsheetApp.flush();
    return jsonResponse_({ status: "success", submissionId: data.submissionId });
  } catch (error) {
    if (locked) {
      try {
        SpreadsheetApp.flush();
      } catch (flushError) {
        console.error(flushError.stack || String(flushError));
      }
    }
    console.error(error.stack || String(error));
    return jsonResponse_({ status: "error", message: "Report could not be recorded" });
  } finally {
    if (locked) lock.releaseLock();
  }
}

function completionDate_(data) {
  // Earlier releases did not send a completion timestamp.
  if (!data.completedAtMillis) return new Date();
  const millis = Number(data.completedAtMillis);
  if (!data.submissionId || !/^\d{1,15}$/.test(data.completedAtMillis) ||
      millis <= 0 || millis > Date.now() + 86400000) {
    throw new Error("Invalid completion timestamp");
  }
  return new Date(millis);
}

function doGet() {
  return jsonResponse_({
    status: "success",
    service: "MyEnglish report API",
    protocolVersion: 2
  });
}

function readMyEnglishRequest_(e) {
  const data = {};
  const params = e && e.parameter ? e.parameter : {};

  Object.keys(params).forEach(function(key) {
    data[key] = params[key];
  });

  const raw = e && e.postData && e.postData.contents
    ? String(e.postData.contents).trim()
    : "";

  if (raw.startsWith("{")) {
    const parsed = JSON.parse(raw);
    Object.keys(parsed).forEach(function(key) {
      data[key] = parsed[key];
    });
  }

  const submissionId = String(data.submissionId || "");
  if (submissionId && !/^[0-9a-f]{8}(-[0-9a-f]{4}){3}-[0-9a-f]{12}$/i.test(submissionId)) {
    throw new Error("Invalid submission ID");
  }
  return {
    submissionId,
    completedAtMillis: String(data.completedAtMillis || ""),
    studentName: String(data.studentName || "Unknown Student").trim(),
    lessonName: String(data.lessonName || "").trim(),
    homeworkType: String(
      data.homeworkType || data.reportType || ""
    ).trim(),
    reportType: String(data.reportType || "").trim(),
    scoreText: String(data.scoreText || "0 / 0").trim(),
    report: String(data.report || ""),
    currentScreen: String(data.currentScreen || "").trim(),
    bugText: String(data.bugText || data.report || "").trim()
  };
}

function jsonResponse_(value) {
  return ContentService
    .createTextOutput(JSON.stringify(value))
    .setMimeType(ContentService.MimeType.JSON);
}

function spreadsheet_() {
  const id = PropertiesService.getScriptProperties().getProperty("SPREADSHEET_ID");
  if (!id) throw new Error("Configure SPREADSHEET_ID in Script Properties");
  return SpreadsheetApp.openById(id);
}

function parseScore_(text) {
  const match = String(text || "").match(/(\d+)\s*\/\s*(\d+)/);

  return {
    correct: match ? Number(match[1]) : 0,
    total: match ? Number(match[2]) : 0
  };
}

function summarySection_(report) {
  return (String(report || "").split(/\n\s*\n/)[0] || "").trim();
}

function totalHints_(report) {
  const text = String(report || "");
  let match = summarySection_(text).match(
    /^(?:Total hints|Hints used):\s*(\d+)/im
  );

  if (match) return Number(match[1]);

  let total = 0;
  const regex = /^(?:Hints used|hints)\s*(?:=|:)\s*(\d+)/gim;

  while ((match = regex.exec(text)) !== null) {
    total += Number(match[1] || 0);
  }

  return total;
}

function totalPlays_(report, type) {
  const text = String(report || "");
  let match = summarySection_(text).match(
    /^(?:Total plays|Times played|Times heard):\s*(\d+)/im
  );

  if (match) return Number(match[1]);

  let total = 0;
  const regex = /^(?:Plays|plays|Times heard)\s*(?:=|:)\s*(\d+)/gim;

  while ((match = regex.exec(text)) !== null) {
    total += Number(match[1] || 0);
  }

  return normalizeSummaryText_(type).includes("written") ? 0 : total;
}

function phrasesPracticed_(report, fallback) {
  const match = String(report || "").match(
    /^Phrases practiced:\s*(\d+)/im
  );

  return match ? Number(match[1]) : Number(fallback || 0);
}

function safeSheetName_(name) {
  return (
    String(name || "Unknown Student")
      .trim()
      .replace(/[\\\/\?\*\[\]:]/g, "")
      .substring(0, 90) ||
    "Unknown Student"
  );
}

function studentSheet_(studentName) {
  const book = spreadsheet_();
  const name = safeSheetName_(studentName);
  if ([MY_ENGLISH_GENERAL_SHEET, MY_ENGLISH_BUG_REPORT_SHEET]
      .some(reserved => reserved.toLowerCase() === name.toLowerCase())) {
    throw new Error("Student name conflicts with a reserved sheet");
  }
  let sheet = book.getSheetByName(name);

  if (!sheet) sheet = book.insertSheet(name);

  ensureStudentHeaders_(sheet);
  return sheet;
}

function ensureStudentHeaders_(sheet) {
  const headers = [
    "Timestamp",
    "Lesson ID",
    "Homework Title",
    "Correct",
    "Total",
    "Hints Used",
    "Answers",
    "Times Played"
  ];

  if (sheet.getLastRow() === 0) {
    sheet.getRange(1, 1, 1, headers.length).setValues([headers]);
  } else {
    const current = sheet
      .getRange(1, 1, 1, headers.length)
      .getDisplayValues()[0];

    if (current[0] !== "Timestamp" || current[1] !== "Lesson ID") {
      sheet.insertRowBefore(1);
      sheet.getRange(1, 1, 1, headers.length).setValues([headers]);
    } else {
      headers.forEach(function(header, index) {
        if (!current[index]) {
          sheet.getRange(1, index + 1).setValue(header);
        }
      });
    }
  }

  sheet.getRange(1, 1, 1, headers.length)
    .setFontWeight("bold")
    .setBackground("#D9EAF7")
    .setHorizontalAlignment("center")
    .setVerticalAlignment("middle");

  sheet.setFrozenRows(1);
}

function sheetText_(value) {
  return String(value).startsWith("=") ? "'" + value : value;
}

function appendDetailedStudentReport_(data, completedAt) {
  const sheet = studentSheet_(data.studentName);
  const lastColumn = sheet.getLastColumn();
  const headers = sheet.getRange(1, 1, 1, lastColumn).getDisplayValues()[0];
  let idColumn = headers.indexOf("Submission ID") + 1;
  if (!idColumn) {
    idColumn = lastColumn + 1;
    if (idColumn > sheet.getMaxColumns()) sheet.insertColumnAfter(lastColumn);
    sheet.getRange(1, idColumn).setValue("Submission ID");
  }
  if (idColumn <= 8) throw new Error("Submission ID column conflicts with report fields");

  const lastRow = sheet.getLastRow();
  const existing = data.submissionId && lastRow > 1
    ? sheet.getRange(2, idColumn, lastRow - 1, 1).createTextFinder(data.submissionId)
        .matchEntireCell(true).findNext()
    : null;
  const row = existing ? existing.getRow() : lastRow + 1;

  if (!existing) {
    const score = parseScore_(data.scoreText);
    const values = [
      completedAt, sheetText_(data.lessonName), sheetText_(data.homeworkType),
      score.correct, score.total, totalHints_(data.report), sheetText_(data.report),
      totalPlays_(data.report, data.homeworkType)
    ];
    while (values.length < idColumn) values.push("");
    values[idColumn - 1] = data.submissionId;
    if (row > sheet.getMaxRows()) sheet.insertRowAfter(lastRow);
    sheet.getRange(row, 1, 1, values.length).setValues([values]);
  }

  sheet.getRange(row, 1).setNumberFormat("yyyy-mm-dd hh:mm:ss");
  sheet.getRange(row, 7).setWrap(true);
  if (lastRow === 1) {
    sheet.autoResizeColumns(1, 6);
    sheet.setColumnWidth(7, 560);
    sheet.setColumnWidth(8, 110);
  }
}

function appendBugReport_(data, submittedAt) {
  const book = spreadsheet_();
  let sheet = book.getSheetByName(MY_ENGLISH_BUG_REPORT_SHEET);

  if (!sheet) {
    sheet = book.insertSheet(MY_ENGLISH_BUG_REPORT_SHEET);
  }

  if (sheet.getLastRow() === 0) {
    sheet.getRange(1, 1, 1, 6).setValues([[
      "Timestamp",
      "Student Name",
      "Lesson ID",
      "Current Screen",
      "Report Type",
      "Bug Text"
    ]])
      .setFontWeight("bold")
      .setBackground("#F4CCCC");

    sheet.setFrozenRows(1);
  }

  sheet.appendRow([
    submittedAt,
    sheetText_(data.studentName),
    sheetText_(data.lessonName),
    sheetText_(data.currentScreen),
    "Bug report",
    sheetText_(data.bugText)
  ]);

  const row = sheet.getLastRow();

  sheet.getRange(row, 1).setNumberFormat("yyyy-mm-dd hh:mm:ss");
  sheet.getRange(row, 6).setWrap(true);
  sheet.setColumnWidth(6, 560);
}

function normalizeSummaryText_(value) {
  return String(value || "")
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .toLowerCase()
    .replace(/[^a-z0-9]+/g, " ")
    .trim()
    .replace(/\s+/g, " ");
}

function summaryWeek_(date, timeZone) {
  const year = Number(Utilities.formatDate(date, timeZone, "yyyy"));
  const month = Number(Utilities.formatDate(date, timeZone, "MM"));
  const day = Number(Utilities.formatDate(date, timeZone, "dd"));
  const local = new Date(Date.UTC(year, month - 1, day));
  const start = new Date(local.getTime());

  start.setUTCDate(start.getUTCDate() - local.getUTCDay());

  const end = new Date(start.getTime());
  end.setUTCDate(end.getUTCDate() + 6);

  return {
    key: Utilities.formatDate(start, "UTC", "yyyy-MM-dd"),
    title: weekTitle_(start, end)
  };
}

function weekTitle_(start, end) {
  const months = [
    "January", "February", "March", "April", "May", "June",
    "July", "August", "September", "October", "November", "December"
  ];

  return (
    months[start.getUTCMonth()] + " " + ordinal_(start.getUTCDate()) +
    " to " +
    months[end.getUTCMonth()] + " " + ordinal_(end.getUTCDate())
  );
}

function ordinal_(day) {
  if (day % 100 >= 11 && day % 100 <= 13) return day + "th";
  if (day % 10 === 1) return day + "st";
  if (day % 10 === 2) return day + "nd";
  if (day % 10 === 3) return day + "rd";
  return day + "th";
}

function generalSheet_(book) {
  let sheet = book.getSheetByName(MY_ENGLISH_GENERAL_SHEET);

  if (!sheet) {
    sheet = book.insertSheet(MY_ENGLISH_GENERAL_SHEET, 0);
    sheet.setHiddenGridlines(true);
  }

  return sheet;
}

function weekBlocks_(sheet) {
  const lastRow = sheet.getLastRow();
  if (!lastRow) return [];
  return sheet.getRange(1, 1, lastRow, 1).getNotes().flatMap(function(notes, index) {
    const match = notes[0].match(/^myenglish-week:(\d{4}-\d{2}-\d{2})$/);
    return match ? [{ key: match[1], row: index + 1 }] : [];
  });
}

// Run from the Apps Script editor, first on a copy of the workbook.
function reorderGeneralWeeks() {
  const lock = LockService.getScriptLock();
  lock.waitLock(30000);
  try {
    const sheet = spreadsheet_().getSheetByName(MY_ENGLISH_GENERAL_SHEET);
    if (!sheet) return;
    const height = summaryStudents_().length + 3;
    const blocks = weekBlocks_(sheet);
    if (blocks.length < 2) return;
    if (new Set(blocks.map(block => block.key)).size !== blocks.length ||
        blocks.some((block, index) =>
          (index > 0 && block.row !== blocks[index - 1].row + height) ||
          block.row + height - 1 > sheet.getMaxRows() ||
          !sheet.getRange(block.row + height - 1, 1, 1, sheet.getLastColumn()).isBlank()
        )) {
      throw new Error("General has an unexpected weekly layout; inspect before reordering");
    }

    const sorted = [...blocks].sort((a, b) => b.key.localeCompare(a.key));
    sorted.forEach(function(block, index) {
      const destination = blocks[0].row + index * height;
      const current = weekBlocks_(sheet).find(candidate => candidate.key === block.key).row;
      if (current !== destination) {
        sheet.moveRows(sheet.getRange(current, 1, height, 1), destination);
        SpreadsheetApp.flush();
      }
    });
  } finally {
    lock.releaseLock();
  }
}

function weekBlockRow_(sheet, week, students) {
  const blocks = weekBlocks_(sheet);
  const existing = blocks.find(block => block.key === week.key);
  if (existing) return existing.row;

  const height = students.length + 3;
  const older = blocks.find(block => block.key < week.key);
  const row = older ? older.row
    : blocks.length ? blocks[blocks.length - 1].row + height
    : sheet.getLastRow() ? sheet.getLastRow() + 2 : 1;

  if (row <= sheet.getMaxRows()) {
    sheet.insertRowsBefore(row, height);
  } else {
    sheet.insertRowsAfter(sheet.getMaxRows(), row + height - 1 - sheet.getMaxRows());
  }
  sheet.getRange(row + 1, 1).setNote("myenglish-building-week:" + week.key);
  sheet.getRange(row, 1).setValue(week.title).setNote("myenglish-week:" + week.key);
  return row;
}

function ensureWeekLayout_(sheet, titleRow, week, students) {
  const columns = sheet.getMaxColumns();
  if (columns < MY_ENGLISH_SUMMARY_TOTAL_COLUMNS) {
    sheet.insertColumnsAfter(columns, MY_ENGLISH_SUMMARY_TOTAL_COLUMNS - columns);
  }

  const title = sheet.getRange(
    titleRow,
    1,
    1,
    MY_ENGLISH_SUMMARY_TOTAL_COLUMNS
  );

  title.breakApart();
  title.merge();
  title.setValue(week.title)
    .setNote("myenglish-week:" + week.key)
    .setFontWeight("bold")
    .setFontSize(13)
    .setHorizontalAlignment("center")
    .setVerticalAlignment("middle")
    .setBackground("#0D3D7A")
    .setFontColor("#FFFFFF");

  sheet.setRowHeight(titleRow, 32);

  const headerRow = titleRow + 1;
  const header = sheet.getRange(
    headerRow,
    1,
    1,
    MY_ENGLISH_SUMMARY_TOTAL_COLUMNS
  );

  header.breakApart();
  header.clearContent();

  sheet.getRange(headerRow, 1).setValue("Student");

  const writtenHeader = sheet.getRange(
    headerRow,
    MY_ENGLISH_WRITTEN_FIRST_COLUMN,
    1,
    MY_ENGLISH_HOMEWORK_SLOTS
  );
  writtenHeader.merge().setValue("Written homework");

  const listeningHeader = sheet.getRange(
    headerRow,
    MY_ENGLISH_LISTENING_FIRST_COLUMN,
    1,
    MY_ENGLISH_HOMEWORK_SLOTS
  );
  listeningHeader.merge().setValue("Listening homework");

  const spokenHeader = sheet.getRange(
    headerRow,
    MY_ENGLISH_SPOKEN_FIRST_COLUMN,
    1,
    MY_ENGLISH_HOMEWORK_SLOTS
  );
  spokenHeader.merge().setValue("Spoken homework");

  const practiceHeader = sheet.getRange(
    headerRow,
    MY_ENGLISH_PRACTICE_FIRST_COLUMN,
    1,
    MY_ENGLISH_PRACTICE_SLOTS
  );
  practiceHeader.merge().setValue("Practices");

  header
    .setFontWeight("bold")
    .setHorizontalAlignment("center")
    .setVerticalAlignment("middle")
    .setWrap(true)
    .setBackground("#D9EAF7");

  sheet.setRowHeight(headerRow, 38);

  const startRow = titleRow + 2;
  const body = sheet.getRange(
    startRow,
    1,
    students.length,
    MY_ENGLISH_SUMMARY_TOTAL_COLUMNS
  );

  body
    .setVerticalAlignment("middle")
    .setWrap(true)
    .setBorder(
      true,
      true,
      true,
      true,
      true,
      true,
      "#B7C9D6",
      SpreadsheetApp.BorderStyle.SOLID
    );

  students.forEach(function(student, index) {
    const row = startRow + index;

    sheet.getRange(row, 1)
      .setValue(sheetText_(student))
      .setFontWeight("bold");

    sheet.setRowHeight(row, 40);
  });

  sheet.setColumnWidth(1, 125);

  for (
    let column = 2;
    column <= MY_ENGLISH_SUMMARY_TOTAL_COLUMNS;
    column++
  ) {
    sheet.setColumnWidth(column, 38);
  }
  sheet.getRange(headerRow, 1).setNote(MY_ENGLISH_LAYOUT_NOTE);
}

function updateWeeklyGeneralSummary_(data, completedAt) {
  const students = summaryStudents_();
  const type = normalizeSummaryText_(data.homeworkType);
  const studentKey = normalizeSummaryText_(data.studentName).split(" ")[0];
  if (!students.some(name => normalizeSummaryText_(name).split(" ")[0] === studentKey)) return;

  const lesson = Number(data.lessonName.match(/\d+/)[0]);
  const book = spreadsheet_();
  const timeZone = book.getSpreadsheetTimeZone();
  const week = summaryWeek_(completedAt, timeZone);
  const sheet = generalSheet_(book);
  const titleRow = weekBlockRow_(sheet, week, students);
  const headerCell = sheet.getRange(titleRow + 1, 1);
  if (headerCell.getNote() === "myenglish-building-week:" + week.key) {
    ensureWeekLayout_(sheet, titleRow, week, students);
  }

  const studentNames = sheet.getRange(titleRow + 2, 1, students.length, 1).getDisplayValues();
  const index = studentNames.findIndex(row =>
    normalizeSummaryText_(row[0]).split(" ")[0] === studentKey);
  if (index < 0) throw new Error("Student row is missing from week " + week.key);

  const currentConfig = MY_ENGLISH_SUMMARY_TYPES[type];
  // Historical blocks use one slot per homework type. Keep the original layout.
  const legacyColumns = { "written homework": 2, "listening homework": 3, "spoken homework": 4 };
  const config = headerCell.getNote() === MY_ENGLISH_LAYOUT_NOTE
    ? currentConfig
    : { firstColumn: legacyColumns[type] || 5, slots: legacyColumns[type] ? 1 : 20,
        color: currentConfig.color };

  const note = hoverNote_(data.studentName, data.lessonName, data.homeworkType, completedAt, timeZone,
    data.scoreText, data.report);
  addActivityMarker_(sheet, titleRow + 2 + index, config, lesson, note,
    data.submissionId || Utilities.getUuid());
}

function hoverNote_(
  studentName,
  lessonName,
  homeworkType,
  submittedAt,
  timeZone,
  scoreText,
  report
) {
  const score = parseScore_(scoreText);
  const type = normalizeSummaryText_(homeworkType);
  const plays = type.includes("written")
    ? "0 (no audio)"
    : String(totalPlays_(report, homeworkType));

  return [
    "Student: " + studentName,
    "Lesson: " + lessonName,
    "Activity: " + homeworkType,
    "Phrases practiced: " + phrasesPracticed_(report, score.total),
    "Correct answers: " + score.correct + " / " + score.total,
    "Times played: " + plays,
    "Hints used: " + totalHints_(report),
    "Completed: " +
      Utilities.formatDate(
        submittedAt,
        timeZone,
        "yyyy-MM-dd HH:mm:ss"
      )
  ].join("\n");
}

function addActivityMarker_(sheet, row, config, lesson, note, submissionId) {
  const range = sheet.getRange(row, config.firstColumn, 1, config.slots);
  const values = range.getDisplayValues()[0];
  const notes = range.getNotes()[0];
  const formulas = range.getFormulas()[0];
  const markerId = "Submission ID: " + submissionId;
  const existing = notes.findIndex(text => text.split("\n").includes(markerId));
  if (existing >= 0) {
    if (!values[existing] && !formulas[existing]) {
      setSingleMarker_(sheet.getRange(row, config.firstColumn + existing), lesson, config.color);
    }
    return;
  }

  const free = values.findIndex((value, index) => !value && !notes[index] && !formulas[index]);
  const offset = free >= 0 ? free : config.slots - 1;
  const cell = sheet.getRange(row, config.firstColumn + offset);
  const entry = note + "\n" + markerId;
  if (free >= 0) {
    // Reserve the cell by ID before writing its visible marker.
    cell.setNote(entry);
    SpreadsheetApp.flush();
    setSingleMarker_(cell, lesson, config.color);
  } else {
    cell.setNote([notes[offset], "Additional submission:\n" + entry].filter(Boolean).join("\n\n"));
  }
}

function setSingleMarker_(cell, lesson, color) {
  const marker = circledNumber_(lesson);
  const style = SpreadsheetApp.newTextStyle()
    .setForegroundColor(color)
    .setBold(true)
    .setFontSize(16)
    .build();

  const rich = SpreadsheetApp.newRichTextValue()
    .setText(marker)
    .setTextStyle(0, marker.length, style)
    .build();

  cell.setRichTextValue(rich)
    .setHorizontalAlignment("center")
    .setVerticalAlignment("middle")
    .setWrap(false);
}

function circledNumber_(number) {
  const values = [
    "",
    "①", "②", "③", "④", "⑤", "⑥", "⑦", "⑧", "⑨", "⑩",
    "⑪", "⑫", "⑬", "⑭", "⑮", "⑯", "⑰", "⑱", "⑲", "⑳",
    "㉑", "㉒", "㉓", "㉔", "㉕", "㉖", "㉗", "㉘", "㉙", "㉚",
    "㉛", "㉜", "㉝", "㉞", "㉟", "㊱", "㊲", "㊳", "㊴", "㊵",
    "㊶", "㊷", "㊸", "㊹", "㊺", "㊻", "㊼", "㊽", "㊾", "㊿"
  ];

  return number >= 1 && number < values.length
    ? values[number]
    : "(" + number + ")";
}
