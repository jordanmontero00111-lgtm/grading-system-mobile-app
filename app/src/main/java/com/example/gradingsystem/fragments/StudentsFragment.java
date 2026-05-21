package com.example.gradingsystem.fragments;
import android.content.Intent;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import com.example.gradingsystem.R;
import com.example.gradingsystem.activities.AddStudentActivity;
import com.example.gradingsystem.adapters.StudentAdapter;
import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Student;
import com.example.gradingsystem.utils.SwipeToDeleteCallback;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

public class StudentsFragment extends Fragment {
    private DatabaseHelper db; private StudentAdapter adapter; private RecyclerView rv; private TextView tvEmpty; private List<Student> list;
    @Override public View onCreateView(LayoutInflater inf,ViewGroup con,Bundle s){
        View v=inf.inflate(R.layout.fragment_list,con,false);
        db=DatabaseHelper.getInstance(requireContext());
        rv=v.findViewById(R.id.rv_list); tvEmpty=v.findViewById(R.id.tv_empty);
        ((TextView)v.findViewById(R.id.tv_title)).setText("Students");
        EditText et=v.findViewById(R.id.et_search);
        ((FloatingActionButton)v.findViewById(R.id.fab)).setOnClickListener(x->startActivity(new Intent(requireContext(),AddStudentActivity.class)));
        et.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int c){}public void afterTextChanged(Editable s){}public void onTextChanged(CharSequence s,int a,int b,int c){load(s.toString());}});
        load(""); return v;
    }
    @Override public void onResume(){super.onResume();load("");}
    private void load(String q){
        list=q.isEmpty()?db.getAllStudents():db.searchStudents(q);
        adapter=new StudentAdapter(list,db,stu->{Intent i=new Intent(requireContext(),AddStudentActivity.class);i.putExtra("student_id",stu.getId());startActivity(i);});
        rv.setLayoutManager(new LinearLayoutManager(requireContext())); rv.setAdapter(adapter);
        tvEmpty.setVisibility(list.isEmpty()?View.VISIBLE:View.GONE);
        new ItemTouchHelper(new SwipeToDeleteCallback(requireContext()){
            @Override public void onSwiped(RecyclerView.ViewHolder vh,int dir){
                int pos=vh.getAdapterPosition(); Student del=list.get(pos);
                db.deleteStudent(del.getId()); list.remove(pos); adapter.notifyItemRemoved(pos);
                tvEmpty.setVisibility(list.isEmpty()?View.VISIBLE:View.GONE);
                Snackbar.make(rv,del.getFullName()+" removed",Snackbar.LENGTH_LONG).setAction("UNDO",x->{db.addStudent(del);load("");}).show();
            }
        }).attachToRecyclerView(rv);
    }
}
