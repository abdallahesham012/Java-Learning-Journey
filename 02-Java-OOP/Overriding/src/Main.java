public class Main {
    public static void main(String[] args) {

        /*
        Overriding happens when a child class provides its own version of a method that already exists in the parent class.

        >> Same method name + same parameters, but different implementation.
         */

        Animal a = new Animal();
        Dog d = new Dog("German", 5, "Brown");
        a.sound(); // Animal makes a sound
        d.sound(); // Dog barks

        //****toString****
        // toString() is a method used to convert an object into a readable String (text).
        // is used to represent an object as a readable string.

        System.out.println(a); // without toString method >> ClassName@hashcode >> Animal@2a84aee7
        System.out.println(d); // using toString in this class >> readable string >> Dog{color='Brown', age=5, name='German'}


        /*
        >> Polymorphism
        Feature	        Overriding	        Overloading
        Class	        Parent & Child	    Same class
        Method name	    Same	            Same
        Parameters	    Same	            Different
        Purpose	Change  behavior	        Add variations

         */
    }
}