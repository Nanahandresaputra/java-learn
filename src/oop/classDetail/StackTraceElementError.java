package oop.classDetail;

public class StackTraceElementError {
    public static void checkError (){
        try {
            // buat error agar ditampung di catch
            String[] names = {"Joko", "Widodo", "Syahputro"}; 
            System.out.println(names[100]);
        } catch (Exception e) {
         StackTraceElement[] stackTraceElement =   e.getStackTrace();
         e.printStackTrace();
        }
    }
}
