package oop.classDetail;

public record RecordClass(String name, int age) {
// RecordClass contstructor :: tambahan logic jika memang ada jadi dibawah ini sifatnya opsional
   public RecordClass(String name){
       this(name, 0);
     
    }

   public RecordClass(int age){
       this(null, age);

    }
}
