public class Main {
    public static void main(String[] args) {

        // D — Dependency Inversion Principle: High-level modules should depend on abstractions, not concrete implementations.

        Database database = new MySqlDatabase(); // or new PostgresDatabase()
        UserService userService = new UserService(database);
        userService.process();
    }
}