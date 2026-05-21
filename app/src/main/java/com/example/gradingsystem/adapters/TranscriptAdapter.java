package com.example.gradingsystem.adapters;
import android.view.*; import android.widget.TextView;
import androidx.annotation.NonNull; import androidx.recyclerview.widget.RecyclerView;
import com.example.gradingsystem.R; import com.example.gradingsystem.models.Grade;
import java.util.List; import java.util.Locale;
public class TranscriptAdapter extends RecyclerView.Adapter<TranscriptAdapter.VH> {
    private final List<Grade> list;
    public TranscriptAdapter(List<Grade> list){this.list=list;}
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p,int t){return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_transcript,p,false));}
    @Override public void onBindViewHolder(@NonNull VH h,int pos){
        Grade g=list.get(pos);
        h.tvCode.setText(g.getSubjectCode()); h.tvDesc.setText(g.getSubjectDescription());
        h.tvUnits.setText(g.getSubjectUnits()+" units"); h.tvSem.setText(g.getSemester()+"  ·  "+g.getAcademicYear());
        h.tvP.setText(String.valueOf(g.getPrelim())); h.tvPM.setText(String.valueOf(g.getPreMidterm()));
        h.tvM.setText(String.valueOf(g.getMidterm())); h.tvPF.setText(String.valueOf(g.getPreFinal()));
        h.tvF.setText(String.valueOf(g.getFinalGrade()));
        h.tvRating.setText(String.format(Locale.getDefault(),"%.2f",g.getFinalRating()));
        h.tvGP.setText(g.getLetterGrade());
        boolean pass="PASSED".equals(g.getRemarks());
        int c=pass?0xFF4ADE80:0xFFF87171;
        h.tvGP.setTextColor(c); h.tvRemarks.setText(g.getRemarks()); h.tvRemarks.setTextColor(c);
    }
    @Override public int getItemCount(){return list.size();}
    static class VH extends RecyclerView.ViewHolder {
        TextView tvCode,tvDesc,tvUnits,tvSem,tvP,tvPM,tvM,tvPF,tvF,tvRating,tvGP,tvRemarks;
        VH(View v){super(v);tvCode=v.findViewById(R.id.tv_code);tvDesc=v.findViewById(R.id.tv_desc);tvUnits=v.findViewById(R.id.tv_units);tvSem=v.findViewById(R.id.tv_sem);tvP=v.findViewById(R.id.tv_p);tvPM=v.findViewById(R.id.tv_pm);tvM=v.findViewById(R.id.tv_m);tvPF=v.findViewById(R.id.tv_pf);tvF=v.findViewById(R.id.tv_f);tvRating=v.findViewById(R.id.tv_rating);tvGP=v.findViewById(R.id.tv_gp);tvRemarks=v.findViewById(R.id.tv_remarks);}
    }
}
