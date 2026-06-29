/**
 The *** Inheritance *** >> The Parent Class
 * >> The Child is "" Developer "" Class
 */
public class Employee {
    protected String name;
    protected String email;
    protected long phone;
    protected String department;
    protected String address;

    public Employee() {
        System.out.println("I'm Parent Class");
    }

    public Employee(String name, String email, long phone, String department, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}