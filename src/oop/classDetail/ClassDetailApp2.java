package oop.classDetail;

import static oop.classDetail.StaticKeyword.*;

public class ClassDetailApp2 {
    // ====== final class
    // :: clas yang sudah fix/final (jadi class nya tidak bisa diturunkan lagi)
    // ===== Detail implementasi di file FinalClass.java ====

    // ====== final method
    // :: method yang sudah fix/final (jadi method nya tidak bisa dioverride di class childnya)
    // ===== Detail implementasi di file FinalMethod.java ====
    public static void main(String[] args) {
        // ===== Inner class
        // :: class didalam class (peruntukannya jika ada class yang hanya dipakai khusus di class itu)
        // akses inner class
        Company company = new Company();
        Company.Employee employee = company.new Employee();

        company.setName("CPM");
        employee.setName("Nana");

        String companyName = company.getName();
        String employeeName = employee.getName();

        System.out.println("--- inner class ---");
        System.out.println("Company Name" + companyName);
        System.out.println("Employee Name" + employeeName);

        System.out.println("--- inner class (acces outer class) ---");
        employee.getEmployeeInfo();

        //========= static keyword
        //:: bisa akses langsung field/method atau class tanpa melalui object 
        String application = Constant.APPLICATION;
        String version = Constant.VERSION;

        System.out.println("---- static keyword ---");
        System.out.println(application);
        System.out.println(version);

        // static method
        System.out.println("---- static method ---");
        Constant.getAppInfo();

        // static inner class
        Country.City city = new Country.City();
        city.setName("Jakarta");
        System.out.println("---- static inner class ---");
        System.out.println(city.getName());

        // static block
        String applicationInfo = Application.NAME + " Processor available " + Application.PROCESSOR;
        System.out.println("--- static block ---");
        System.out.println(applicationInfo);

        // static import (checking)
        System.out.println("--- static import (check) ---");
        System.out.println(EMPLOYEE_NAME);

        // ========= record class (tutorial pakai java 14 masih experimental)
        //:: record class bersifat immutable (tidak bisa diubah)
        RecordClass recordClass1 = new RecordClass("Johanes", 23);
        RecordClass recordClass2 = new RecordClass("Tono");
        RecordClass recordClass3 = new RecordClass(12);
        System.out.println("--- record class ---");
        System.out.println(recordClass1.toString());
        System.out.println(recordClass2.toString());
        System.out.println(recordClass3.toString());

        // =========== enum class
        // :: class yang berisikan nilai terbatas yang sudah ditentukan
        // cara akses enum class
        UserApp userApp1 = new UserApp();
        UserApp userApp2 = new UserApp();
        userApp1.setName("Nana");
        userApp1.setRole(UserRole.ADMIN);
        userApp2.setName("Joko");
        userApp2.setRole(UserRole.OPERATION);

        System.out.println("--- enum class ---");
        System.out.println("User info " + userApp1.getName() + " role " + userApp1.getRole());
        System.out.println("User info " + userApp2.getName() + " role " + userApp2.getRole());
        System.out.println("--- enum class member ---");
        System.out.println(userApp1.getName() + " Role description " + userApp1.getRole().getDescription());
        System.out.println(userApp2.getName() + " Role description " + userApp2.getRole().getDescription());
        // konversi enum
        String roleAdmin = UserRole.ADMIN.name(); // konversi enum ke string
        UserRole roleHr = UserRole.valueOf("HR"); // konversi string ke enum
        UserRole[] allRoles = UserRole.values(); // get semua data enum
        System.out.println("--- enum conversion ---");
        System.out.println(roleAdmin);
        System.out.println(roleHr);
        for (var role : allRoles) {
            System.out.println(role);
        }

        // ====== exception error
        // implementasi
        LoginServices loginServices = new LoginServices(null, "admin123");

        System.out.println("--- exception error ---");
        // :: untuk memanggil exception taruh di try-catch
        try {
            ValidationReqUtil.validate(loginServices);
        } catch (ValidationException e) {
            System.out.println("Error message --> " + e.getMessage());
        }

        // ====== StackTraceElement class
        // :: berisikan informasi (class, file bahkan baris) lokasi terjadinya error
        System.out.println("--- StackTraceElement class ---");
        StackTraceElementError.checkError();

    }

}
