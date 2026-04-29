package oop.pengenalan;

public class PengenalanApp {
    public static void main(String[] args) {
        // object => hasil intansiasi dari class :: membuat object menggunakan kata kunci new diikuti nama class nya
        Person person1 = new Person();
        Person person2 = new Person();

        System.out.println("--- object ---");
        System.out.println(person1);
        System.out.println(person2);

        // field/properties/attribute => data yang disispkan di dalam object
        PersonTwo joko = new PersonTwo();

        System.out.println("--- field ---");
        System.out.println(joko.country);

        // field manipulation
        PersonTwo anwar = new PersonTwo();
        anwar.name = "Anwar Sadad";
        anwar.address = "Bulakapal";

        System.out.println("--- field manipulation ---");
        System.out.println(anwar.name);
        System.out.println(anwar.address);
        System.out.println(anwar.country);

        // method dalam class
        System.out.println("--- method ---");
        System.out.println(anwar.sayPerson("Aktif"));
        
        // cunstructor => method yang akan dipanggil saat pertamakali object dibuat
        PersonConstructor customer = new PersonConstructor("Budi", "Tanjung Priok");

        System.out.println("--- constructor ---");
        System.out.println(customer.sayHello());

        // consturctor overloading
        PersonConstructorOverloading user1 = new PersonConstructorOverloading();
        PersonConstructorOverloading user2 = new PersonConstructorOverloading("Budie Arie");
        PersonConstructorOverloading user3 = new PersonConstructorOverloading("van Versie", 45);

        System.out.println("--- constructor overloading ---");
        System.out.println(user1.country);
        System.out.println(user2.sayHello());
        System.out.println(user3.personInformation());

        // memanggil constructor lain
        PersonCallConstructor userAdmin1 = new PersonCallConstructor("Nana Admin");

        System.out.println("--- memanggil constructor lain ---");
        System.out.println(userAdmin1.name);

        // Variable shadowing => kejadian ketika membuat nama variable yang sama di scope dengan nama variable di scope atas nya
        PersonVariableShadowing userAdmin2 = new PersonVariableShadowing("Budi", 34);

        System.out.println("--- variable shadowing ---");
        System.out.println(userAdmin2.name); // nilai name akan tetap Mark bukan Budi
        System.out.println(userAdmin2.age);

        // this keyword
        // solusi dari variable shadowing :: kata kunci this untuk mengakses object saat intansiasi
        PersonThisKeyword userOperator = new PersonThisKeyword("Bahlil", "Jakarta");

        System.out.println("--- this keyword ---");
        System.out.println(userOperator.name);
        System.out.println(userOperator.sayHello("Johan"));



    }
}
