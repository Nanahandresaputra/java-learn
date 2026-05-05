package oop.encapsulation;

public class SetterAndGetter {

    private String name;
    private boolean active;

    public String getName() {            // getter => untuk mengakses field name
        return this.name;
    }

    // setter => untuk mengubah data di field
    // :: selain itu fungsi setter juga untuk memvalidasi data jadi sebelum mengubah data fieldnya
    public void setName(String name) {  
        if (name != null) {
            this.name = name;
        } else {
            throw new Error("name cannot be null!");
        }

    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
