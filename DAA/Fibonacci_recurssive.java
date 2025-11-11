import java.util.*;

class Fibonaccie{

    static int a = 0 ;
    static int b = 1;
    static int c = 0;
    static void fib(int i,int n){
        if(i==n-2){
            return;
        }
        c = a + b;
        a = b;
        b = c;
        System.out.print(c + " ");
        fib(i+1,n);
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter num of terms");
        int n = sc.nextInt();

        System.out.print(a+" "+b+" ");

        fib(0,n);
    }
}//n//n
