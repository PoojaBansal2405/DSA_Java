public class shortestPath {
    public static void main(String args[]){
        String str = "WNEENESENNN";
        int x = 0 ;
        int y = 0;

        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);

            if(ch == 'N'){
                y +=1;
            }else if(ch == 'S'){
                y -= 1;
            }else if(ch == 'E'){
                x += 1;
            }else{
                x -= 1;
            }

        }
        int X = x*x;
        int Y = y*y;
        float solution = (float)Math.sqrt(X+Y);
        System.out.println(solution);
    }
}
