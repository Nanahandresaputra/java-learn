package oop.polymorphism;

class Employee {
    String name;
    Employee(String name){
        this.name = name;
    }

     void sayHello(){
        System.out.println("Hello Employee, my name is " + name);
    }

}

class Manager extends Employee {
    Manager(String name){
        super(name);
    }

    void sayHello(){
        System.out.println("Hello Manager, my name is " + this.name);
    }
}

class Operational extends Manager {

    public Operational(String name) {
        super(name);
    }

     void sayHello(){
        System.out.println("Hello Operational Manager, my name is " + this.name);
    }
    
}
