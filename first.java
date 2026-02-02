package RECURSION;

public class first {
    public static void print(int n){
        if(n==0) return;
        System.out.println(n); //if want to print rev
        print(n-1);
        //System.out.println(n); //if want to print correct order
    }
//for a rec u sholud have a base case and then recursive
    public static void main(String[] args) {
        print(5);
    }
    //what is stack overflow when does it happen
    //what is internal stack
    //what error occur when heap memory overflow -> out of memory
    //heap memory kb empty hoti h
    //what is call stack
    //what is garbage collector
    //what is recursive thinking and recurrence relation
}
