package oop.pengenalan;

public class PersonThisKeyword {
    String name;
    String address;

    PersonThisKeyword(String name, String address){
        this.name = name;
        this.address = address;
    }

    String sayHello (String name){
        return "Hello " + name + ", My name is " + this.name;
    }
}
