public class Main {
    public static void main(String[] args) {
        Static ob = new Static("Ali", "123589");
        ob.display();
              /*
            Done register
            name is Ali
            ID is 1
            Faculty is Computer Science
            Password is 123589
              */

        Static ob2 = new Static("Ahmed", "1244841289");
        ob2.display();
              /*
            Done register
            name is Ahmed
            ID is 2
            Faculty is Computer Science
            Password is 1244841289
              */

        Static ob3 = new Static("Abdo", "12");
        ob3.display();
              /*
            Weak password, Not register
            name is null
            ID is 2
            Faculty is Computer Science
            Password is null
              */

        Static ob4 = new Static("Nada", "18552003");
        ob4.display();
              /*
            Done register
            name is Nada
            ID is 3
            Faculty is Computer Science
            Password is 18552003
              */

        ob4.login(3, "18552003"); // Login Successfully

        ob4.login(1, "18552003"); // Not valid Data

        ob4.login(3, "18562003"); // Not valid Data


        // Calling Static methods
        System.out.println(Static.add(5,6)); // 11 >> using Class_name.Method_name >> not object_name.
        // so the static methods or static variable don't need to create objects to call it
        // all methods int Math class is static so when use MAth class we don't create a new object
        // we use Math.abs(-1) and so on ...
    }
}