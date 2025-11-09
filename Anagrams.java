
import java.util.Arrays;
public class Anagrams {
    public static void main(String[] args) {
        String s1="silent";
        String s2="listen";
        s1=s1.toLowerCase().trim();
        s2=s2.toLowerCase().trim();
        if(s1.length()!=s2.length()){
            System.out.println("String is not anagrams:");
        }
        char a1[]=s1.toCharArray(); //convert to char array
        char a2[]=s2.toCharArray();    // vcfvc.';.l;b.;b'
        Arrays.sort(a1); //sort the arrays
        Arrays.sort(a2);
        //String sortedS1=new String(a1);
        //String sortedS2=new String(a2);
        if(Arrays.equals(a1,a2)){
            System.out.println(s1+" and "+s2+" are anagrams!");
        }
        else{
            System.out.println(s1+" and "+s2 +" are not anagrams");}
        
    }
    
}
