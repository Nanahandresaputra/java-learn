package oop.polymorphism;

class Parent{
    String name;

    void doIt(){
        System.out.println("access from parent");
    }
}

class Child extends Parent {
    String name = "Child Name";
    void doIt(){
        System.out.println("acces from child");
    }
}
