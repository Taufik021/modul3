package Tugas_1;

public class Hospital {
    public String hosptalName;
    public String address;
    public Patient patient;

    public Hospital(String hosptalName, String address, Patient patient) {
        this.hosptalName = hosptalName;
        this.address = address;
        this.patient = patient;
    }

    public void printHospitalDetails() {
        System.out.println("Hospital name : " + hosptalName);
        System.out.println("Address : " + address);
        patient.printPatrientDetails();
    }
}

