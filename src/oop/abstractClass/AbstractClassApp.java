package oop.abstractClass;

public class AbstractClassApp {
    public static void main(String[] args) {

        // ======= abstract class
        // var location = new Location(); => ini akan error karena abstract class tidak
        // boleh didefinisikan
        City city = new City();
        city.name = "Jakarta"; // name dari city diambil dari class location
        city.latitude = "0.243242";
        city.latitude = "-6.23424234";

        System.out.println("--- abstract class ---");
        city.showLocation();

        // ======== abstract method
        // :: method nya wajib di override di class childnya (access modifier nya tidak
        // boleh private)
        Laptop laptop = new Laptop();
        laptop.name = "Lenovo ThinkPad";

        System.out.println("--- abstract method ---");
        laptop.showProductInfo();

    }
}
