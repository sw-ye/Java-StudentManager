package com.atsw.studentmanager;

public class Student {
    private String sname;
    private int sno;
    private int age;
    private String sex;

    public Student() {
    }

    public Student(String sname, int sno, int age, String sex) {
        this.sname = sname;
        this.sno = sno;
        this.age = age;
        this.sex = sex;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public int getSno() {
        return sno;
    }

    public void setSno(int sno) {
        this.sno = sno;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
