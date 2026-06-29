public class Main {
    //int x = 5;

    static {
        System.out.println("I'm Static Block");
    } // I'm Static Block  >> "it's the first thing run"

    public static void main(String[] args) {
        // Static block is first compilation

        // x=10; >> Error because the main is static so the x must be static
    }
}