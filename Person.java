public abstract class Person implements PersonActions {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public abstract void role();
}
