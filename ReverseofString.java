import java.util.Scanner;
public class ReverseofString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
       String s1= sc.nextLine();
       String s="";
       for(int i=0;i<s1.length();i++){
           s=s1.charAt(i)+s;
       }
        System.out.println("Reverse string is :-"+s);
    }
    
}
