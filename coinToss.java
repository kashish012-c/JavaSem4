package RECURSION;
//in cointoss two things happen in result either we got combination with H or T
public class coinToss {
    static void cointoss(int n, String result){
        if(n==0){
            System.out.println(result);
            return;
        }
        cointoss(n-1,result+"H"); //for H prob
        cointoss(n-1,result+"T");//for T prob
    }
    public static void main(String[] args) {
        cointoss(2,"");
    }
}
