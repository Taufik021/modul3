package Tugas_1;

public class MainApp {
    public static void main(String[] args) {
        Doktor doktor = new Doktor("Taufik S.Kom", 103, 02,
                "Informatika");
        Patient patient = new Patient("PPICKK",
                222, doktor, "Teknik");


        Hospital hospital = new Hospital("City General Hospital",
                "212 Main Street", patient);
        hospital.printHospitalDetails();

        System.out.println();
        doktor.appLyBonus();
        doktor.printDedails();
    }
}

