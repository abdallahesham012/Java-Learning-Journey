public class Main {
    public static void main(String[] args) {
        Developer ob = new Developer();
        System.out.println(ob.phone);
                   /*
                   I'm Parent Class
                   I'm Developer The Child Of Employee
                   0
                   */
        System.out.println(ob.getProjectName()); // null

        Developer ob2 = new Developer("Dodo", "abdohosh100@gmail.com", 50152933, "H1", "Cairo", "OOP");
        System.out.println(ob2.address); //Cairo
        System.out.println(ob2.getProjectName()); // OOP

        Developer ob3 = new Developer();
        System.out.println(ob3.phone);
                   /*
                   I'm Parent Class
                   I'm Developer The Child Of Employee
                   0
                   */

        Employee ob4 = new Employee();
        System.out.println(ob4.name);
                   /*
                   I'm Parent Class
                   null
                   */
        Employee ob5 = new Employee("Dodo", "abdohosh100@gmail.com", 50152933, "H1", "Cairo");
        System.out.println(ob5.name); //Cairo
    }
}