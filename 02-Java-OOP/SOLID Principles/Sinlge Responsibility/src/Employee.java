public class Employee {
    private String name;
    // ... تفاصيل الموظف الأخرى

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/*
>> BAD

class Employee {
    public void saveToDatabase() {
        // منطق حفظ بيانات الموظف في قاعدة البيانات
        System.out.println("Employee data saved to DB.");
    }

    public void calculateSalary() {
        // منطق حساب الراتب
        System.out.println("Salary calculated.");
    }

    // ... تفاصيل الموظف الأخرى (الاسم، المعرف، إلخ)
}

 */
