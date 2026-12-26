import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int priceShirt = sc.nextInt();
        int pricePin = sc.nextInt();
        int noShirts = sc.nextInt();
        int noPins = sc.nextInt();
        int sum = 0;
        sum += (priceShirt * noShirts);
        sum += (pricePin * noPins);
        System.out.println(sum);
    }
}