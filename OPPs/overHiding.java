class OverHidingAnimal {
     void sound() {
        System.out.println("Animal makes a sound");
    }
}

class OverHidingDog extends OverHidingAnimal {
     void sound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

public class overHiding {
    public static void main(String[] args) {
        OverHidingAnimal a = new OverHidingDog();
        OverHidingDog d = new OverHidingDog();
        a.sound();
        d.sound();
    }
}