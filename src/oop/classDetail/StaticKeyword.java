package oop.classDetail;

class Constant {
    // === static pada field
    public static final String VERSION = "v0.1.2";
    public static final String APPLICATION = "NndevApp";

    // ==== static method
    public static void getAppInfo () {
        System.out.println("Application name is " + APPLICATION + " version " + VERSION);
    }
}

// ====== static inner class
class Country {
   private String name;

   public String getName() {
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   static class City{
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

   }
}

// ========= static block
class Application {

    public static String NAME;
    public static int PROCESSOR;

    static {
        NAME = "Java Learn";
        PROCESSOR = Runtime.getRuntime().availableProcessors();
    }
}


// class for static import
public class StaticKeyword {
    static String EMPLOYEE_NAME = "Joshua";
}


