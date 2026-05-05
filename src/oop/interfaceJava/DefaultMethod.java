package oop.interfaceJava;

interface ProductTwo {
    // method ini wajib di override di class turunannya
    void getProductInfo();

    // method ini tidak wajib di override di class turunannya
    default void getExpiredInfo () {
        System.out.println("2027-06-23");
    }
}

// =============================================

class SnackTwo implements ProductTwo {

    @Override
    public void getProductInfo(){
        System.out.println("Product name is Chiki");
    }

    // method default akan otomatis ter copy ke class turunannya
}
