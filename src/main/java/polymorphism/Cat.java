package polymorphism;

public class Cat extends Animal {

    private int lives;

    public Cat(String name, int lives) {
        super(name);
        this.lives = lives;
    }

    public String speak() {
        return "Meow";
    }

    public String getDetails() {
        return getName() + " (Cat) says: " + speak();
    }
}
