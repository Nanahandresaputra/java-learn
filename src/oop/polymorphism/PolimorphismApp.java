package oop.polymorphism;

public class PolimorphismApp {

    static void typeCheckAndCast(Employee employee2) {
        // melakukan pengecekan type data sebelum dikonversi ke object lain
        if(employee2 instanceof Operational o){
            System.out.println("Hello Operational Manager " + o.name);
        } else if(employee2 instanceof Manager m){
            System.out.println("Hello Manager " + m.name);
        } else {
            System.out.println("Hello Employee " + employee2.name);
        }
    }

    public static void main(String[] args) {
        // polymorphism => kemampuan sebuah object berubah bentuk ke object lain
        // :: hubungan erat dengan Inheritance
        
        // implementasi
        Employee employee = new Employee("Nana");
        System.out.println("--- bentuk asal dari parent class ---");
        employee.sayHello();

        // employee bisa berubah bentuk jadi class childnya yaitu class Manager walaupun sudah didefinisikan sebagai class Employee
        employee = new Manager("Handre");
        System.out.println("--- perubahan bentuk ke class child nya ---");
        employee.sayHello();

        // hal yang sama perubahan bentuk object
        employee = new Operational("Saputra");
        employee.sayHello();

        // ========= Type Check and Cast => pengencekan dan konversi type data
        // :: penjelasan lengkap di ppt
        System.out.println("--- check and cast ---");
        typeCheckAndCast(new Employee("Johan"));
        typeCheckAndCast(new Manager("Yakobus"));
        typeCheckAndCast(new Operational("Joko"));

        // ======== variable hiding => masalah saat nama field di child sama dengan nama field di parent nya
        // :: efeknya field di parent nya nutupin field di childnya nya
        // ::=> solusi pakai super keyword
        System.out.println("--- variable hiding ---");
        Parent person = new Parent();
        person.doIt();
        person.name = "Parent Name";
        System.out.println(person.name);
        
        person = new Child();
        person.doIt();
        System.out.println(person.name); // name ini akan null karena mengambil name dari parent nya
    }
}
