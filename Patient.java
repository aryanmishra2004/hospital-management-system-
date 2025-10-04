public class Patient extends Person {
    private String disease;

    public Patient(String name, int age, String disease) {
        super(name, age);
        this.disease = disease;
    }

    @Override
    public void role() {
        System.out.println("Role: Patient");
    }

    @Override
    public void showDetails() {
        System.out.println("Patient Name: " + name + ", Age: " + age + ", Disease: " + disease);
    }
}
