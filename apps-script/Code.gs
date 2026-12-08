// Google Apps Script backend for the Java Hands-On Labs tracker.
//
// Set up (once):
//   1. Open the tracker sheet > Extensions > Apps Script. Delete the default code, paste in this file, save.
//   2. Pick "setup" in the function menu and click Run. Allow the permissions.
//      It creates/repairs the Progress and Dashboard tabs (safe to run again: it never deletes progress).
//   3. Deploy > New deployment > type: Web app. Execute as: Me. Who has access: Anyone. Copy the /exec URL.
//   4. Paste the URL into the labs page (the "Connect sheet" button), or run:
//        python check.py connect <the /exec URL>
//
// Passphrase: Project Settings > Script properties > ACCESS_KEY. Reading progress is open (the public labs page
// shows it on any phone or browser), but every change must send the key, so a stranger with the URL can only look.
// check.py has the key in config.js (never published); on the page, enter it under "Connect sheet" to tick there.
//
// After changing this file: Deploy > Manage deployments > Edit (pencil) > Version: New version > Deploy.
//
// Tabs:
//   Progress   one row per exercise (100 rows). Status is "Done" or "Not started". You can edit it by hand.
//   Dashboard  formulas only: overall progress bar, per-lab progress, what's next.

const PROGRESS_HEADERS = ['ID', 'Lab', 'Topic', 'Exercise', 'Title', 'Level', 'File', 'Status', 'Completed On', 'Source', 'Updated At'];
const COL = {}; PROGRESS_HEADERS.forEach((h, i) => { COL[h] = i + 1; });
const ID_RE = /^L(\d{2})E([1-5])$/;

// ---------- web app ----------

function doGet(e) {
  const p = (e && e.parameter) || {};
  return respond(p, false, (q) => {
    switch (q.action || 'getData') {
      case 'getData': return getData();
      case 'ping': return { success: true };
      default: return { success: false, error: 'Unknown action' };
    }
  });
}

// Writes come as POST with a JSON text body (text/plain, so the browser sends no CORS preflight)
function doPost(e) {
  let body = {};
  try { body = JSON.parse((e.postData && e.postData.contents) || '{}'); } catch (err) { /* handled below */ }
  return respond(body, true, (p) => {
    switch (p.action) {
      case 'set': return withLock(() => setItems(p.items || [], p.source || 'page'));
      default: return { success: false, error: 'Unknown action' };
    }
  });
}

function respond(p, needsKey, fn) {
  let out;
  try {
    const key = PropertiesService.getScriptProperties().getProperty('ACCESS_KEY');
    if (needsKey && key && String(p.key || '') !== key) out = { success: false, error: 'locked' };
    else out = fn(p);
  } catch (err) {
    out = { success: false, error: String((err && err.message) || err) };
  }
  const json = JSON.stringify(out);
  if (p.callback && /^[\w.]+$/.test(p.callback)) {
    return ContentService.createTextOutput(p.callback + '(' + json + ')').setMimeType(ContentService.MimeType.JAVASCRIPT);
  }
  return ContentService.createTextOutput(json).setMimeType(ContentService.MimeType.JSON);
}

function withLock(fn) {
  const lock = LockService.getScriptLock();
  lock.waitLock(20000);
  try { return fn(); } finally { lock.releaseLock(); }
}

// ---------- data ----------

function progressSheet() {
  const ss = SpreadsheetApp.getActiveSpreadsheet();
  let sh = ss.getSheetByName('Progress');
  if (!sh) {
    sh = ss.insertSheet('Progress', 0);
  }
  const have = sh.getRange(1, 1, 1, PROGRESS_HEADERS.length).getValues()[0].map(String);
  if (PROGRESS_HEADERS.some((h, i) => have[i] !== h)) {
    sh.getRange(1, 1, 1, PROGRESS_HEADERS.length).setValues([PROGRESS_HEADERS]).setFontWeight('bold');
    sh.setFrozenRows(1);
  }
  return sh;
}

function tz() {
  return SpreadsheetApp.getActiveSpreadsheet().getSpreadsheetTimeZone() || 'America/Chicago';
}

function fmtDate(v) {
  if (v instanceof Date) return Utilities.formatDate(v, tz(), 'yyyy-MM-dd');
  return String(v || '');
}

function getData() {
  const sh = progressSheet();
  const last = sh.getLastRow();
  const done = {};
  let total = 0;
  if (last >= 2) {
    sh.getRange(2, 1, last - 1, PROGRESS_HEADERS.length).getValues().forEach((r) => {
      const id = String(r[0]).trim();
      if (!ID_RE.test(id)) return;
      total++;
      if (String(r[COL.Status - 1]).trim().toLowerCase() === 'done') done[id] = fmtDate(r[COL['Completed On'] - 1]) || 'yes';
    });
  }
  return { success: true, done: done, total: total };
}

