import java.util.*;
public class BinaryToDecimal{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int sum = 0;
        int product = 1;
        while(n != 0){
            int rem = n % 10;
            sum+= rem * product;
            n = n/10;
            product = product * 2;
        }
        System.out.println(sum);
    }
}