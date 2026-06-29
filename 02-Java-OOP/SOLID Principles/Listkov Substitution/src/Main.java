public class Main {
    public static void main(String[] args) {

        // L — Liskov Substitution Principle: Subtypes must be replaceable for their base types without breaking behavior.

        Shape shape=new Rectangle(5,6);
        System.out.println(shape.getArea());

        System.out.println();

        Shape shape2=new Square(10);
        System.out.println(shape2.getArea());
    }
}