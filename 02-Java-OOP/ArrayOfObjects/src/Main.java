public class Main {
    public static void main(String[] args) {

        Car c1 = new Car("BMW", "V1", 200000);
        Car c2 = new Car("Toyota", "B6", 2022114);
        Car c3 = new Car("Ferrari", "E4", 44457520);


        // Different ways for creating array of objects

        // 1
        Car[] c4 = {c1, c2, c3};

        // 2
        // Create array of objects
        Car[] c5 = new Car[3];
        c5[0] = new Car();
        c5[0].name = "BMW";
        c5[0].model = "V1";
        c5[0].price = 200000;

        c5[1] = new Car();
        c5[1].name = "Toyota";
        c5[1].model = "B6";
        c5[1].price = 2022114;

        c5[2] = new Car();
        c5[2].name = "Ferrari";
        c5[2].model = "E4";
        c5[2].price = 44457520;

        // 3
        // Using Constructor "Best"
        Car[] c6 = {
                new Car("BMW", "V1", 200000),
                new Car("Toyota", "B6", 2022114),
                new Car("Ferrari", "E4", 44457520)
        };

        // Printing >> there is 2 ways

        for (int i = 0; i < c5.length; i++) {
            System.out.println(c5[i].name + " " + c5[i].model + " " + c5[i].price);
        }

        System.out.println();

        // using for each
        for (Car c : c5) {
            System.out.println(c.name + " " + c.model + " " + c.price);
        }

    }
}