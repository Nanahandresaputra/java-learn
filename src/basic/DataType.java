package basic;

public class DataType {
    public static void main(String[] args) {
        // Number => yang paling umum dipakai int (4 bytes) dan long (8 bytes)
        int age = 32;
        long amount = 75000;

        System.out.println("--- Number ---");
        System.out.println(age);
        System.out.println(amount);
        
        // char(untuk satu karakter) & String
        char c = 'C';
        char p = 'P';
        char m = 'M';
        String name  = "Nana Handre";
        
        System.out.println("--- char & String ---");
        System.out.print(c);
        System.out.print(p);
        System.out.println(m);
        System.out.println(name);
        
        // boolean
        boolean isAdmin = true;
        boolean isCustomer = false;
        
        System.out.println("--- boolean ---");
        System.out.println(isAdmin);
        System.out.println(isCustomer);

    }
}
