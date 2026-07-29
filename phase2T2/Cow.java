class Animal {
    void makeSound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Cat Meows");
    }
}

class Cow extends Animal {
    void makeSound() {
        System.out.println("Cow Moos");
    }

    public static void main(String[] args) {
        Animal a;

        a = new Dog();
        a.makeSound();

        a = new Cat();
        a.makeSound();

        a = new Cow();
        a.makeSound();
    }
}