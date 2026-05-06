package classDetail;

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
        System.out.println("Employee Name" +employeeName);

        System.out.println("--- inner class (acces outer class) ---");
        employee.getEmployeeInfo();
    }

}
