package oop.inheritance;

class EmployeeTwo {
    String name;
    String role;
    String status;

    void employeeInfo (){
        System.out.println("Hello " + this.name + ", you role is " + this.role);
    }
}

class ManagerTwo extends EmployeeTwo {
    @Override
    void  employeeInfo () {
        if(this.status.toUpperCase().equals("INACTIVE")){
            System.out.println("Mr/Ms " + this.name + " status " + this.status.toUpperCase());
        } else {
            System.out.println("Employee name is " + this.name + " status ACTIVE");
        }
    }
}
