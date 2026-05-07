package classDetail;

public record RecordClass(String name, int age) {
// tambahan logic jika memang ada jadi dibawah ini sifatnya opsional
   public RecordClass{
        if(name == null){
            throw new IllegalArgumentException("Name is required!");
        } else if(age < 0){
             throw new IllegalArgumentException("Invalid age!");
        }
    }
}