// items: [{id, done (bool), topic?, title?, level?, file?}]
function setItems(items, source) {
  const sh = progressSheet();
  const last = sh.getLastRow();
  const ids = last >= 2 ? sh.getRange(2, 1, last - 1, 1).getValues().map((r) => String(r[0]).trim()) : [];
  const now = new Date();
  const today = Utilities.formatDate(now, tz(), 'yyyy-MM-dd');
  const stamp = Utilities.formatDate(now, tz(), 'yyyy-MM-dd HH:mm');
  let changed = 0;
  items.forEach((it) => {
    const id = String(it.id || '').trim();
    const m = ID_RE.exec(id);
    if (!m) return;
    let row = ids.indexOf(id) + 2;
    if (row < 2) { // a row nobody created yet: add it
      row = sh.getLastRow() + 1;
      ids.push(id);
      sh.getRange(row, 1, 1, 8).setValues([[id, Number(m[1]), it.topic || '', Number(m[2]), it.title || '', it.level || '', it.file || '', 'Not started']]);
    }
    const status = it.done ? 'Done' : 'Not started';
    const cur = sh.getRange(row, COL.Status, 1, 2).getValues()[0];
    if (String(cur[0]) === status) return;
    sh.getRange(row, COL.Status, 1, 4).setValues([[status, it.done ? (fmtDate(cur[1]) || today) : '', source, stamp]]);
    changed++;
  });
  if (changed) sortProgress(sh);
  const out = getData();
  out.changed = changed;
  return out;
}

function sortProgress(sh) {
  const last = sh.getLastRow();
  if (last > 2) sh.getRange(2, 1, last - 1, PROGRESS_HEADERS.length).sort({ column: 1, ascending: true });
}

// ---------- one-time setup (safe to re-run) ----------

function setup() {
  const sh = progressSheet();
  sh.getRange('H2:H').setDataValidation(
    SpreadsheetApp.newDataValidation().requireValueInList(['Not started', 'Done'], true).build());
  sortProgress(sh);
  buildDashboard();
}

function buildDashboard() {
  const ss = SpreadsheetApp.getActiveSpreadsheet();
  const sh = ss.getSheetByName('Dashboard') || ss.insertSheet('Dashboard');
  sh.clear();
  const top = [
    ['Java Hands-On Labs: progress', ''],
    ['Exercises done', '=COUNTIF(Progress!H2:H,"Done")'],
    ['Exercises total', '=COUNTA(Progress!A2:A)'],
    ['Remaining', '=B3-B2'],
    ['Percent', '=IF(B3=0,0,B2/B3)'],
    ['Progress bar', '=SPARKLINE(B2,{"charttype","bar";"max",MAX(B3,1);"color1","#16a34a"})'],
    ['Up next', '=IFERROR(INDEX(FILTER(Progress!A2:A&"  "&Progress!E2:E,Progress!H2:H<>"Done",Progress!A2:A<>""),1),"All done!")'],
    ['Last activity', '=IF(COUNT(Progress!I2:I)=0,"",MAX(Progress!I2:I))'],
  ];
  sh.getRange(1, 1, top.length, 2).setValues(top);
  sh.getRange('A1').setFontSize(16).setFontWeight('bold');
  sh.getRange('B5').setNumberFormat('0%');
  sh.getRange('B8').setNumberFormat('yyyy-mm-dd');
  const head = [['Lab', 'Topic', 'Done', 'Remaining', 'Progress']];
  sh.getRange(10, 1, 1, 5).setValues(head).setFontWeight('bold');
  const rows = [];
  for (let n = 1; n <= 20; n++) {
    const r = 10 + n;
    rows.push([n,
      '=IFERROR(INDEX(FILTER(Progress!C$2:C,Progress!B$2:B=A' + r + '),1),"")',
      '=COUNTIFS(Progress!B$2:B,A' + r + ',Progress!H$2:H,"Done")',
      '=COUNTIF(Progress!B$2:B,A' + r + ')-C' + r,
      '=SPARKLINE(C' + r + ',{"charttype","bar";"max",5;"color1","#f59e0b"})']);
  }
  sh.getRange(11, 1, rows.length, 5).setValues(rows);
  sh.setColumnWidth(1, 140);
  sh.setColumnWidth(2, 260);
  sh.setColumnWidth(5, 220);
  sh.setFrozenRows(1);
}
