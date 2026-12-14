package polymorphism;

public class Dog extends Animal {
    private String breed;

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    public String speak() {
        return "Woof";
    }

    public String getDetails() {
        return getName() + " (Dog) says: " + speak();
    }
}
