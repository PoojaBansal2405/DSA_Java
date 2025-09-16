public class SortedSearch{
    public static Boolean sortedSearch(int matrix[][] , int key){
        int col= matrix[0].length - 1;
        int row = 0;

        while(col >= 0 && row <matrix.length){
            if(matrix[row][col] == key){
                return true;
            }
            else if(matrix[row][col] > key){
               col--;
            }else if(matrix[row][col] < key){
                row++;
            }
        }
        return false;
    }


    //using binary search

        public static Boolean sortedSearch(int matrix[][] , int key){
       for(int i = 0 ; i < matrix.length ; i++){
        int left = 0 ;
        int right = matrix[0].length - 1;

        while(left <= right){
            int mid = (left + right) /2;
            if(matrix[i][mid] == key){
                return true;
            }else if(matrix[i][mid] > key){
                right = mid - 1;
            }else if(matrix[i][mid] < key){
                left = mid + 1;
            }
            
        }
       }
       return false;
    }
    public static void main(String args[]){
        
    }
}