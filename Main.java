import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inp1 = sc.nextLine();
        String inp2 = sc.nextLine();
        String pl1 = inp1.split(" ")[0];
        int sc1 = Integer.parseInt(inp1.split(" ")[1]);
        String pl2 = inp2.split(" ")[0];
        int sc2 = Integer.parseInt(inp2.split(" ")[1]);
        // System.out.println(pl1+" "+pl2);
        // System.out.println(sc1+" "+sc2);

        if(sc1 == sc2){
            System.out.println("DRAW");
        }else if(sc1 > sc2){
            System.out.println(pl1);
        }else{
            System.out.println(pl2);
        }
    }
}