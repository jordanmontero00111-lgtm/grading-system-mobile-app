package com.example.gradingsystem.models;
public class Grade {
    private int id,studentId,subjectId,prelim,preMidterm,midterm,preFinal,finalGrade;
    private double finalRating; private String letterGrade,remarks,semester,academicYear;
    private String studentName,studentNumber,subjectCode,subjectDescription; private int subjectUnits;
    public Grade(){}
    public Grade(int sid,int subid,int p,int pm,int m,int pf,int f,String sem,String yr){
        this.studentId=sid;this.subjectId=subid;this.prelim=p;this.preMidterm=pm;this.midterm=m;this.preFinal=pf;this.finalGrade=f;this.semester=sem;this.academicYear=yr;computeFinalRating();}
    public void computeFinalRating(){this.finalRating=(prelim+preMidterm+midterm+preFinal+finalGrade)/5.0;this.letterGrade=computeLetterGrade(finalRating);this.remarks=finalRating>=75?"PASSED":"FAILED";}
    public static String computeLetterGrade(double a){if(a>=97)return"1.00";if(a>=94)return"1.25";if(a>=91)return"1.50";if(a>=88)return"1.75";if(a>=85)return"2.00";if(a>=82)return"2.25";if(a>=79)return"2.50";if(a>=76)return"2.75";if(a>=75)return"3.00";return"5.00";}
    public static double gradePointFromLetter(String l){try{return Double.parseDouble(l);}catch(Exception e){return 5.0;}}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getStudentId(){return studentId;} public void setStudentId(int s){this.studentId=s;}
    public int getSubjectId(){return subjectId;} public void setSubjectId(int s){this.subjectId=s;}
    public int getPrelim(){return prelim;} public void setPrelim(int p){this.prelim=p;}
    public int getPreMidterm(){return preMidterm;} public void setPreMidterm(int p){this.preMidterm=p;}
    public int getMidterm(){return midterm;} public void setMidterm(int m){this.midterm=m;}
    public int getPreFinal(){return preFinal;} public void setPreFinal(int p){this.preFinal=p;}
    public int getFinalGrade(){return finalGrade;} public void setFinalGrade(int f){this.finalGrade=f;}
    public double getFinalRating(){return finalRating;} public void setFinalRating(double r){this.finalRating=r;}
    public String getLetterGrade(){return letterGrade;} public void setLetterGrade(String l){this.letterGrade=l;}
    public String getRemarks(){return remarks;} public void setRemarks(String r){this.remarks=r;}
    public String getSemester(){return semester;} public void setSemester(String s){this.semester=s;}
    public String getAcademicYear(){return academicYear;} public void setAcademicYear(String a){this.academicYear=a;}
    public String getStudentName(){return studentName;} public void setStudentName(String s){this.studentName=s;}
    public String getStudentNumber(){return studentNumber;} public void setStudentNumber(String s){this.studentNumber=s;}
    public String getSubjectCode(){return subjectCode;} public void setSubjectCode(String s){this.subjectCode=s;}
    public String getSubjectDescription(){return subjectDescription;} public void setSubjectDescription(String s){this.subjectDescription=s;}
    public int getSubjectUnits(){return subjectUnits;} public void setSubjectUnits(int u){this.subjectUnits=u;}
}
