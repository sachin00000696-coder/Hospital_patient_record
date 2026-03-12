package com.Hospital.Service;

import java.util.*;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.Hospital.Exception.InvalidAgeException;
import com.Hospital.Exception.PatientNotFoundException;
import com.Hospital.Patient.Patient;

public class HospitalService {

    public void addPatient(Patient p) throws IOException {

        try {

            if (p.getage() < 0 || p.getage() > 120) {
                throw new InvalidAgeException("Entered age is Invalid");
            }

            FileWriter f = new FileWriter("patient details.txt", true);

            f.write(p.getId() + "," + p.getName() + "," + p.getage() + "," + p.getdisease());
            f.write("\n");

            f.close();

            System.out.println("Details of patient added successfully");

        } 
        catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    public void searchPatient(int patientId) {

        try {

            FileReader f = new FileReader("patient details.txt");
            Scanner sc = new Scanner(f);

            boolean found = false;

            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                String data[] = line.split(",");

                int id = Integer.parseInt(data[0]);

                if (patientId == id) {

                    System.out.println("Id: " + data[0]);
                    System.out.println("Name: " + data[1]);
                    System.out.println("Age: " + data[2]);
                    System.out.println("Disease: " + data[3]);

                    found = true;
                    break;
                }
            }

            sc.close();

            if (!found) {
                throw new PatientNotFoundException("Patient not found");
            }

        } 
        catch (PatientNotFoundException e) {
            System.out.println(e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Error reading file");
        }
    }
   
public void displayPatients() {

    try {

        FileReader f = new FileReader("patient details.txt");
        Scanner sc = new Scanner(f);

        while (sc.hasNextLine()) {

            String line = sc.nextLine();
            String data[] = line.split(",");

            System.out.println("Id: " + data[0]);
            System.out.println("Name: " + data[1]);
            System.out.println("Age: " + data[2]);
            System.out.println("Disease: " + data[3]);

            System.out.println("--------------------");
        }

        sc.close();

    } 
    catch (Exception e) {
        System.out.println("Error reading file");
    }
}
    
}