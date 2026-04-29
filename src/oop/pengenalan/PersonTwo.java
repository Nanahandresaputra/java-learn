package oop.pengenalan;

public class PersonTwo {
    String name;
    String address;
    final String country = "Indonesia";
    public String sayPerson(String status) {
        return "Hello " + name + " from " + address + ", " + country + " dengan status " + status;
    }
}
