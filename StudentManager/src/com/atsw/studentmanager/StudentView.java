package com.atsw.studentmanager;

import java.util.Scanner;

public class StudentView {
    Scanner sc = new Scanner(System.in);
    //学生,班级最多有50人
    Student[] students=new Student[50];
    int count=0;
    Student[] newstudents=new Student[students.length-1];
    //用于展示页面及调用对应功能
    public void start(){
        while(true){
            System.out.println("---------------学生管理系统---------------");
            System.out.println("1.添加");
            System.out.println("2.修改");
            System.out.println("3.删除");
            System.out.println("4.查看");
            System.out.println("5.退出");
            System.out.println("请选择:");

            int num=sc.nextInt();
            System.out.println("--------------------------------");

            switch(num){
                case 1:
                    addStudents();
                    break;
                case 2:
                    updateStudents();
                    break;
                case 3:
                    deleteStudents();
                    break;
                case 4:
                    findAllStudents();
                    break;
                case 5:
                    System.out.println("是否退出,按0退出,按9取消");
                    int choice=sc.nextInt();
                    if(choice==0){
                        return;
                    }else if(choice==9){
                        break;
                    }

            }
        }
    }

    private void findAllStudents() {
        System.out.println("姓名"+"\t"+"学号"+"\t"+"年龄"+"\t"+"性别");
        for(int j=0;j<count-1;j++){
            for(int i=0;i<count-1-j;i++){
                if (students[i].getSno()>students[i+1].getSno()){
                    Student temp=students[i];
                    students[i]=students[i+1];
                    students[i+1]=temp;
                }
            }
        }
        if (count==0){
            System.out.println("暂无学生");
        }else {
            for(int i=0;i<count;i++){
                System.out.println(students[i].getSname()+"\t"+students[i].getSno()+"\t"+students[i].getAge()+"\t"+students[i].getSex());
            }
        }
    }

    private void deleteStudents() {
        System.out.println("删除功能");
        //输入要删除的学生的学号
        System.out.println("请输入要删除的学生学号");
        int sno=sc.nextInt();
        //根据学号查询学生所在的索引
        int removeIndex = ArrayUtils.findIndexBysno(students,sno,count);
        //粘贴删除前的一部分
        System.arraycopy(students,0,newstudents,0,removeIndex);
        //粘贴删除后的一部分
        System.arraycopy(students,removeIndex+1,newstudents,removeIndex,students.length-removeIndex-1);
        //将新数组值给老数组
        students=newstudents;
        //学生总数减少
        count--;
        System.out.println("删除成功");
    }

    private void updateStudents() {
        //输入要修改的学生学号
        System.out.println("输入要修改的学生学号");
        int sno=sc.nextInt();
        int updateIndex=ArrayUtils.findIndexBysno(students,sno,count);
        //System.out.println(updateIndex);
        System.out.println("请输入学生姓名");
        String sname = sc.next();
        System.out.println("请输入学生年龄");
        int age = sc.nextInt();
        System.out.println("请输入学生性别");
        String sex=sc.next();
        Student student=new Student(sname,sno,age,sex);
        students[updateIndex]=student;
        System.out.println("修改成功");
    }

    private void addStudents() {
        //1.录入学生信息
        System.out.println("请输入学生学号:");
        int sno=sc.nextInt();
        System.out.println("请输入学生姓名:");
        String sname=sc.next();
        System.out.println("请输入学生年龄:");
        int age=sc.nextInt();
        System.out.println("请输入学习性别:");
        String sex=sc.next();
        //2.将信息封装到对象中
        Student student=new Student(sname,sno,age,sex);
        //3.将封装好的对象放到数组中
        students[count]=student;
        //cuont++记录数据数量
        count++;
        System.out.println("添加成功");
    }

}
