public class Main {
    public static void main(String[] args) {

        // An interface is a blueprint of a class that contains abstract methods (methods without body).
        // It tells the class what to do, not how to do it.

       // Animal animal = new Animal(); >> Wrong
        Dog d = new Dog();
        d.sound(); // Dog barks

        /*
        ✔ Interface methods are public and abstract by default
        ✔ Variables are public static final (constants)
        ✔ Cannot create object of interface
        ✔ Class uses implements (not extends)

        >> Java does NOT support multiple inheritance with classes
           But supports it with interfaces
         */

    }
}

/*
One class → multiple abilities

interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class Smartphone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}
 */