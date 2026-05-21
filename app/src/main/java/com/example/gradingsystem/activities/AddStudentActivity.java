package com.example.gradingsystem.activities;
import android.os.Bundle; import android.text.TextUtils; import android.view.MenuItem;
import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import androidx.appcompat.widget.Toolbar;
import com.example.gradingsystem.R; import com.example.gradingsystem.database.DatabaseHelper;
import com.example.gradingsystem.models.Student; import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText; import com.google.android.material.textfield.TextInputLayout;
public class AddStudentActivity extends AppCompatActivity {
    private TextInputEditText etId,etName,etCourse,etEmail; private TextInputLayout tilId,tilName,tilCourse;
    private AutoCompleteTextView spYear; private DatabaseHelper db; private int editId=-1;
    @Override protected void onCreate(Bundle s){
        super.onCreate(s); setContentView(R.layout.activity_add_student); db=DatabaseHelper.getInstance(this);
        Toolbar tb=findViewById(R.id.toolbar); setSupportActionBar(tb);
        if(getSupportActionBar()!=null)getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        etId=findViewById(R.id.et_student_id); etName=findViewById(R.id.et_full_name); etCourse=findViewById(R.id.et_course); etEmail=findViewById(R.id.et_email);
        tilId=findViewById(R.id.til_student_id); tilName=findViewById(R.id.til_full_name); tilCourse=findViewById(R.id.til_course);
        spYear=findViewById(R.id.sp_year);
        String[]yrs={"1st Year","2nd Year","3rd Year","4th Year","5th Year"};
        spYear.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_dropdown_item_1line,yrs)); spYear.setText(yrs[0],false);
        editId=getIntent().getIntExtra("student_id",-1);
        if(editId!=-1){getSupportActionBar().setTitle("Edit Student");Student st=db.getStudentById(editId);if(st!=null){etId.setText(st.getStudentId());etName.setText(st.getFullName());etCourse.setText(st.getCourse());etEmail.setText(st.getEmail());spYear.setText(yrs[st.getYearLevel()-1],false);}}
        else getSupportActionBar().setTitle("New Student");
        ((MaterialButton)findViewById(R.id.btn_save)).setOnClickListener(v->save());
    }
    private void save(){
        String sid=etId.getText().toString().trim(),name=etName.getText().toString().trim(),course=etCourse.getText().toString().trim(),email=etEmail.getText()==null?"":etEmail.getText().toString().trim(),yt=spYear.getText().toString();
        boolean ok=true;
        if(TextUtils.isEmpty(sid)){tilId.setError("Required");ok=false;}else tilId.setError(null);
        if(TextUtils.isEmpty(name)){tilName.setError("Required");ok=false;}else tilName.setError(null);
        if(TextUtils.isEmpty(course)){tilCourse.setError("Required");ok=false;}else tilCourse.setError(null);
        if(!ok)return;
        int yr=1; for(int i=1;i<=5;i++)if(yt.startsWith(String.valueOf(i))){yr=i;break;}
        if(db.studentIdExists(sid,editId)){tilId.setError("ID already exists");return;}
        Student st=new Student(sid,name,course,yr,email);
        if(editId!=-1){st.setId(editId);db.updateStudent(st);Toast.makeText(this,"Updated!",Toast.LENGTH_SHORT).show();}
        else{db.addStudent(st);Toast.makeText(this,"Added!",Toast.LENGTH_SHORT).show();}
        finish();
    }
    @Override public boolean onOptionsItemSelected(MenuItem item){if(item.getItemId()==android.R.id.home){finish();return true;}return super.onOptionsItemSelected(item);}
}
