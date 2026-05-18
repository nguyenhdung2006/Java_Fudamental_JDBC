package ss10;

class Animal {

    private String name;

    public Animal (String name) {
        this.name = name;
    }

    public void makeSound() {

    }
}

class Dog extends Animal {

    public Dog (String name) {
        super(name);
    }

    @Override
    public void makeSound() {

    }
}

public class Kha1 {

    public static void main(String[] args) {

        Dog d = new Dog("Buddy");
        d.makeSound();
    }
}
