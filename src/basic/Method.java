package basic;

public class Method {

    // method
    static void sayHelloWorld() {
        System.out.println("say hello world!");
    }

    // method parameter
    static void sayHelloName(String name, String lastName) {
        System.out.println("Hello " + name + " " + lastName);
    }

    // method return value
    static int count(int value1, String operation, int value2) {
        switch (operation) {
            case "+" -> {
                return value1 + value2;
            }
            case "-" -> {
                return value1 - value2;
            }
            default -> {
                return 0;
            }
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

    // recrusive method => method yang bisa memanggil dirinya sendiri
    static int factorialNumber(int value) {
        if(value == 1){
            return  1;
        } else {
            return  value * factorialNumber(value - 1);
        }
    }    

    static String stringReverse (String str) {
        if(str.isEmpty()){
            return  str;
        } else {
            return  stringReverse(str.substring(1)) + str.charAt(0);
        }
    }

    public static void main(String[] args) {
        // istilah method di java itu sama dengan function di bahasa pemrograman lain

        // method
        System.out.println("--- method biasa ---");
        sayHelloWorld();

        // method parameter
        System.out.println("--- method parameter ---");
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

        System.out.println("--- method return value ---");
        System.out.println("total sum = " + totalSum);
        System.out.println("total difference = " + totalDifference);
        System.out.println("say to " + sayHelloToPople);

        // method overloading
        System.out.println("--- method overloading ---");
        sayWelcome();
        sayWelcome("Jakarta");
        sayWelcome("Bekasi", "Ronaldo");

        // method recrusive
        System.out.println("--- method recrusive ---");
        System.out.println(factorialNumber(5));
        System.out.println(stringReverse("NANA HANDRE"));
    }
}
