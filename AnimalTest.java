import java.util.ArrayList;

public class AnimalTest {
    public static void main(String[] args) {

        ArrayList<Animal> list = new ArrayList<Animal>();

        try {
            list.add(new Dog("Rex", 5));
            list.add(new Cat("Whiskers", 3));
        } catch (InvalidAnimalException e) {
            System.out.println("Error creating animal: " + e.getMessage());
        }

        for (Animal animal : list) {
            System.out.println(animal.getDescription());
            System.out.println("Sound: " + animal.makeSound());
            System.out.println(animal);
            System.out.println();
        }

        System.out.println("--- Testing invalid age (-1) ---");
        try {
            Animal invalid = new Dog("BadDog", -1);
        } catch (InvalidAnimalException e) {
            System.out.println("InvalidAnimalException caught: " + e.getMessage());
        }
    }
}