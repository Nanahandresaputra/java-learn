package oop.abstractClass;


abstract class Product {
    String name;
    abstract void showProductInfo();
}

class Laptop extends Product {
    @Override
    void showProductInfo(){
        System.out.println("Product name is " + super.name);
    }
}
