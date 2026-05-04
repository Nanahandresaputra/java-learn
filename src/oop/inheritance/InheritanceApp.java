package oop.inheritance;

public class InheritanceApp {
    public static void main(String[] args) {
        //=============== Inheritance Basic
        Employee employee1 = new Employee();
        Manager manager1 = new Manager();

        // mengakses class parent nya
        employee1.name = "Joko";
        employee1.role = "Back Office";

        // mengakses class childnya :: class Manager dapat pewarisan dari class Employee
        manager1.name = "Albert";
        manager1.role = "Manager Operational";

        System.out.println("--- Inheritance ---");
        employee1.employeeInfo();
        manager1.employeeInfo();

        // =========== Method MethodOverriding
        // :: kemampuan untuk mendeklarasikan ulang method di child class yang sudah ada di parent class
        EmployeeTwo employee2 = new EmployeeTwo();
        ManagerTwo manager2 = new ManagerTwo();

        employee2.name = "Benjamin";
        employee2.role = "Precident";

        manager2.name = "Maguire";
        manager2.status = "inactive";

        System.out.println("--- method overriding ---");
        employee2.employeeInfo();
        manager2.employeeInfo();

        // ========== Super Keyword
        // :: kemampuan untuk mengakses method dari class parentnya (dan juga untuk mengatasi variable shadowing di child class)
        Toyota toyota = new Toyota();
        toyota.type = "Kijang Inova";
        toyota.brand = "Toyota";

        System.out.println("--- super Keyword ---");
        toyota.carInfo();
        toyota.carBrandInfo();

        // =========== Super Constructor
        // :: kemampuan untuk mengakses constructor dari class parent nya => syarat nya harus didalam constructur childnya
        ManagerThree manager3 = new ManagerThree("Johan");

        System.out.println("--- super constructor ---");
        manager3.sayHello();
    
    }
}
