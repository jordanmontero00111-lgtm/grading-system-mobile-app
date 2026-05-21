package com.example.gradingsystem.models;
public class Student {
    private int id; private String studentId,fullName,course,email; private int yearLevel;
    public Student(){}
    public Student(int id,String sid,String n,String c,int y,String e){this.id=id;this.studentId=sid;this.fullName=n;this.course=c;this.yearLevel=y;this.email=e;}
    public Student(String sid,String n,String c,int y,String e){this.studentId=sid;this.fullName=n;this.course=c;this.yearLevel=y;this.email=e;}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getStudentId(){return studentId;} public void setStudentId(String s){this.studentId=s;}
    public String getFullName(){return fullName;} public void setFullName(String s){this.fullName=s;}
    public String getCourse(){return course;} public void setCourse(String s){this.course=s;}
    public int getYearLevel(){return yearLevel;} public void setYearLevel(int y){this.yearLevel=y;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getYearLevelText(){switch(yearLevel){case 1:return"1st Year";case 2:return"2nd Year";case 3:return"3rd Year";case 4:return"4th Year";case 5:return"5th Year";default:return yearLevel+"th Year";}}
    public String getInitials(){if(fullName==null||fullName.isEmpty())return"?";String[]p=fullName.trim().split("\\s+");if(p.length>=2)return String.valueOf(p[0].charAt(0)).toUpperCase()+String.valueOf(p[p.length-1].charAt(0)).toUpperCase();return String.valueOf(p[0].charAt(0)).toUpperCase();}
}
