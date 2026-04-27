package basic;

public class ForEachLoop {
    public static void main(String[] args) {
        // salah satu kegunaan foreach yaitu untuk mengambil seluruh data di array satu
        // persatu

        String[] names = {
                "Nana", "Handre", "Saputra"
        };

        for (String name : names) {
            System.out.println(name);
        }
    }
}
