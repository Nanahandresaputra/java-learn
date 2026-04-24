package basic;

public class IfElseStatement {
    public static void main(String[] args) {

        int teamA = 2;
        int teamB = 6;

        if(teamA > teamB){
            System.out.println("Team A Menang");
        } else if (teamA < teamB) {
                System.out.println("Team B Menang");
        } else {
            System.out.println("Seri");
        }
    }
}
