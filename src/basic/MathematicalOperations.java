package basic;

public class MathematicalOperations {
    public static void main(String[] args) {
        // Operasi Matematika Basic
        int a = 100;
        int b = 10;

        System.out.println("--- Operasi Matematika ---");
        System.out.println(a + b); //penjumlahan
        System.out.println(a - b); //pengurangan
        System.out.println(a * b); //perkalian
        System.out.println(a / b); //pembagian
        System.out.println(a % b); //module / sisa bagi
    
        // Augmented Assigments (Operasi ke matematika ke dirinya sendiiri)
        System.out.println("--- Augmented Assigments ---");
        a+=10;
        System.out.println(a);
        a-=10;
        System.out.println(a);
        a*=10;
        System.out.println(a);
        a/=10;
        System.out.println(a);
        a%=10;
        System.out.println(a);

        // Unary operator
        int initUnary = 10;
        boolean isAdmin = true;
        System.out.println("--- Unary Operator ---");
        System.out.println(++initUnary); //initUnary+1
        System.out.println(--initUnary); //initUnary-1
        System.out.println(-initUnary); //minus
        System.out.println(+initUnary); //plus (tidak wajib karena default angka memang positive)
        System.out.println(!isAdmin); // kebalikan dari value boolean

        // Operasi perbandingan
        int c = 100;
        int d = 100;
        int e = 50;
        
        System.out.println("--- Operasi perbandingan ---");
        System.out.println(c==d); //sama dengan
        System.out.println(c>=d); // lebih dari sama dengan
        System.out.println(c<=e); // kurang dari sama dengan
        System.out.println(e<c); // lebih dari
        System.out.println(d>e); // lebih dari
        System.out.println(c!=d); // tidak sama denagan

    }
}
