public class stringCompression {
    public static void main(String args[]){
       String str = "aaabbccd";

       StringBuilder sb = new StringBuilder("");
       
       for(int i = 0 ; i < str.length() ; i++){
        Integer count = 1;
        while(i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)){
            count++;
            i++;
        }
        sb.append(str.charAt(i));
        if(count > 1){
        sb.append(count.toString());
        }
       }
       //for loop increments i at end of its loop again
       System.out.println(sb.toString());
    }
}
