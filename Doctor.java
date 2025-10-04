public class Doctor extends Person {
    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    public void role() {
        System.out.println("Role: Doctor");
    }

    @Override
    public void showDetails() {
        System.out.println("Doctor Name: " + name + ", Age: " + age + ", Specialization: " + specialization);
    }
}
