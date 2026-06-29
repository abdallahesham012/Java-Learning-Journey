public class Dog extends Animal{

    String name = "Dog";


    // Access Parent Class Methods
    void sound() {
        super.sound(); // call parent method
        System.out.println("Dog barks");
    }


    // Access Parent Class Variable
    void printName() {
        System.out.println(super.name); // Animal
        System.out.println(this.name);  // Dog
    }
    /*
    Keyword	  Refers to
    this	  current object
    super	  parent object
     */


    // Call Parent Constructor
    Dog() {
        super(); // calls Animal constructor
        System.out.println("Dog constructor");
    }


}
