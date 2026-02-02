package RECURSION;

public class boardPath {
    static void boardpath(int curr, int end, String result){
        if(curr==end){
            System.out.println(result);
            return;
        }
        if(curr>end){
            return;
        }
        for(int dice=1;dice<=6;dice++){
            boardpath(curr+dice,end,result+dice);
        }
    }
    public static void main(String[] args) {
        boardpath(0,2,"");
    }
}
