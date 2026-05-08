package oop.classDetail;

// toString() => method bawaan dari object untuk mempresentasikan object sebagai string

class ToStringMethod {
    
}

class ToStringMethodOverride {

    String objName;

    public ToStringMethodOverride(String objName) {
        this.objName = objName;
    }
    

    public ToStringMethodOverride() {
    }
    // toString juga bisa di override

    @Override
    public String toString(){
        return "Object name is " + this.objName;
    }
}   