package com.Hospital.Patient;

public class Patient {
    int patientId;
    String patientName;
    int age;
    String disease;
    public Patient(int patientId,String patientName,int age,String disease){
        this.patientId=patientId;
        this.patientName=patientName;
        this.age=age;
        this.disease=disease;
    
    }
    public int getId(){
       return patientId;
    }
    public String getName(){
        return patientName;
    }
    public int getage(){
        return age;
    }
    public String getdisease(){
        return disease;
    }
    public void displayPatient(){
        System.out.println("Id:-"+patientId);
        System.out.println("Name:-"+patientName);
        System.out.println("age:-"+age);
        System.out.println("Disease:-"+disease);
    }
}
