import java.util.ArrayList;
import java.util.List;

public class Hospital {
    private List<Patient> patients = new ArrayList<>();
    private List<Doctor> doctors = new ArrayList<>();

    public void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient added successfully!");
    }

    public void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Doctor added successfully!");
    }

    public void showAllPatients() {
        System.out.println("=== Patients List ===");
        for (Patient p : patients) {
            p.showDetails();
        }
    }

    public void showAllDoctors() {
        System.out.println("=== Doctors List ===");
        for (Doctor d : doctors) {
            d.showDetails();
        }
    }
}
