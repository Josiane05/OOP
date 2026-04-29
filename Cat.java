public class Cat extends Animal {

    public Cat(String name, int age) throws InvalidAnimalException {
        super(name, age);
    }

    public String makeSound() {
        return "Meow";
    }

    public String getDescription() {
        return "Cat named " + name;
    }
}