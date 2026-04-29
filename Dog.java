public class Dog extends Animal {

    public Dog(String name, int age) throws InvalidAnimalException {
        super(name, age);
    }

    public String makeSound() {
        return "Woof";
    }

    public String getDescription() {
        return "Dog named " + name;
    }
}