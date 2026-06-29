public class Static {
    private String name;
    private static int id = 0; // evey student have unique id so we but it by system
    private static String faculty = "Computer Science"; // faculty of all students is computer science >> Not need to change
    private String password;

    // Static method for class not for specific object it for all
    public static boolean validatePassword(String password) {
        if (password.length() < 6)
            return false;
        else
            return true;
    }

    public Static(String name, String password) {
        if (validatePassword(password)) {
            this.name = name;
            this.password = password;
            //   this.id = id;
            // " Static.faculty >> true" while " this.faculty >> wrong" >> the best is use class_name.static_value not this.
            id++;      // if not static the id will remain 1 for all but now will increase every time when call
            System.out.println("Done register");
        } else
            System.out.println("Weak password, Not register");

    }

    public void login(int id, String password) {
        if ((Static.id == id) && this.password.equals(password)) // To refer to Static Variable i need to refer ot by class not "this."
            System.out.println("Login Successfully");
        else
            System.out.println("Not valid Data");
    }


    public void display() {
        System.out.println("name is " + name + "\nID is " + id + "\nFaculty is " + faculty + "\nPassword is " + password);
    }

    // Adding Static method and know how to call this method >> using class_name.method_name
    public static int add(int a, int b) {
        return a + b;
    }
}
