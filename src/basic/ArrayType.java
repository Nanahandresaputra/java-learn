package basic;

import java.util.Arrays;

public class ArrayType {
    public static void main(String[] args) {
        // Array
        String[] users;
        users = new String[3];
        users[0] = "Nana";
        users[1] = "Handre";
        users[2] = "Saputra";

        System.out.println("--- Array ---");
        System.out.println(users[1]);

        // Array Initializer => memasukan data dari Array secara langsung
        String[] usersList = {"Nana", "Handre", "Saputra"};
        int[] denoms = {2000, 5000, 75000, 100000};

        System.out.println("--- Array Initializer ---");
        System.out.println(Arrays.toString(usersList));
        System.out.println(Arrays.toString(denoms));

        // Array Operation
        users[2] = "Blake"; // untuk ubah data dari Array
        int denomsLength =  denoms.length; // untuk ambil jumlah data dari Array

        // Menghapus data di Array => sebenarnya penghapusan data Array di java tidak ada jadi alternatifnya ubah datanya menjadi data kosong (untuk nantinya mungkin bisa difilter)
        usersList[1] = null;
        denoms[3] = 0;

        System.out.println("--- Array Operation ---");
        System.out.println(users[2]);
        System.out.println(denomsLength);
        System.out.println("--- Alternatif hapus data Array ---");
        System.out.println(Arrays.toString(usersList));
        System.out.println(Arrays.toString(denoms));

        // Array dalam Array
        String[][] memberGroup = {
            {"Nana", "Handre", "Saputra"},
            {"Joko", "Widodo"},
            {"Robin", "Van", "Persie"}
        };

        // cara ambil data Array dalam Array
        String[] allMemberGroupOne = memberGroup[0];
        String memberGroupOne = memberGroup[0][2];

        System.err.println("--- Array dalam Array ---");
        System.err.println(Arrays.toString(allMemberGroupOne));
        System.err.println(memberGroupOne);
    }
}
