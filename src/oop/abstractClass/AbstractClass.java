package oop.abstractClass;

abstract class Location {
    public String name;
    public String longitude;
    public String latitude;
}

class City extends Location {
    void showLocation (){
        System.out.println("City location " + super.name + ", " + "long/lat: " + super.longitude + "/" + super.latitude );
    }
}