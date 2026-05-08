package oop.classDetail;

// hashCode() => method bawaan dari object untuk mempresentasikan object sebagai integer

import java.util.Objects;


class HashCodeMethod {
    
}


// hasCode() override
// :: jika hasCode nya di override maka equals nya juga disarankan di override supaya konsisten

class HasCodeMethodOverride {

    String name;
    int age;

    HasCodeMethodOverride(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // === override hascode

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 79 * hash + Objects.hashCode(this.name);
        hash = 79 * hash + this.age;
        return hash;
    }


    // === override equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final HasCodeMethodOverride other = (HasCodeMethodOverride) obj;
        if (this.age != other.age) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }
    
}