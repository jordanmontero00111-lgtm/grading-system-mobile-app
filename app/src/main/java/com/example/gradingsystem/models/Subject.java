package com.example.gradingsystem.models;
public class Subject {
    private int id,units; private String subjectCode,description,semester,academicYear;
    public Subject(){}
    public Subject(int id,String c,String d,int u,String s,String y){this.id=id;this.subjectCode=c;this.description=d;this.units=u;this.semester=s;this.academicYear=y;}
    public Subject(String c,String d,int u,String s,String y){this.subjectCode=c;this.description=d;this.units=u;this.semester=s;this.academicYear=y;}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getSubjectCode(){return subjectCode;} public void setSubjectCode(String s){this.subjectCode=s;}
    public String getDescription(){return description;} public void setDescription(String s){this.description=s;}
    public int getUnits(){return units;} public void setUnits(int u){this.units=u;}
    public String getSemester(){return semester;} public void setSemester(String s){this.semester=s;}
    public String getAcademicYear(){return academicYear;} public void setAcademicYear(String s){this.academicYear=s;}
}
