package basic;

public class BreakAndContinue {
    public static void main(String[] args) {
        // * Break pada perulangan berfungsi untuk menghentikan perulangannya.
        // * Continue pada perulangan berfungsi untuk menghentikan perulangan saat ini dan melanjutkan ke perulangan selanjutnya

        // implementasi break
        var count1 = 1;
        System.out.println("--- implementasi break ---");
        while (true) {
            System.out.println("perulangan " + count1);
            count1++;
            if(count1 > 10){
                break;
            }
        }

        // implementasi Continue
        System.out.println("--- implementasi Continue ---");
        for (int i = 1; i < 10.; i++) {
            if(i % 2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }
}
