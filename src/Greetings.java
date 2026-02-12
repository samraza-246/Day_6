interface Greeting {
    void sayHello();
}

public class Greetings {
    public static void main(String[] args) {
        // Implement Greeting using an anonymous inner class
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello! Welcome to KIIT University.");
            }
        };

        // Call the method
        greet.sayHello();
    }
}
