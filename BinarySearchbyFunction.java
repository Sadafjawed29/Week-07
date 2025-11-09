 
public class BinarySearchbyFunction {
    public  static int binarysearch(int a[],int n,int x){
        int lb=0,ub=n,mid;
        while(lb<=ub){
           mid =(lb+ub)/2;
            if(a[mid]==x)
                return mid;
            else if(a[mid]>x)
                 ub=mid-1;
            else
                 lb=mid+1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int a[]={10,20,30,40};
        int n=a.length-1;
        int x=40;
         int loc=binarysearch(a,n,x);
         if(loc== -1)
             System.out.println("Element is not found");
         else
             System.out.println("Element found at location "+loc);
    }
    
    
}
