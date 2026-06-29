public class Main {

    // Polymorphism >> Function Overloading
    public static void change(int x) {
        x++;
    }

    public static void change(Integer x) {
        x++;
    }

    public static void change(String s) {
        s = "Dodo";
    }

    public static void change(int arr[]) {
        arr = new int[]{5, 6, 7};
    }

    public static void change(Refrence ob) {
        ob.x++;
    }

    public static void main(String[] args) {
        // Call By Value
        int x = 5;
        change(x);
        System.out.println(x); //5 >> Because it calls by value, and it not like c++ fun(&x)
        // no it needs object to call by reference "All primitive variables call by value"

        String s = "Ali";
        change(s);
        System.out.println(s); // Ali

        Integer xx=5; // Wrapper classes calls by value
        change(xx);
        System.out.println(xx);

        int arr[] = {1, 2, 3};
        change(arr);
        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " "); // 1 2 3


        // Call By Refrences
        Refrence ob = new Refrence(1);
        change(ob);
        System.out.println(ob.x); // 2 >> Because objects called by References


        Refrence ob2 = new Refrence(5);
        ob2.change(ob2);
        System.out.println(ob2.x); // 6

    }
}