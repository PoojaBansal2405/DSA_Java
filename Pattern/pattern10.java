//         1
//       2 1 2 
//     3 2 1 2 3
//   4 3 2 1 2 3 4
// 5 4 3 2 1 2 3 4 5



import java.util.*;
public class pattern10{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        for(int i = 1 ; i <= n ; i++){
            for(int j = 0; j < n-i ; j++){
                System.out.print("   ");
            }
            for(int j = i ; j > 0 ; j--){
                 System.out.print(" "+ j + " ");
              }
              for(int j = 2 ; j <= i ; j++){
                 System.out.print(" " + j + " ");
              }
          System.out.println();
    }
}
}