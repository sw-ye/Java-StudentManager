package com.atsw.studentmanager;

public class ArrayUtils {
    private ArrayUtils() {
    }
    public static int findIndexBysno(Student[] students,int sno,int count){
        for(int i=0;i<count;i++){
            if(students[i].getSno()==sno){
                return i;
            }
        }
        return -1;
    }
}
