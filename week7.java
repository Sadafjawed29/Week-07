 import java.util.Scanner;
public class week7 {
    public static void main(String[] args) {
        int a[]=new int[5];
        int len=a.length;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array elements:");
        for(int i=0;i<len;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<len-1;i++){
            for(int j=0;j<len-1;j++){
             if(a[j]>a[j+1]){
                 int t=a[j];
                 a[j]=a[j+1];
                 a[j+1]=t;
             }
            }
        }
        for(int e:a){
            System.out.print(e+",");
        }
            
    }
}

  
