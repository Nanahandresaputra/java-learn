package basic;

public class DoWhileLoop {
    public static void main(String[] args) {
    
        // do while loop akan melakukan minimal 1x perulangan walau kondisi di awalnya sudah salah
        
        int counterOne = 100;
        int counterTwo = 1;
        // do while false condition
        System.out.println("--- do while false condition ---");
        do {
            System.out.println(counterOne);
            counterOne ++;
        } while (counterOne <= 10);
         // do while true condition
        System.out.println("--- do while true condition ---");
        do {
            System.out.println(counterTwo);
            counterTwo ++;
        } while (counterTwo <= 10);
    }
}
