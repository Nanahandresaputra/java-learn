package oop.interfaceJava;

public class InterfaceApp {

    public static void main(String[] args) {
        // penjelasan lengkap di ppt

        // interface biasa digunakan untuk kontrak di class childnya (lebih tepat daripada abstract class)
        // :: untuk mewariskan interface bisa menggunakan implements daripada exteds
        Toyota toyota = new Toyota();
        Lenovo lenovo = new Lenovo("Lenovo", "Laptop Lenovo Legion Y7000");

        System.out.println("--- interface ---");
        toyota.getProductInfo();
        toyota.getBrandName();

        lenovo.getProductInfo();
        lenovo.getBrandName();

        //======= interface inheritance
        Snack chiki = new Snack();

        System.out.println("--- interface inheritance ---");
        chiki.getProductInfo();
        chiki.getCategoryName();

        // multiple interface inheritance
        Packing packing = new Packing();

        System.out.println("--- multiple interface inheritance ---");
        packing.getBoxNumber();
        packing.getProductInfo();
        packing.getBrandInfo();

        // multiple implement interface inheritance 
        Fruit banana = new Fruit();
        System.out.println("--- multiple implement ---");
        banana.getProductInfo();
        banana.getBrandInfo();


        // ========== default method :: penjelasan lengkap di ppt
        // :: case ketika implementasi interface sudah banyak dan perlu tambahan method di interface nya tanpa          mewajibkan class turunannya meng override method tersebut
        SnackTwo chiki2 = new SnackTwo();

        System.out.println("--- default method in interface ---");
        chiki2.getProductInfo();
        chiki2.getExpiredInfo();

    }
}
