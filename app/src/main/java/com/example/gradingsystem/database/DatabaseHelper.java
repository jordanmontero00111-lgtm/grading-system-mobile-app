package com.example.gradingsystem.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.gradingsystem.models.Grade;
import com.example.gradingsystem.models.Student;
import com.example.gradingsystem.models.Subject;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "gradingsystemx.db";
    private static final int DB_VERSION = 1;
    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context ctx) {
        if (instance == null) instance = new DatabaseHelper(ctx.getApplicationContext());
        return instance;
    }
    private DatabaseHelper(Context ctx) { super(ctx, DB_NAME, null, DB_VERSION); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_keys=ON");
        db.execSQL("CREATE TABLE students(id INTEGER PRIMARY KEY AUTOINCREMENT,student_id TEXT UNIQUE NOT NULL,full_name TEXT NOT NULL,course TEXT NOT NULL,year_level INTEGER NOT NULL,email TEXT)");
        db.execSQL("CREATE TABLE subjects(id INTEGER PRIMARY KEY AUTOINCREMENT,subject_code TEXT UNIQUE NOT NULL,description TEXT NOT NULL,units INTEGER NOT NULL,semester TEXT NOT NULL,academic_year TEXT NOT NULL)");
        db.execSQL("CREATE TABLE grades(id INTEGER PRIMARY KEY AUTOINCREMENT,student_ref INTEGER NOT NULL,subject_ref INTEGER NOT NULL,prelim INTEGER DEFAULT 0,pre_midterm INTEGER DEFAULT 0,midterm INTEGER DEFAULT 0,pre_final INTEGER DEFAULT 0,final_grade INTEGER DEFAULT 0,final_rating REAL DEFAULT 0,letter_grade TEXT,remarks TEXT,grade_semester TEXT,grade_year TEXT,FOREIGN KEY(student_ref) REFERENCES students(id) ON DELETE CASCADE,FOREIGN KEY(subject_ref) REFERENCES subjects(id) ON DELETE CASCADE,UNIQUE(student_ref,subject_ref,grade_semester,grade_year))");
        seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS grades");
        db.execSQL("DROP TABLE IF EXISTS subjects");
        db.execSQL("DROP TABLE IF EXISTS students");
        onCreate(db);
    }

    @Override
    public void onOpen(SQLiteDatabase db) { super.onOpen(db); db.execSQL("PRAGMA foreign_keys=ON"); }

    private void seed(SQLiteDatabase db) {
        stu(db,"2024-001","Maria Santos","BS Computer Science",2,"maria@college.edu");
        stu(db,"2024-002","Juan dela Cruz","BS Information Technology",1,"juan@college.edu");
        stu(db,"2024-003","Ana Reyes","BS Computer Engineering",3,"ana@college.edu");
        stu(db,"2024-004","Carlo Mendoza","BS Computer Science",2,"carlo@college.edu");
        sub(db,"CS101","Introduction to Computing",3,"1st Semester","2024-2025");
        sub(db,"CS201","Data Structures and Algorithms",3,"2nd Semester","2024-2025");
        sub(db,"MATH101","College Algebra",3,"1st Semester","2024-2025");
        sub(db,"ENG101","Technical Writing",3,"1st Semester","2024-2025");
        sub(db,"CS301","Object-Oriented Programming",3,"2nd Semester","2024-2025");
        grd(db,1,1,88,85,87,90,92,"1st Semester","2024-2025");
        grd(db,1,3,92,90,91,93,95,"1st Semester","2024-2025");
        grd(db,1,4,80,78,82,83,85,"1st Semester","2024-2025");
        grd(db,2,1,75,76,78,77,80,"1st Semester","2024-2025");
        grd(db,2,3,82,80,81,83,84,"1st Semester","2024-2025");
        grd(db,3,2,90,91,92,93,95,"2nd Semester","2024-2025");
        grd(db,3,5,88,87,90,91,92,"2nd Semester","2024-2025");
        grd(db,4,1,70,68,72,69,71,"1st Semester","2024-2025");
    }

    private void stu(SQLiteDatabase db,String sid,String n,String c,int y,String e){ContentValues v=new ContentValues();v.put("student_id",sid);v.put("full_name",n);v.put("course",c);v.put("year_level",y);v.put("email",e);db.insert("students",null,v);}
    private void sub(SQLiteDatabase db,String code,String d,int u,String s,String y){ContentValues v=new ContentValues();v.put("subject_code",code);v.put("description",d);v.put("units",u);v.put("semester",s);v.put("academic_year",y);db.insert("subjects",null,v);}
    private void grd(SQLiteDatabase db,int sr,int subr,int p,int pm,int m,int pf,int f,String s,String y){double r=(p+pm+m+pf+f)/5.0;ContentValues v=new ContentValues();v.put("student_ref",sr);v.put("subject_ref",subr);v.put("prelim",p);v.put("pre_midterm",pm);v.put("midterm",m);v.put("pre_final",pf);v.put("final_grade",f);v.put("final_rating",r);v.put("letter_grade",Grade.computeLetterGrade(r));v.put("remarks",r>=75?"PASSED":"FAILED");v.put("grade_semester",s);v.put("grade_year",y);db.insert("grades",null,v);}

    // Students
    public long addStudent(Student s){ContentValues v=new ContentValues();v.put("student_id",s.getStudentId());v.put("full_name",s.getFullName());v.put("course",s.getCourse());v.put("year_level",s.getYearLevel());v.put("email",s.getEmail());return getWritableDatabase().insert("students",null,v);}
    public int updateStudent(Student s){ContentValues v=new ContentValues();v.put("student_id",s.getStudentId());v.put("full_name",s.getFullName());v.put("course",s.getCourse());v.put("year_level",s.getYearLevel());v.put("email",s.getEmail());return getWritableDatabase().update("students",v,"id=?",new String[]{String.valueOf(s.getId())});}
    public int deleteStudent(int id){return getWritableDatabase().delete("students","id=?",new String[]{String.valueOf(id)});}
    public List<Student> getAllStudents(){List<Student> l=new ArrayList<>();Cursor c=getReadableDatabase().query("students",null,null,null,null,null,"full_name ASC");while(c.moveToNext())l.add(curStu(c));c.close();return l;}
    public List<Student> searchStudents(String q){List<Student> l=new ArrayList<>();String like="%"+q+"%";Cursor c=getReadableDatabase().query("students",null,"full_name LIKE ? OR student_id LIKE ? OR course LIKE ?",new String[]{like,like,like},null,null,"full_name ASC");while(c.moveToNext())l.add(curStu(c));c.close();return l;}
    public Student getStudentById(int id){Cursor c=getReadableDatabase().query("students",null,"id=?",new String[]{String.valueOf(id)},null,null,null);Student s=null;if(c.moveToFirst())s=curStu(c);c.close();return s;}
    public boolean studentIdExists(String sid,int ex){Cursor c=getReadableDatabase().query("students",new String[]{"id"},"student_id=? AND id!=?",new String[]{sid,String.valueOf(ex)},null,null,null);boolean b=c.getCount()>0;c.close();return b;}
    public int getTotalStudents(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM students",null);int n=0;if(c.moveToFirst())n=c.getInt(0);c.close();return n;}
    private Student curStu(Cursor c){return new Student(c.getInt(c.getColumnIndexOrThrow("id")),c.getString(c.getColumnIndexOrThrow("student_id")),c.getString(c.getColumnIndexOrThrow("full_name")),c.getString(c.getColumnIndexOrThrow("course")),c.getInt(c.getColumnIndexOrThrow("year_level")),c.getString(c.getColumnIndexOrThrow("email")));}

    // Subjects
    public long addSubject(Subject s){ContentValues v=new ContentValues();v.put("subject_code",s.getSubjectCode());v.put("description",s.getDescription());v.put("units",s.getUnits());v.put("semester",s.getSemester());v.put("academic_year",s.getAcademicYear());return getWritableDatabase().insert("subjects",null,v);}
    public int updateSubject(Subject s){ContentValues v=new ContentValues();v.put("subject_code",s.getSubjectCode());v.put("description",s.getDescription());v.put("units",s.getUnits());v.put("semester",s.getSemester());v.put("academic_year",s.getAcademicYear());return getWritableDatabase().update("subjects",v,"id=?",new String[]{String.valueOf(s.getId())});}
    public int deleteSubject(int id){return getWritableDatabase().delete("subjects","id=?",new String[]{String.valueOf(id)});}
    public List<Subject> getAllSubjects(){List<Subject> l=new ArrayList<>();Cursor c=getReadableDatabase().query("subjects",null,null,null,null,null,"subject_code ASC");while(c.moveToNext())l.add(curSub(c));c.close();return l;}
    public List<Subject> searchSubjects(String q){List<Subject> l=new ArrayList<>();String like="%"+q+"%";Cursor c=getReadableDatabase().query("subjects",null,"subject_code LIKE ? OR description LIKE ?",new String[]{like,like},null,null,"subject_code ASC");while(c.moveToNext())l.add(curSub(c));c.close();return l;}
    public Subject getSubjectById(int id){Cursor c=getReadableDatabase().query("subjects",null,"id=?",new String[]{String.valueOf(id)},null,null,null);Subject s=null;if(c.moveToFirst())s=curSub(c);c.close();return s;}
    public boolean subjectCodeExists(String code,int ex){Cursor c=getReadableDatabase().query("subjects",new String[]{"id"},"subject_code=? AND id!=?",new String[]{code,String.valueOf(ex)},null,null,null);boolean b=c.getCount()>0;c.close();return b;}
    public int getTotalSubjects(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM subjects",null);int n=0;if(c.moveToFirst())n=c.getInt(0);c.close();return n;}
    private Subject curSub(Cursor c){return new Subject(c.getInt(c.getColumnIndexOrThrow("id")),c.getString(c.getColumnIndexOrThrow("subject_code")),c.getString(c.getColumnIndexOrThrow("description")),c.getInt(c.getColumnIndexOrThrow("units")),c.getString(c.getColumnIndexOrThrow("semester")),c.getString(c.getColumnIndexOrThrow("academic_year")));}

    // Grades
    private static final String JOIN="SELECT g.*,s.full_name,s.student_id AS student_number,sub.subject_code,sub.description AS subject_desc,sub.units FROM grades g JOIN students s ON g.student_ref=s.id JOIN subjects sub ON g.subject_ref=sub.id ";
    public long addGrade(Grade g){return getWritableDatabase().insert("grades",null,gradeCV(g));}
    public int updateGrade(Grade g){return getWritableDatabase().update("grades",gradeCV(g),"id=?",new String[]{String.valueOf(g.getId())});}
    public int deleteGrade(int id){return getWritableDatabase().delete("grades","id=?",new String[]{String.valueOf(id)});}
    public List<Grade> getAllGrades(){List<Grade> l=new ArrayList<>();Cursor c=getReadableDatabase().rawQuery(JOIN+"ORDER BY s.full_name ASC",null);while(c.moveToNext())l.add(curGrd(c));c.close();return l;}
    public List<Grade> getGradesForStudent(int sid){List<Grade> l=new ArrayList<>();Cursor c=getReadableDatabase().rawQuery(JOIN+"WHERE g.student_ref=? ORDER BY g.grade_year DESC,g.grade_semester ASC",new String[]{String.valueOf(sid)});while(c.moveToNext())l.add(curGrd(c));c.close();return l;}
    public List<Grade> searchGrades(String q){List<Grade> l=new ArrayList<>();String like="%"+q+"%";Cursor c=getReadableDatabase().rawQuery(JOIN+"WHERE s.full_name LIKE ? OR s.student_id LIKE ? OR sub.subject_code LIKE ? ORDER BY s.full_name ASC",new String[]{like,like,like});while(c.moveToNext())l.add(curGrd(c));c.close();return l;}
    public boolean gradeExists(int sid,int subid,String sem,String yr,int ex){Cursor c=getReadableDatabase().query("grades",new String[]{"id"},"student_ref=? AND subject_ref=? AND grade_semester=? AND grade_year=? AND id!=?",new String[]{String.valueOf(sid),String.valueOf(subid),sem,yr,String.valueOf(ex)},null,null,null);boolean b=c.getCount()>0;c.close();return b;}
    public double getStudentGPA(int sid){Cursor c=getReadableDatabase().rawQuery("SELECT g.letter_grade,sub.units FROM grades g JOIN subjects sub ON g.subject_ref=sub.id WHERE g.student_ref=? AND g.remarks='PASSED'",new String[]{String.valueOf(sid)});double pts=0;int units=0;while(c.moveToNext()){double gp=Grade.gradePointFromLetter(c.getString(0));int u=c.getInt(1);pts+=gp*u;units+=u;}c.close();return units>0?pts/units:0;}
    public double getOverallAverageGPA(){Cursor c=getReadableDatabase().rawQuery("SELECT DISTINCT student_ref FROM grades",null);List<Integer> ids=new ArrayList<>();while(c.moveToNext())ids.add(c.getInt(0));c.close();if(ids.isEmpty())return 0;double t=0;for(int id:ids)t+=getStudentGPA(id);return t/ids.size();}
    public int getTotalGrades(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM grades",null);int n=0;if(c.moveToFirst())n=c.getInt(0);c.close();return n;}
    private ContentValues gradeCV(Grade g){g.computeFinalRating();ContentValues v=new ContentValues();v.put("student_ref",g.getStudentId());v.put("subject_ref",g.getSubjectId());v.put("prelim",g.getPrelim());v.put("pre_midterm",g.getPreMidterm());v.put("midterm",g.getMidterm());v.put("pre_final",g.getPreFinal());v.put("final_grade",g.getFinalGrade());v.put("final_rating",g.getFinalRating());v.put("letter_grade",g.getLetterGrade());v.put("remarks",g.getRemarks());v.put("grade_semester",g.getSemester());v.put("grade_year",g.getAcademicYear());return v;}
    private Grade curGrd(Cursor c){Grade g=new Grade();g.setId(c.getInt(c.getColumnIndexOrThrow("id")));g.setStudentId(c.getInt(c.getColumnIndexOrThrow("student_ref")));g.setSubjectId(c.getInt(c.getColumnIndexOrThrow("subject_ref")));g.setPrelim(c.getInt(c.getColumnIndexOrThrow("prelim")));g.setPreMidterm(c.getInt(c.getColumnIndexOrThrow("pre_midterm")));g.setMidterm(c.getInt(c.getColumnIndexOrThrow("midterm")));g.setPreFinal(c.getInt(c.getColumnIndexOrThrow("pre_final")));g.setFinalGrade(c.getInt(c.getColumnIndexOrThrow("final_grade")));g.setFinalRating(c.getDouble(c.getColumnIndexOrThrow("final_rating")));g.setLetterGrade(c.getString(c.getColumnIndexOrThrow("letter_grade")));g.setRemarks(c.getString(c.getColumnIndexOrThrow("remarks")));g.setSemester(c.getString(c.getColumnIndexOrThrow("grade_semester")));g.setAcademicYear(c.getString(c.getColumnIndexOrThrow("grade_year")));try{g.setStudentName(c.getString(c.getColumnIndexOrThrow("full_name")));g.setStudentNumber(c.getString(c.getColumnIndexOrThrow("student_number")));g.setSubjectCode(c.getString(c.getColumnIndexOrThrow("subject_code")));g.setSubjectDescription(c.getString(c.getColumnIndexOrThrow("subject_desc")));g.setSubjectUnits(c.getInt(c.getColumnIndexOrThrow("units")));}catch(Exception ignored){}return g;}
}
