
public class Quicksort {
    public static int partition (int a[],int low,int high){

        int pivot=a[high];
        int i=low-1; 
        for(int j=low;j<high;j++){
            if(a[j]<pivot){
                i++;
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
            i++;
            int temp=a[i];
            a[i]=pivot;
            a[high]=temp;
            return i;
        
    }
    public static void quickSort(int a[],int low,int high){
     if(low<high){
        int pivdx=partition(a,low,high);
        quickSort(a, low, pivdx-1);
        quickSort(a, pivdx+1, high);


     }
    }
    public static void main(String[] args) {
        int a[]={6,3,4,5,2,8};
        int n=a.length-1;
        quickSort(a,0,n);
        for(int i=0;i<=n;i++){
            System.out.print(a[i]+" ");
        }
       // System.out.println("");
    }
}
