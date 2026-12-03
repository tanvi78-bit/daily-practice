
public class countoccurence {
    static int firstocc(int arr[],int n,int x){
        int low=0; int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>x){
                high=mid-1;
            }else if(arr[mid]<x){
                low=mid+1;
            }else if(mid==0||arr[mid-1]!=arr[mid]){
                return mid;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }
    static int lastocc(int arr[],int n,int x){
        int low=0; int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>x){
                high=mid-1;
            }else if(arr[mid]<x){
                low=mid+1;
            }else if(mid!=n-1||arr[mid]!=arr[mid+1]){
                return mid;
            }else{
                low=mid+1;
            }
        }
        return -1;
    }


 static int countocc(int arr[],int n,int x){
    int first=firstocc(arr,n,x);
    if(first==-1){
        return 0;
    }else{
        return (lastocc(arr,n,x)-first+1);
    }
}
    public static void main(String[] args) {
        int arr[]={10,20,20,20,30,40};int n = 6;

		int x = 20;

		System.out.println(countocc(arr, n, x));

    }
}
