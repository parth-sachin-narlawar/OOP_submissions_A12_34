// Parent (Super) class
class Animal {
    String name;
    void eat() { System.out.println(name + " eats"); }


// Single Inheritance: Dog extends Animal
class Dog extends Animal {
    void bark() { System.out.println(name + " barks!"); }
}

// Multilevel: Puppy → Dog → Animal
class Puppy extends Dog {
    void weep() { System.out.println(name + " weeps"); }
}

// Hierarchical: Cat also extends Animal
class Cat extends Animal {
    void meow() { System.out.println(name + " meows"); }
}

public static void main(String[] args) {
        Puppy p = new Puppy();
        p.name = "Tommy";
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // own method
}
}