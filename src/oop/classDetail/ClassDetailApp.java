package oop.classDetail;

public class ClassDetailApp {

    public static void main(String[] args) {
        // ====== toString()
        ToStringMethod toStringMethod = new ToStringMethod();
        ToStringMethodOverride toStringMethodOverride = new ToStringMethodOverride("ToStringOverride");

        System.out.println("---- toString() method ---");
        System.out.println(toStringMethod.toString());

        System.out.println("---- toString() method override ---");
        System.out.println(toStringMethodOverride.toString());

        // ====== equals() method
        // :: untuk membandingkan 2 variable berbeda (di bahasa pemrograman lain umumnya pakai operator ==) lebih lengkap di ppt
        EqualsMethod equalsMethod = new EqualsMethod("email1@mail.com");
        System.out.println("--- equals() method ---");
        System.out.println(equalsMethod.isSameName);
        equalsMethod.emailChecker();
        System.out.println("--- equals() override ---");

        // Alasan utama mengapa kita harus melakukan override pada metode .equals() adalah karena perilaku bawaan (default) dari Java sering kali tidak sesuai dengan kebutuhan logika bisnis kita.
        // compare equals method dari 2 class :: dengan override dan tanpa override
        // tanpa override
        EqualsMethod equalsMethod1 = new EqualsMethod("juju@mail.com");
        EqualsMethod equalsMethod2 = new EqualsMethod("juju@mail.com");
        System.out.println("--- equals dari 2 class tanpa override ---");
        System.out.println(equalsMethod1.equals(equalsMethod2)); // walaupun data nya sama tapi hasilnya akan false

        EqualsMethodOverride equalsMethodOverride1 = new EqualsMethodOverride("Naruto", 16);
        EqualsMethodOverride equalsMethodOverride2 = new EqualsMethodOverride("Naruto", 16);
        System.out.println("--- equals dari 2 class dengan override ---");
        System.out.println(equalsMethodOverride1.equals(equalsMethodOverride2));

        // ========== hasCode() method
        HashCodeMethod hashCodeMethod1 = new HashCodeMethod();
        HashCodeMethod hashCodeMethod2 = new HashCodeMethod();
        System.out.println("---- hashCode ----");
        System.out.println(hashCodeMethod1.hashCode());

        HasCodeMethodOverride hasCodeMethodOverride1 = new HasCodeMethodOverride("Johan", 7);
        HasCodeMethodOverride hasCodeMethodOverride2 = new HasCodeMethodOverride("Johan", 7);

        System.out.println("--- perbandingan dari 2 class tanpa override ---");
        System.out.println(hashCodeMethod1.equals(hashCodeMethod2)); // hascode nya akan berbeda walaupun kelihatannya sama
        System.out.println("--- perbandingan dari 2 class dengan override ---");
        System.out.println(hasCodeMethodOverride1.equals(hasCodeMethodOverride2)); // hasCode dari class nya akan sama
    }

}

// ::NOTE ================
// * Jika mengoverride equals maka override juga hashCode nya supaya konsisten
