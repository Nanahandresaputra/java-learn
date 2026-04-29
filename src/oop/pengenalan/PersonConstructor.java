package oop.pengenalan;

public class PersonConstructor {
    String name;
    String address;

    PersonConstructor(String paramName, String paramAddress){
        name = paramName;
        address = paramAddress;
    }

     String sayHello(){
        return  "Hello my name is " + name + " from " + address;
    };
}
