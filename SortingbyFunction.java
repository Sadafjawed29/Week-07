import java.util.Scanner;
public class SortingbyFunction {
    public static void sortArray(int a[]){
        int len=a.length;
        for(int i=0;i<len-1;i++){
            for(int j=0;j<len-1;j++){
            if(a[j]>a[j+1]){
                int t=a[j];
                a[j]=a[j+1];
                a[j+1]=t;
            }
            } 
        } 
        System.out.println("Sorted array is ");
        for(int j:a){
            System.out.print(j +" ");
        }            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int [5];
        System.out.println("Enter array elemets: ");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
           //sortArray(a);
        }
       sortArray(a);   
    }
    
}
