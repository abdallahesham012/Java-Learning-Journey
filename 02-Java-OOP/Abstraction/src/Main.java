public class Main {
    public static void main(String[] args) {

        /*
        Abstraction means hiding implementation details and showing only the important parts.
        >> You focus on what an object does, not how it does it.

        Abstract class cannot be instantiated (no new Animal())
        Can have:
        abstract methods (nobody)
        normal methods (with body)
         */

       //Animal animal = new Animal(); >> Abstract class cannot be instantiated (no new Animal())
        Dog d = new Dog();
        d.sound();
        d.eat();
    }
}