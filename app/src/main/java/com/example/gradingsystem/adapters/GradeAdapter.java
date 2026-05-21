package com.example.gradingsystem.adapters;
import android.view.*; import android.widget.TextView;
import androidx.annotation.NonNull; import androidx.recyclerview.widget.RecyclerView;
import com.example.gradingsystem.R; import com.example.gradingsystem.models.Grade;
import java.util.List; import java.util.Locale;
public class GradeAdapter extends RecyclerView.Adapter<GradeAdapter.VH> {
    public interface Click { void onClick(Grade g); }
    private final List<Grade> list; private final Click click;
    public GradeAdapter(List<Grade> list,Click click){this.list=list;this.click=click;}
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p,int t){return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_grade,p,false));}
    @Override public void onBindViewHolder(@NonNull VH h,int pos){
        Grade g=list.get(pos);
        h.tvName.setText(g.getStudentName()!=null?g.getStudentName():"—");
        h.tvId.setText(g.getStudentNumber()!=null?g.getStudentNumber():"");
        h.tvCode.setText(g.getSubjectCode()!=null?g.getSubjectCode():"");
        h.tvDesc.setText(g.getSubjectDescription()!=null?g.getSubjectDescription():"");
        h.tvSem.setText(g.getSemester()+"  ·  "+g.getAcademicYear());
        h.tvP.setText(String.valueOf(g.getPrelim())); h.tvPM.setText(String.valueOf(g.getPreMidterm()));
        h.tvM.setText(String.valueOf(g.getMidterm())); h.tvPF.setText(String.valueOf(g.getPreFinal()));
        h.tvF.setText(String.valueOf(g.getFinalGrade()));
        h.tvRating.setText(String.format(Locale.getDefault(),"%.2f",g.getFinalRating()));
        h.tvGP.setText(g.getLetterGrade());
        boolean pass="PASSED".equals(g.getRemarks());
        int c=pass?0xFF4ADE80:0xFFF87171;
        h.tvGP.setTextColor(c); h.tvRemarks.setText(g.getRemarks()); h.tvRemarks.setTextColor(c);
        h.itemView.setOnClickListener(v->click.onClick(g));
    }
    @Override public int getItemCount(){return list.size();}
    static class VH extends RecyclerView.ViewHolder {
        TextView tvName,tvId,tvCode,tvDesc,tvSem,tvP,tvPM,tvM,tvPF,tvF,tvRating,tvGP,tvRemarks;
        VH(View v){super(v);tvName=v.findViewById(R.id.tv_student_name);tvId=v.findViewById(R.id.tv_student_id);tvCode=v.findViewById(R.id.tv_subject_code);tvDesc=v.findViewById(R.id.tv_subject_desc);tvSem=v.findViewById(R.id.tv_semester);tvP=v.findViewById(R.id.tv_p);tvPM=v.findViewById(R.id.tv_pm);tvM=v.findViewById(R.id.tv_m);tvPF=v.findViewById(R.id.tv_pf);tvF=v.findViewById(R.id.tv_f);tvRating=v.findViewById(R.id.tv_rating);tvGP=v.findViewById(R.id.tv_gp);tvRemarks=v.findViewById(R.id.tv_remarks);}
    }
}
