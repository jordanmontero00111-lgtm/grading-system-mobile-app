package com.example.gradingsystem.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gradingsystem.R;
import com.example.gradingsystem.adapters.TranscriptAdapter;
import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Student;
import java.util.Locale;

public class TranscriptActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transcript);
        Toolbar tb = findViewById(R.id.toolbar);
        setSupportActionBar(tb);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Transcript");
        }
        DatabaseHelper db = DatabaseHelper.getInstance(this);
        int sid = getIntent().getIntExtra("student_id", -1);
        if (sid == -1) { finish(); return; }
        Student s = db.getStudentById(sid);
        if (s == null) { finish(); return; }

        ((TextView) findViewById(R.id.tv_name)).setText(s.getFullName());
        ((TextView) findViewById(R.id.tv_student_id)).setText(s.getStudentId());
        ((TextView) findViewById(R.id.tv_course)).setText(s.getCourse() + "  ·  " + s.getYearLevelText());

        double gpa = db.getStudentGPA(sid);
        ((TextView) findViewById(R.id.tv_gpa)).setText(gpa > 0
                ? String.format(Locale.getDefault(), "%.2f", gpa) : "N/A");

        RecyclerView rv = findViewById(R.id.rv_transcript);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new TranscriptAdapter(db.getGradesForStudent(sid)));
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { finish(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
