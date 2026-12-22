class calculator {
    int add(int a, int b) { return a+b; }
    double add(double a,double b){return a+b;}
    long add(long a,long b) { return a+b; }
}

class PolymorphismAnimal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class PolymorphismDog extends PolymorphismAnimal {
    void sound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

class PolymorphismCat extends PolymorphismAnimal {
    void sound() {
        System.out.println("Cat meows: Meow!");
    }
}

class PolymorphismDemo {
    void showAnimalSound(PolymorphismAnimal animal) {
        animal.sound();
    }
}

public class polymorphism {
    public static void main(String[] args) {
        calculator c = new calculator();
        int ans = c.add(3, 5);
        System.out.println(ans);

        double ans2 = c.add(3.656, 23.3232);
        System.out.println(ans2);

        PolymorphismDemo u = new PolymorphismDemo();
        PolymorphismAnimal dog = new PolymorphismDog();
        PolymorphismAnimal cat = new PolymorphismCat();

        u.showAnimalSound(dog);
        u.showAnimalSound(cat);
    }
}
