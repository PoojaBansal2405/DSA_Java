import java.util.*;
public class DecimalToBinary{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int sum = 0;
        int product = 1;
        while(n != 0){
            int rem = n % 2;
            sum+= rem * product;
            n = n/2;
            product = product * 10;
        }
        System.out.println(sum);
    }
}