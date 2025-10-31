package Tugas_1;

public class Patient {
    public String name;
    public int recordNumber;
    public Doktor doktor;
    public String disease;

    public Patient(String name, int recordNumber, Doktor doktor, String disease) {
        this.name = name;
        this.recordNumber = recordNumber;
        this.doktor = doktor;
        this.disease = disease;
    }

    public void printPatrientDetails() {
        System.out.println("Patient Name : " + name);
        System.out.println("Recour Number : " + recordNumber);
        System.out.println("Disease : " + disease);
        System.out.println("Doktor in Charge : " + doktor);
    }

    public void updateDisease(String newDisease) {
        disease = newDisease;
        System.out.println("Disesase update to : " + disease);
    }
}

