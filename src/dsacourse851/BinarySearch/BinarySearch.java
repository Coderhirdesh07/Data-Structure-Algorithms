package dsacourse851.BinarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        //A = [1,2,2,2,2,3,4,5,6,7] , X= 2
        int[] a = {1,2,2,2,2,3,4,5,6,7};
        int x =2;
        int res = question_14(a,x,a.length);
        System.out.println(res);

    }
    public static int question_14(int[] arr,int x,int n){

        int index1 = lowerbound(arr,x,n);
        int index2 = upperbound(arr,x,n);

        if(index1==n || index2==n){
            return -1;
        }
        int mid = (index1 + (index2-1))/2;
        return mid;
    }
    public static int lowerbound(int[] arr,int target,int n){
        int low = 0;
        int high = n-1;

        int ans = n;

        while(low<=high){
            int mid = (low + high)/2;

            if(arr[mid]>=target){
                ans = mid;
                high = mid-1;
            }
            else low = mid + 1;
        }
        return ans;
    }

    public static int upperbound(int[] arr,int target,int n){
        int low = 0;
        int high = n-1;

        int ans = n;

        while(low<=high){
            int mid = (low + high)/2;

            if(arr[mid]>target){
                ans = mid;
                high = mid-1;
            }
            else low = mid + 1;
        }
        return ans;
    }
}
