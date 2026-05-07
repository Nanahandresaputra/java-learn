package classDetail;

// ========= static import
import static classDetail.StaticKeyword.EMPLOYEE_NAME;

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
        String applicationInfo = Application.NAME+ " Processor available " +  Application.PROCESSOR;
        System.out.println("--- static block ---");
        System.out.println(applicationInfo);

        // static import (checking)
        System.out.println("--- static import (check) ---");
        System.out.println(EMPLOYEE_NAME);

        // ========= record class (tutorial pakai java 14 masih experimental)
        //:: record class bersifat immutable (tidak bisa diubah)
        RecordClass recordClass = new RecordClass("Johanes", 23);
        System.out.println("--- record class ---");
        System.out.println(recordClass.name());
        System.out.println(recordClass.age());
    }

}
