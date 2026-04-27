package basic;

public class ForLoop {
    public static void main(String[] args) {
        // for ForLoop

        System.out.println("--- Perulangna Angka ---");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

         System.out.println("--- Perulangan * ---");
        for (int i = 1; i <= 10; i++) {        
          System.out.println("*".repeat(i));
        }
        for (int i = 10; i >= 1; i--) {        
          System.out.println("*".repeat(i));
        }
    }
}
