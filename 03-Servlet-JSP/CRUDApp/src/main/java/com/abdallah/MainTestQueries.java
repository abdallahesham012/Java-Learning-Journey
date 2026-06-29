package com.abdallah;

public class MainTestQueries {
    public static void main(String[] args) throws Exception {
        StudentQuery dao = new StudentQuery();

        // Insert
//        dao.insertStudent(new Student("Abdallah", "abdohosh100@mail.com", "01270152933"));
//        dao.insertStudent(new Student("Dodo", "dodo@gmail.com", "01245242121"));
//        dao.insertStudent(new Student("Ali", "ali@gmail.com", "01012548556"));
//        dao.insertStudent(new Student("sara", "sara@gmail.com", "0114870021"));
//        dao.insertStudent(new Student("Ta7a", "ta7a@gmail.com", "0103252221"));
//          dao.insertStudent(new Student("VOIS", "vois@gmail.com", "010000000"));	
        
        // Read
        dao.readStudents().forEach(s -> System.out.println(s.getId()+" "+s.getName()+" "+s.getEmail()+" "+s.getPhone()));

        // Update
        Student st = new Student(1, "Abdallah", "abdalla.hesham135@gmail.com", "01270152933"); // Update Gmail
        dao.updateStudent(st);
        
        // Delete
        //dao.deleteStudent(4);
        
    }
}
