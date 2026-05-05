package oop.interfaceJava;

// penjelasan lengkap di ppt
// intinya interface yang mewarisi interface lainnya

interface Product {             // parent interfacenya
    void getProductInfo();
}

interface Category extends Product {    // interface ini mewarisi dari interface parent nya
    void getCategoryName();
}

// multiple interface inheritance

interface Brand {
    void getBrandInfo();
} 

interface Box extends Brand, Product{
    void getBoxNumber();
}

// implementasi
class Snack implements  Category {
    
    @Override
    public void getCategoryName(){
        System.out.println("Food");
    }

    @Override
    public void getProductInfo(){       // wajib diimplementasikan
        System.out.println("Snack Chiki");
    }
}

class Packing implements Box {
    @Override
    public  void getProductInfo(){
        System.out.println("Jamu Herbal");
    }

    @Override
    public void getBrandInfo(){
        System.out.println("Sidomuncul");
    }

    @Override
    public void getBoxNumber(){
        System.out.println("0099887666");
    }
}


// multiple implement
class Fruit implements Brand, Product {

    @Override
    public  void getProductInfo(){
        System.out.println("Product Banana");
    }

    @Override
    public void getBrandInfo(){
        System.out.println("Brand Sunpride");
    }
}