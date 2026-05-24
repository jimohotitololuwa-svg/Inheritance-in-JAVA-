class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bite() {
        System.out.println("Dog is biting, from Dog class");
    }
}

class Goat extends Animal {// single inheritance-(direct inheritance e.g from father to son, from mother to child )

    void goat(){
        System.out.println("goat is stubborn");
    }
}

class Puppy extends Dog{
    void weep(){
        System.out.println("puppy is weeping");
    }
} //multilevel inheritance-(indirect inheritance e.g from grandfather to father to son, from grandmother to mother to child) 

public class Main{
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); //inherited from animal method
        dog.bark(); // Dog's own method
           
           
           
        Puppy puppy = new Puppy();
        puppy.eat(); //inherited from animal method
        puppy.weep(); //Puppy's own method
        puppy.bark(); //inherited from Dog method
    }

}