public class Main {
    public static void main(String[] args) {

        // O — Open/Closed Principle: Software entities should be open for extension but closed for modification.

        AreaCalculator area = new AreaCalculator();

        Shape shape = new Rectangle(5, 6.5);
        System.out.println(area.calculateArea(shape));

        System.out.println();

        Shape shape2 = new Circle(7.9);
        System.out.println(area.calculateArea(shape2));
    }
}