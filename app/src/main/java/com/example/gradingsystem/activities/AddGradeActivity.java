package com.example.gradingsystem.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.gradingsystem.R;
import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Grade;
import com.example.gradingsystem.models.Student;
import com.example.gradingsystem.models.Subject;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.*;

public class AddGradeActivity extends AppCompatActivity {
    private AutoCompleteTextView spStudent, spSubject, spSem;
    private TextInputEditText etP, etPM, etM, etPF, etF, etYear;
    private TextInputLayout tilP, tilPM, tilM, tilPF, tilF;
    private TextView tvRating, tvGP, tvRemarks;
    private DatabaseHelper db;
    private List<Student> students;
    private List<Subject> subjects;
    private int editId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_grade);
        db = DatabaseHelper.getInstance(this);

        Toolbar tb = findViewById(R.id.toolbar);
        setSupportActionBar(tb);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        spStudent = findViewById(R.id.sp_student);
        spSubject = findViewById(R.id.sp_subject);
        spSem     = findViewById(R.id.sp_semester);
        etP  = findViewById(R.id.et_prelim);    etPM = findViewById(R.id.et_pre_midterm);
        etM  = findViewById(R.id.et_midterm);   etPF = findViewById(R.id.et_pre_final);
        etF  = findViewById(R.id.et_final);     etYear = findViewById(R.id.et_year);
        tilP = findViewById(R.id.til_prelim);   tilPM= findViewById(R.id.til_pre_midterm);
        tilM = findViewById(R.id.til_midterm);  tilPF= findViewById(R.id.til_pre_final);
        tilF = findViewById(R.id.til_final);
        tvRating  = findViewById(R.id.tv_rating);
        tvGP      = findViewById(R.id.tv_gp);
        tvRemarks = findViewById(R.id.tv_remarks);

        loadDropdowns();

        editId = getIntent().getIntExtra("grade_id", -1);
        if (editId != -1) {
            getSupportActionBar().setTitle("Edit Grade");
            populateEdit();
        } else {
            getSupportActionBar().setTitle("Add Grade");
            etYear.setText("2024-2025");
        }

        findViewById(R.id.btn_compute).setOnClickListener(v -> compute());
        ((MaterialButton) findViewById(R.id.btn_save)).setOnClickListener(v -> save());
    }

    private void loadDropdowns() {
        students = db.getAllStudents();
        subjects = db.getAllSubjects();
        List<String> sn = new ArrayList<>();
        for (Student s : students) sn.add(s.getFullName() + " (" + s.getStudentId() + ")");
        spStudent.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, sn));
        List<String> sub = new ArrayList<>();
        for (Subject s : subjects) sub.add(s.getSubjectCode() + " — " + s.getDescription());
        spSubject.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, sub));
        String[] sems = {"1st Semester", "2nd Semester", "Summer"};
        spSem.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, sems));
        spSem.setText(sems[0], false);
    }

    private void populateEdit() {
        for (Grade g : db.getAllGrades()) {
            if (g.getId() != editId) continue;
            etP.setText(String.valueOf(g.getPrelim()));
            etPM.setText(String.valueOf(g.getPreMidterm()));
            etM.setText(String.valueOf(g.getMidterm()));
            etPF.setText(String.valueOf(g.getPreFinal()));
            etF.setText(String.valueOf(g.getFinalGrade()));
            etYear.setText(g.getAcademicYear());
            spSem.setText(g.getSemester(), false);
            for (Student s : students) if (s.getId() == g.getStudentId()) { spStudent.setText(s.getFullName() + " (" + s.getStudentId() + ")", false); break; }
            for (Subject s : subjects) if (s.getId() == g.getSubjectId()) { spSubject.setText(s.getSubjectCode() + " — " + s.getDescription(), false); break; }
            showResult(g.getFinalRating(), g.getLetterGrade(), g.getRemarks());
            break;
        }
    }

    private int parseField(TextInputEditText et, TextInputLayout til, String label) {
        String raw = et.getText() == null ? "" : et.getText().toString().trim();
        if (TextUtils.isEmpty(raw)) { til.setError(label + " required"); return -1; }
        try { int v = Integer.parseInt(raw); if (v < 0 || v > 100) { til.setError("0–100 only"); return -1; } til.setError(null); return v; }
        catch (NumberFormatException e) { til.setError("Whole number only"); return -1; }
    }

    private void compute() {
        int p = parseField(etP, tilP, "Prelim"); int pm = parseField(etPM, tilPM, "Pre-Mid");
        int m = parseField(etM, tilM, "Midterm"); int pf = parseField(etPF, tilPF, "Pre-Final");
        int f = parseField(etF, tilF, "Final");
        if (p < 0 || pm < 0 || m < 0 || pf < 0 || f < 0) return;
        double r = (p + pm + m + pf + f) / 5.0;
        showResult(r, Grade.computeLetterGrade(r), r >= 75 ? "PASSED" : "FAILED");
    }

    private void showResult(double r, String gp, String rem) {
        tvRating.setText(String.format(Locale.getDefault(), "%.2f%%", r));
        tvGP.setText(gp);
        tvRemarks.setText(rem);
        boolean pass = "PASSED".equals(rem);
        int c = pass ? 0xFF4ADE80 : 0xFFF87171;
        tvGP.setTextColor(c); tvRemarks.setTextColor(c);
    }

    private void save() {
        String stuTxt = spStudent.getText().toString().trim();
        String subTxt = spSubject.getText().toString().trim();
        String sem    = spSem.getText().toString().trim();
        String yr     = etYear.getText() == null ? "" : etYear.getText().toString().trim();
        if (stuTxt.isEmpty()) { Toast.makeText(this, "Select a student", Toast.LENGTH_SHORT).show(); return; }
        if (subTxt.isEmpty()) { Toast.makeText(this, "Select a subject", Toast.LENGTH_SHORT).show(); return; }
        if (yr.isEmpty())     { Toast.makeText(this, "Enter academic year", Toast.LENGTH_SHORT).show(); return; }
        int p = parseField(etP, tilP, "Prelim"); int pm = parseField(etPM, tilPM, "Pre-Mid");
        int m = parseField(etM, tilM, "Midterm"); int pf = parseField(etPF, tilPF, "Pre-Final");
        int f = parseField(etF, tilF, "Final");
        if (p < 0 || pm < 0 || m < 0 || pf < 0 || f < 0) return;
        int sid = -1, subid = -1;
        for (Student s : students) if (stuTxt.contains(s.getStudentId())) { sid = s.getId(); break; }
        for (Subject s : subjects) if (subTxt.startsWith(s.getSubjectCode() + " ")) { subid = s.getId(); break; }
        if (sid == -1 || subid == -1) { Toast.makeText(this, "Invalid selection", Toast.LENGTH_SHORT).show(); return; }
        if (db.gradeExists(sid, subid, sem, yr, editId == -1 ? -1 : editId)) { Toast.makeText(this, "Grade already exists for this combination", Toast.LENGTH_LONG).show(); return; }
        Grade g = new Grade(sid, subid, p, pm, m, pf, f, sem, yr);
        if (editId != -1) { g.setId(editId); db.updateGrade(g); Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show(); }
        else { db.addGrade(g); Toast.makeText(this, "Grade saved!", Toast.LENGTH_SHORT).show(); }
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { finish(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
