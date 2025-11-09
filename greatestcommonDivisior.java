import java.util.Scanner;
public class greatestcommonDivisior {
    public static int gcd(int x,int y){
        int r=x%y;
        while(r>0){
            x=y;
            y=r;
            r=x%y;
        }
        return y;
    }
    public static int rgcd(int x,int y){
        if(x%y==0)
            return y;
        return rgcd(y,x%y);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two number: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println("Enter the choice");
        System.out.println("1.GCD without Recursion ");
        System.out.println("2.GCD with Recursion");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                int res=gcd(x,y);
                System.out.println("The GCD is "+res);
                break;
            case 2:
                int res2=rgcd(x,y);
                System.out.println("The GCD is "+res2);
                 break;  
        }
        
    }
    
}
