package com.example.gradingsystem.activities;
import android.os.Bundle; import android.text.TextUtils; import android.view.MenuItem;
import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import androidx.appcompat.widget.Toolbar;
import com.example.gradingsystem.R; import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Subject; import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText; import com.google.android.material.textfield.TextInputLayout;
public class AddSubjectActivity extends AppCompatActivity {
    private TextInputEditText etCode,etDesc,etUnits,etYear; private TextInputLayout tilCode,tilDesc,tilUnits,tilYear;
    private AutoCompleteTextView spSem; private DatabaseHelper db; private int editId=-1;
    @Override protected void onCreate(Bundle s){
        super.onCreate(s); setContentView(R.layout.activity_add_subject); db=DatabaseHelper.getInstance(this);
        Toolbar tb=findViewById(R.id.toolbar); setSupportActionBar(tb);
        if(getSupportActionBar()!=null)getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        etCode=findViewById(R.id.et_code); etDesc=findViewById(R.id.et_desc); etUnits=findViewById(R.id.et_units); etYear=findViewById(R.id.et_year);
        tilCode=findViewById(R.id.til_code); tilDesc=findViewById(R.id.til_desc); tilUnits=findViewById(R.id.til_units); tilYear=findViewById(R.id.til_year);
        spSem=findViewById(R.id.sp_semester);
        String[]sems={"1st Semester","2nd Semester","Summer"};
        spSem.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_dropdown_item_1line,sems)); spSem.setText(sems[0],false);
        editId=getIntent().getIntExtra("subject_id",-1);
        if(editId!=-1){getSupportActionBar().setTitle("Edit Subject");Subject sub=db.getSubjectById(editId);if(sub!=null){etCode.setText(sub.getSubjectCode());etDesc.setText(sub.getDescription());etUnits.setText(String.valueOf(sub.getUnits()));etYear.setText(sub.getAcademicYear());spSem.setText(sub.getSemester(),false);}}
        else{getSupportActionBar().setTitle("New Subject");etYear.setText("2024-2025");}
        ((MaterialButton)findViewById(R.id.btn_save)).setOnClickListener(v->save());
    }
    private void save(){
        String code=etCode.getText().toString().trim().toUpperCase(),desc=etDesc.getText().toString().trim(),us=etUnits.getText().toString().trim(),yr=etYear.getText()==null?"":etYear.getText().toString().trim(),sem=spSem.getText().toString();
        boolean ok=true;
        if(TextUtils.isEmpty(code)){tilCode.setError("Required");ok=false;}else tilCode.setError(null);
        if(TextUtils.isEmpty(desc)){tilDesc.setError("Required");ok=false;}else tilDesc.setError(null);
        if(TextUtils.isEmpty(us)){tilUnits.setError("Required");ok=false;}else tilUnits.setError(null);
        if(TextUtils.isEmpty(yr)){tilYear.setError("Required");ok=false;}else tilYear.setError(null);
        if(!ok)return;
        int units; try{units=Integer.parseInt(us);if(units<1||units>6){tilUnits.setError("1–6 only");return;}tilUnits.setError(null);}catch(NumberFormatException e){tilUnits.setError("Invalid");return;}
        if(db.subjectCodeExists(code,editId)){tilCode.setError("Code exists");return;}
        Subject sub=new Subject(code,desc,units,sem,yr);
        if(editId!=-1){sub.setId(editId);db.updateSubject(sub);Toast.makeText(this,"Updated!",Toast.LENGTH_SHORT).show();}
        else{db.addSubject(sub);Toast.makeText(this,"Added!",Toast.LENGTH_SHORT).show();}
        finish();
    }
    @Override public boolean onOptionsItemSelected(MenuItem item){if(item.getItemId()==android.R.id.home){finish();return true;}return super.onOptionsItemSelected(item);}
}
