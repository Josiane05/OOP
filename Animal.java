public abstract class Animal implements Describable {
    protected String name;
    protected int age;

    public Animal(String name, int age) throws InvalidAnimalException {
        if (age < 0) {
            throw new InvalidAnimalException("Age cannot be negative. Provided age: " + age);
        }
        this.name = name;
        this.age = age;
    }

    public abstract String makeSound();

    public String toString() {
        return "Name: " + name + " | Age: " + age;
    }
}