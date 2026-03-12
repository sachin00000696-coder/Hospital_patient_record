package com.Hospital.Main;

import com.Hospital.Patient.Patient;
import com.Hospital.Service.HospitalService;
import com.Hospital.Exception.*;

import java.util.DuplicateFormatFlagsException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        try {

            System.out.println("Enter Patient ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Patient Name:");
            String name = sc.nextLine();

            System.out.println("Enter Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Disease:");
            String disease = sc.nextLine();

            Patient p = new Patient(id, name, age, disease);

            service.addPatient(p);

            System.out.println("\nAll Patients:");
            service.displayPatients();

            System.out.println("\nEnter ID to search:");
            int searchId = sc.nextInt();

            service.searchPatient(searchId);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}