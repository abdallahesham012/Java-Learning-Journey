public class Animal {

    protected String name;
    protected int age;
    protected String color;

    Animal() {
    }

    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}
