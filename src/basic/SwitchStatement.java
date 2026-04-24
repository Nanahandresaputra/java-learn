package basic;

public class SwitchStatement {
    public static void main(String[] args) {
        char nilai = 'C';
        
        // switch lambda
        System.out.println("--- Switch Lambda ---");
        switch (nilai) {
            case 'A' -> System.out.println("Baik Sekali");
            case 'B'-> System.out.println("Baik");
            case 'C'-> System.out.println("Cukup");
            case 'D' -> System.out.println("Kurang");
            default -> System.out.println("Nilai Anda Salah");
        }

        // switch dengan yield
        String info;
        info =  switch (nilai) {
            case  'A':
                yield  "Baik Sekali";
            case 'B':
                yield  "Baik";
            case 'C':
                yield "Cukup";
            case 'D':
                yield "Kurang";
            default:
                yield "Nilai Anda Salah";
        };

        System.out.println("--- Switch Dengan yield ---");
        System.out.println(info);

    }
}
