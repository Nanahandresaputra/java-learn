package oop.pengenalan;

public class PersonVariableShadowing {
    String name = "Mark";
    int age = 20;

     PersonVariableShadowing(String name, int paramAge) {
        name = name; // field name tidak berubah :: karena field name disini mengacu pada parameter bukan di field name atas nya
        age = paramAge;  // field age akan berubah :: sedangkan age akan mengacu pada field di atasnya
    }

}
