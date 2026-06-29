public class Main {
    public static void main(String[] args) {
        // default constructor
          Constructor ob = new Constructor();
          ob.getValues();
            /*
            age is 0
            name is null
            amount is 0.0
            */

            // parameterized constructor
            Constructor ob2 = new Constructor(20);
            ob2.getValues();
            /*
            age is 20
            name is null
            amount is0.0
            */

            Constructor ob3 = new Constructor(20,"Nada",2000f);
            ob3.getValues();
            /*
            age is 20
            name is Nada
            amount is 2000.0
            */

            Constructor ob4 = new Constructor(52,"Ali",200f,"Red");
            ob4.getValues();
            /*
            age is 52
            name is Ali
            amount is 200.0
            */

            // copy Constructor
            Constructor ob5 = new Constructor(ob4);
            ob5.getValues();
            /*
            age is 52
            name is Ali
            amount is 200.0
            */

            Constructor ob6 = new Constructor(ob3);
            ob6.getValues();
            /*
            age is 20
            name is Nada
            amount is 2000.0
            */

    }
}