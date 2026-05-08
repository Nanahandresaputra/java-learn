package oop.classDetail;

import java.util.Objects;

class EqualsMethod {

    EqualsMethod(String email) {
        this.email = email;
    }

    String personName1 = "Jaya";
    String personName2 = "Ucup";

    String email;
    String exitingEmail = "email@mail.com";

    boolean isSameName = personName1.equals(personName2);

    void emailChecker() {
        if (this.exitingEmail.equals(this.email)) {
            System.out.println("email duplicate!");
        } else {
            System.out.println("email success");
        }
    }

}

// equals override
//::  disarankan jika membandingak object dari dua class 


class EqualsMethodOverride {

    String name;
    int age;

    EqualsMethodOverride(String name, int age){
        this.name = name;
        this.age = age;
    }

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
        final EqualsMethodOverride other = (EqualsMethodOverride) obj;
        if (this.age != other.age) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }

}
