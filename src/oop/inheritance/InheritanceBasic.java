package oop.inheritance;

 class Employee {
    String name;
    String role;

    void employeeInfo () {
        System.out.println("Employee name " + this.name + ", role " + this.role);
    }
}

class Manager extends Employee {
}
