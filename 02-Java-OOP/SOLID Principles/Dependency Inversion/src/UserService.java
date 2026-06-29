class UserService {

    private final Database database;

    public UserService(Database database) {
        this.database = database;
    }

    public void process() {
        database.connect();
    }
}

/* >> Bad Design

class MySqlDatabase {
    public void connect() {
        System.out.println("Connected to MySQL");
    }
}

class UserService {
    private MySqlDatabase database = new MySqlDatabase();

    public void process() {
        database.connect();
    }
}

UserService depends on concrete class
Hard to change DB (Postgres, Mongo, etc.)
Hard to test

 */