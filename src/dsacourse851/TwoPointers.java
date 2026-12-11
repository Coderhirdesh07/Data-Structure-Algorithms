package dsacourse851;

import java.util.HashMap;
import java.util.Scanner;

public class TwoPointers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }
        int[] input = {3,2,4,5,2,6,7,8,9,10};
        int res = question_11_optimise(input,input.length);
        System.out.println(res);
    }
    // count no of subarray whose sum is <=k
    public static int question_5_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j= i;j<n;j++){
                sum+=arr[j];
                if(sum<=k){
                    count++;
                }
            }
        }
        return count;
    }
    // count no of subarray whose sum is <=k  template
    public static int question_5_template(int[] arr,int n,int k){
        int count = 0;
        int i = 0;
        int sum = 0;
        for(int j=0;j<n;j++){
            sum+=arr[j];
            while(sum>k){
                sum-=arr[i];
                i++;
            }
            count+=j-i+1;
        }
        return count;
    }


    // merge two sorted arrays
    public static int[] question_6(int[] a,int[] b,int n,int m){
        int[] result = new int[n+m];
        int i = 0;
        int j = 0;
        int left = 0;
        while(i<n && j<m){
            if(a[i]>b[j]){
                result[left++] = b[j];
                j++;
            }
            else if(a[i]<b[j]){
                result[left++] = a[i];
                i++;
            }
            else{
                result[left++] = a[i];
                result[left++] = b[j];
                i++;
                j++;
            }
        }
        return result;
    }

    // find Largest subarray with sum <=k
    public static int question_7_brute(int[] arr,int n,int k){
        int maxi = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum<=k){
                    int length = j - i + 1;
                    maxi = Math.max(maxi,length);
                }
            }
        }

        return maxi;
    }

    public static int question_7_optimise(int[] arr,int n,int k){

        int maxi = Integer.MIN_VALUE;

        int sum = 0;

        int i = 0;

        for(int j=0;j<n;j++){
            sum+=arr[j];
            while(sum>k){
                sum-=arr[i];
                i++;
            }
            int length = j - i + 1;
            maxi = Math.max(maxi,length);
        }
        return maxi;
    }

    // actual google question
//    public static int question_7_actual(String input,int n){
//        int maxi = Integer.MIN_VALUE;
//        int i = 0;
//        for(int j=0;j<n;j++){
//
//        }
//    }
    public static int question_11_brute(int[] arr,int n){
        int maxi = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            //    0 1 2 3 4 5
            //  [ 3 2 4 5 2 6 7 8 9 10]
            HashMap<Integer,Integer> m1 = new HashMap<>();
            for(int j=i;j<n;j++){
                if(m1.containsKey(arr[j])){
                    break;
                }
                else{
                    m1.put(arr[j],1);
                    int length = j - i + 1;
                    maxi = Math.max(maxi,length);
                }
            }
        }
        return maxi;
    }
    public static int question_11_optimise(int[] arr,int n){
        int maxi = Integer.MIN_VALUE;
        int i = 0;
        int j = 0; // moves
        HashMap<Integer,Integer> m1 = new HashMap<>();
        while(j<n && i<n){
            if(m1.containsKey(arr[j])){
                int idx = m1.get(arr[j]);
                while(i<=idx){
                    m1.remove(arr[i]);
                    i++;
                }
                i=idx+1;
                m1.put(arr[j],j);
                maxi = Math.max(maxi,j-i+1);
                j++;
            }
            else{
                m1.put(arr[j],j);
                int length = j - i + 1;
                maxi = Math.max(length,maxi);
                j++;
            }
        }
        return maxi;
    }

}
