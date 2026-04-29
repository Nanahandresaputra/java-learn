package oop.pengenalan;

public class PersonCallConstructor {
    String name;
    String address;

    PersonCallConstructor(String paramName, String paramAddress) {
        name = paramName;
        address = paramAddress;
    }

    PersonCallConstructor(String paramName){
        this(paramName, null);
    }
    
}
