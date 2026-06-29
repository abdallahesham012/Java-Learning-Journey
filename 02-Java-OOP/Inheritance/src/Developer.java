/**
 >> *** Inheritance ***
 * The child of Employee
 */
public class Developer extends Employee {

    private String projectName;

    public Developer() {
        System.out.println("I'm Developer The Child Of Employee");
    }

    public Developer(String name, String email, long phone, String department, String address, String projectName) {
        super(name, email, phone, department, address); // Use constructor of parent class
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }


}