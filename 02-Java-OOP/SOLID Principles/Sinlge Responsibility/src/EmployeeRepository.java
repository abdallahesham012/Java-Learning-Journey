public class EmployeeRepository {

    public void save(Employee emp) {
        // منطق حفظ البيانات في قاعدة البيانات
        System.out.println("Employee " + emp.getName() + " saved to DB.");
    }

}
