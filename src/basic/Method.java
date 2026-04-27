package basic;

public class Method {

    // method
    static void sayHelloWorld() {
        System.out.println("Method biasa --> say hello world!");
    }

    // method parameter
    static void sayHelloName(String name, String lastName) {
        System.out.println("Method parameter --> Hello " + name + " " + lastName);
    }

    // method return value
    static int count(int value1, String operation, int value2) {
        switch (operation) {
            case "+":
                return value1 + value2;
            case "-":
                return value1 - value2;
            default:
                return 0;
        }
    }

    static String sayHelloPeople(String name, String from) {
        String toSay = "Hello " + name + " from" + from;
        return toSay;
    }

    // method overloading => kemampuan untuk membuat method dengan nama yang sama
    // lebih dari satu kali
    // syarat => data paremeter nya harus beda (entah jumlah, tipe data, dll)
    static void sayWelcome() {
        System.out.println("Welcome to Majalengka");
    }
    static void sayWelcome(String place) {
        System.out.println("Welcome to " + place);
    }
    static void sayWelcome(String place, String visitor) {
        System.out.println("Welcome " + visitor + " to " + place);
    }
    public static void main(String[] args) {
        // istilah method di java itu sama dengan function di bahasa pemrograman lain

        // method
        sayHelloWorld();
        // method parameter
        sayHelloName("Jack", "Sparrow");
        sayHelloName("Benjamin", "Sesko");
        // method return value
        int product1 = 32;
        int product2 = 12;
        var totalSum = count(product1, "+", product2);
        var totalDifference = count(product1, "-", product2);
        String name = "Mamat";
        String from = "Milan, Italia";
        String sayHelloToPople = sayHelloPeople(name, from);

        System.out.println("Method return value -----> total sum = " + totalSum);
        System.out.println("Method return value -----> total difference = " + totalDifference);
        System.out.println("Method return value -----> say to " + sayHelloToPople);

        // method overloading
        sayWelcome();
        sayWelcome("Jakarta");
        sayWelcome("Bekasi", "Ronaldo");
    }
}
