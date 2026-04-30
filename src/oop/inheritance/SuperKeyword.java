package oop.inheritance;

class Car {
    String brand;
    String type;

    void carInfo () {
        System.out.println("Brand " + this.brand + " Type " + this.type);
    }
}

class Toyota extends Car {
    @Override
    void carInfo () {
        System.out.println("Toyota " + type);
    }

    void carBrandInfo () {
        super.carInfo(); // method ini mengakses dari class parent nya
    }
}
