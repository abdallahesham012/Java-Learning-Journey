public class Dog extends Animal {

    Dog(String name, int age, String color) {
        super(name, age, color);
    }

    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    @Override
    public String toString() {
        return "Dog{" +
                "color='" + color + '\'' +
                ", age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}