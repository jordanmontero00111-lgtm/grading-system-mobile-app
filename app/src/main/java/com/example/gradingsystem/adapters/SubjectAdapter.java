package com.example.gradingsystem.adapters;
import android.view.*; import android.widget.TextView;
import androidx.annotation.NonNull; import androidx.recyclerview.widget.RecyclerView;
import com.example.gradingsystem.R; import com.example.gradingsystem.models.Subject;
import java.util.List;
public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.VH> {
    public interface Click { void onClick(Subject s); }
    private final List<Subject> list; private final Click click;
    public SubjectAdapter(List<Subject> list,Click click){this.list=list;this.click=click;}
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p,int t){return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_subject,p,false));}
    @Override public void onBindViewHolder(@NonNull VH h,int pos){
        Subject s=list.get(pos);
        h.tvCode.setText(s.getSubjectCode()); h.tvDesc.setText(s.getDescription());
        h.tvUnits.setText(s.getUnits()+" units"); h.tvSem.setText(s.getSemester()+"  ·  "+s.getAcademicYear());
        h.itemView.setOnClickListener(v->click.onClick(s));
    }
    @Override public int getItemCount(){return list.size();}
    static class VH extends RecyclerView.ViewHolder {
        TextView tvCode,tvDesc,tvUnits,tvSem;
        VH(View v){super(v);tvCode=v.findViewById(R.id.tv_code);tvDesc=v.findViewById(R.id.tv_desc);tvUnits=v.findViewById(R.id.tv_units);tvSem=v.findViewById(R.id.tv_sem);}
    }
}
