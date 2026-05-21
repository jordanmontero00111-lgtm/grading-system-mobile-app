package com.example.gradingsystem.fragments;
import android.content.Intent;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import com.example.gradingsystem.R;
import com.example.gradingsystem.activities.AddSubjectActivity;
import com.example.gradingsystem.adapters.SubjectAdapter;
import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Subject;
import com.example.gradingsystem.utils.SwipeToDeleteCallback;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

public class SubjectsFragment extends Fragment {
    private DatabaseHelper db; private SubjectAdapter adapter; private RecyclerView rv; private TextView tvEmpty; private List<Subject> list;
    @Override public View onCreateView(LayoutInflater inf,ViewGroup con,Bundle s){
        View v=inf.inflate(R.layout.fragment_list,con,false);
        db=DatabaseHelper.getInstance(requireContext());
        rv=v.findViewById(R.id.rv_list); tvEmpty=v.findViewById(R.id.tv_empty);
        ((TextView)v.findViewById(R.id.tv_title)).setText("Subjects");
        EditText et=v.findViewById(R.id.et_search);
        ((FloatingActionButton)v.findViewById(R.id.fab)).setOnClickListener(x->startActivity(new Intent(requireContext(),AddSubjectActivity.class)));
        et.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int c){}public void afterTextChanged(Editable s){}public void onTextChanged(CharSequence s,int a,int b,int c){load(s.toString());}});
        load(""); return v;
    }
    @Override public void onResume(){super.onResume();load("");}
    private void load(String q){
        list=q.isEmpty()?db.getAllSubjects():db.searchSubjects(q);
        adapter=new SubjectAdapter(list,sub->{Intent i=new Intent(requireContext(),AddSubjectActivity.class);i.putExtra("subject_id",sub.getId());startActivity(i);});
        rv.setLayoutManager(new LinearLayoutManager(requireContext())); rv.setAdapter(adapter);
        tvEmpty.setVisibility(list.isEmpty()?View.VISIBLE:View.GONE);
        new ItemTouchHelper(new SwipeToDeleteCallback(requireContext()){
            @Override public void onSwiped(RecyclerView.ViewHolder vh,int dir){
                int pos=vh.getAdapterPosition(); Subject del=list.get(pos);
                db.deleteSubject(del.getId()); list.remove(pos); adapter.notifyItemRemoved(pos);
                tvEmpty.setVisibility(list.isEmpty()?View.VISIBLE:View.GONE);
                Snackbar.make(rv,del.getSubjectCode()+" removed",Snackbar.LENGTH_LONG).setAction("UNDO",x->{db.addSubject(del);load("");}).show();
            }
        }).attachToRecyclerView(rv);
    }
}
