package oop.encapsulation;

public class EncapsulationApp {

    public static void main(String[] args) {
        // penjelasan lengkap di ppt

        SetterAndGetter setterAndGetter = new SetterAndGetter();

        // mengubah data setter
        setterAndGetter.setName("Mulyono");
        setterAndGetter.setActive(true);

        // mengankses getter
        String personName = setterAndGetter.getName();
        boolean personActivation = setterAndGetter.isActive();

        System.out.println("--- setter and getter ---");
        System.out.println(personName);
        System.out.println(personActivation);


    }
}
