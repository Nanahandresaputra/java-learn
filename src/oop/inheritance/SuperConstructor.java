package oop.inheritance;

// :: ketika class parent nya memiliki constructor maka class turunannya wajib mengakses constructor yang ada
// di class parent nya (jika tidak ada maka tidak usah diakses pun tidak apa)
class EmployeeThree {

    String name;

    EmployeeThree(String name) {
        this.name = name;
    }
}

class ManagerThree extends EmployeeThree {

    public ManagerThree(String name) {
        super(name); // constructor di class parent nya wajib diakses jika tidak akan error
    }

    void sayHello() {
        System.out.println("Hello " + super.name);
    }


}
