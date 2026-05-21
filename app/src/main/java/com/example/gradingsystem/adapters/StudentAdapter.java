package com.example.gradingsystem.adapters;
import android.view.*; import android.widget.TextView;
import androidx.annotation.NonNull; import androidx.recyclerview.widget.RecyclerView;
import com.example.gradingsystem.R; import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Student;
import java.util.List; import java.util.Locale;
public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.VH> {
    public interface Click { void onClick(Student s); }
    private final List<Student> list; private final DatabaseHelper db; private final Click click;
    public StudentAdapter(List<Student> list,DatabaseHelper db,Click click){this.list=list;this.db=db;this.click=click;}
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p,int t){return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_student,p,false));}
    @Override public void onBindViewHolder(@NonNull VH h,int pos){
        Student s=list.get(pos);
        h.tvInit.setText(s.getInitials()); h.tvName.setText(s.getFullName());
        h.tvId.setText(s.getStudentId()); h.tvCourse.setText(s.getCourse()+"  ·  "+s.getYearLevelText());
        double gpa=db.getStudentGPA(s.getId());
        if(gpa>0){
            h.tvGpa.setText(String.format(Locale.getDefault(),"%.2f",gpa));
            int c=gpa<=1.5?0xFF4ADE80:gpa<=2.5?0xFFF5C842:gpa<=3.0?0xFF38BDF8:0xFFF87171;
            h.tvGpa.setTextColor(c); h.tvGpa.setVisibility(android.view.View.VISIBLE);
        } else h.tvGpa.setVisibility(android.view.View.GONE);
        h.itemView.setOnClickListener(v->click.onClick(s));
    }
    @Override public int getItemCount(){return list.size();}
    static class VH extends RecyclerView.ViewHolder {
        TextView tvInit,tvName,tvId,tvCourse,tvGpa;
        VH(View v){super(v);tvInit=v.findViewById(R.id.tv_initials);tvName=v.findViewById(R.id.tv_name);tvId=v.findViewById(R.id.tv_student_id);tvCourse=v.findViewById(R.id.tv_course);tvGpa=v.findViewById(R.id.tv_gpa);}
    }
}
