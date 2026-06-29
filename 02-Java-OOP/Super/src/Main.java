public class Main {
    public static void main(String[] args) {

        // super is a keyword used to refer to the parent (superclass) object.

        /*
        You use it when:
        1- There is inheritance
        2- You want to access parent class data or methods
         */

        Dog dog = new Dog(); /* >>  Animal constructor
                                    Dog constructor*/

        dog.sound(); /* >>  Animal sound
                            Dog barks*/

        dog.printName(); /* >>  Animal
                                Dog*/


    }
}