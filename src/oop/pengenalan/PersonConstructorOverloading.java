package oop.pengenalan;

public class PersonConstructorOverloading {
    // konsep constructor overloading secara konsep sama dengan method overloading (ada di materi basic)
    String name;
    int age;
    final String country = "Indonesia";

    // constructor opsional
    PersonConstructorOverloading() {
    } //

    PersonConstructorOverloading(String paramName){
        name = paramName;
    }

    PersonConstructorOverloading(String paramName, int paramAge){
        name = paramName;
        age = paramAge;
    }

    String sayHello(){
        return  "Hello " + name + " from " + country;
    }

    String personInformation () {
        return name + " age " + age;
    }

    
}
