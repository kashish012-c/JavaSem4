package RECURSION;

public class fibbonacci {
    static int fibbo(int n){
        if(n==0 || n==1) return n;
        return fibbo(n-1)+fibbo(n-2);
    }

    public static void main(String[] args) {
        System.out.println(fibbo(6));
        //fibbonacci is the example of tree recursion
        //fibbonacci is exponential O(2^n)
    }
}
