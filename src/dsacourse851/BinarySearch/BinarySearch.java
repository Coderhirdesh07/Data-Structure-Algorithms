package dsacourse851.BinarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        //A = [1,2,2,2,2,3,4,5,6,7] , X= 2
//        int[] a = {1,2,2,2,2,3,4,5,6,7};
        int[] a = {2,3,4,5};
        int x =5;
        int res = question_12(a,x,a.length);
        System.out.println(res);

    }
    public static int question_2(int[] arr,int target,int n){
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
//    public static int question_3(int[] arr,int target,int n){
//            int low = 0;
//            int high = n-1;
//
//            while(low<=high){
//                int mid = (low + high)/2;
//                if(arr[mid] == target){
//                    return mid;
//                }
//                else if(())
//            }
//            return -1;
//    }
    public int search(int[] nums, int target) {
        int n = nums.length;

        int low = 0;
        int high = n-1;



        while(low<=high){
            int mid = (low + high)/2;
            if(nums[mid] == target){
                return mid;
            }
            // left sorted
            else if(nums[low]<=nums[mid]){
                if(nums[mid]>target && nums[low]<=target){
                    high=mid-1;
                }
                else low=mid+1;
            }
            // right sorted
            else{
                if(nums[high]>=target && nums[mid]<target){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }

        }

        return -1;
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
    // amazon oa problem
    public static int question_12(int[] pages,int days,int n){
        int low = 0;
        int high = -1;
        for(int x:pages){
            high = Math.max(high,x);
        }

        int ans = n;

        while(low <= high){
          int mid = (low  + high)/2;

          if(isPossible_12(pages,mid,days)){
              ans = mid;
              high = mid-1;
          }
          else low = mid+1;
        }
        return ans;
    }
    public static boolean isPossible_12(int[] pages,int speed,int days){
        int count = 0;
        for(int x:pages){
            count+=Math.ceil((int) x/days);
        }
        return count<=days;
    }
}
