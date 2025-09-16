public class Sum2ndRow{

    public static int Sum2nd(int matrix[][]){
        if (matrix.length < 2) {
            return 0; // or throw an error
          }
        int sum = 0;
            for(int j= 0 ; j < matrix[0].length ; j++){
                sum += matrix[1][j];
            }
            return sum;
    }
    public static void main(String[] args){

    }
}