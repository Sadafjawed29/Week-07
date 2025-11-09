import java.util.Scanner;
public class PalindromeofString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String s=sc.nextLine();
        boolean isPalin=true;
         int len=s.length();
        for(int i=0;i<len-1;i++){
            if(s.charAt(i)!=s.charAt(len-1-i)){
                isPalin=false;
            }
        }
        if(isPalin)
            System.out.println("It is a palindrome");
        else
            System.out.println("It is not a palindrome");
    }
    
}
