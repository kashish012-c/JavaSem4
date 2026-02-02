package RECURSION;
//to make a subsequence we either include a string in result or we either exclude it
public class subsequence {
    static void subSequence(String s, String result){
        if(s.length()==0){
            System.out.println(result);
            return ;
        }
        subSequence(s.substring(1),result+s.charAt(0)); //include
        subSequence(s.substring(1),result); //exclude
    }
    public static void main(String[] args) {
        subSequence("abc","");
    }
}
