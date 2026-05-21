package com.example.gradingsystem.fragments;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import com.example.gradingsystem.R;
import com.example.gradingsystem.activities.TranscriptActivity;
import com.example.gradingsystem.adapters.StudentSummaryAdapter;
import com.example.gradingsystem.database.DatabaseHelper;
import java.util.Locale;

public class DashboardFragment extends Fragment {
    private DatabaseHelper db;
    @Override public View onCreateView(LayoutInflater inf, ViewGroup con, Bundle s) {
        View v=inf.inflate(R.layout.fragment_dashboard,con,false);
        db=DatabaseHelper.getInstance(requireContext());
        return v;
    }
    @Override public void onResume() { super.onResume(); load(); }
    private void load() {
        View v=getView(); if(v==null)return;
        ((TextView)v.findViewById(R.id.tv_students)).setText(String.valueOf(db.getTotalStudents()));
        ((TextView)v.findViewById(R.id.tv_subjects)).setText(String.valueOf(db.getTotalSubjects()));
        ((TextView)v.findViewById(R.id.tv_grades)).setText(String.valueOf(db.getTotalGrades()));
        double gpa=db.getOverallAverageGPA();
        ((TextView)v.findViewById(R.id.tv_gpa)).setText(gpa>0?String.format(Locale.getDefault(),"%.2f",gpa):"—");
        RecyclerView rv=v.findViewById(R.id.rv_students);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(new StudentSummaryAdapter(db.getAllStudents(),db,stu->{
            Intent i=new Intent(requireContext(),TranscriptActivity.class);
            i.putExtra("student_id",stu.getId());startActivity(i);
        }));
    }
}
