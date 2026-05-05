package oop.interfaceJava;

interface Brand {

    // field di interface sudah otomatis public dan constant (tidak bisa diubah)
    void getProductInfo();

    void getBrandName();
}

// ================================================================================
// ========== ANGGAP CLASS TURUNAN NYA BERBEDA FILE DARI CLASS PARENT NYA =========

class Toyota implements Brand {

    @Override
    public void getProductInfo() {
        System.out.println("Product Inova Avanza");
    }

    @Override
    public void getBrandName() {
        System.out.println("Brand name is Toyota");
    }
}

class Lenovo implements Brand {
    String brandName;
    String productInfo;

    Lenovo(String brandName, String productInfo){
        this.brandName = brandName;
        this.productInfo = productInfo;
    }

    @Override
    public void getProductInfo(){
        String info = "Product is " + this.productInfo;
        System.out.println(info);
    }

    @Override
    public void getBrandName(){
        String info = "Brand name is " + this.brandName;
        System.out.println(info);
    }
}