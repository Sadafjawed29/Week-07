import java.util.Scanner;
public class FibonacciSeries {
    public static int fibo(int n){
        int a=0,b=1,next=a+b;
         System.out.println("Fibonacci series without Recursion are: ");
        for(int i=0;i<=n;i++){
            System.out.println(a);
            a=b;
            b=next;
            next=a+b;
        }
        return next;
    }
    public static int rfibo(int n){
        if(n<=1)
            return n;
        else
            return rfibo(n-1)+rfibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  number: ");
        int n=sc.nextInt();
        System.out.println("Enter the choice");
        System.out.println("1.Fibonacci series without Recursion ");
        System.out.println("2.Fibonacci series with Recursion");
        int choice=sc.nextInt();
        switch(choice){
            case 1: fibo(n);
            break;
            case 2:System.out.println("Fibonacci series upto "+n+" terms ");
            for(int i=0;i<n;i++){
                System.out.println(rfibo(i)+" ");
            }
        }
    }
}
