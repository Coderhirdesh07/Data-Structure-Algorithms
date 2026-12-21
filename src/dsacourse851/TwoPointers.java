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
//        int[] input = {3,2,4,5,2,6,7,8,9,10};
        int[] input = {2,1,4,3,2,1,1,4};
//        boolean res = question_14("gg","ik");
//        if(res) System.out.println("Yes");
//        else System.out.println("No");
        int res = question_16(input,2,4);
        System.out.println(res);
//        System.out.println(res);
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

//    public static int question_8(int[] arr,int n){
//        int i = 0;
//        int j = n-1; // 4
//        boolean rev = false;
//        int first_score = 0; // 0 2 4
//        int second_score = 0; // 1 3
//
//        for(int l=0;l<n;l++){
//            while(i<=j){
//                if(rev==false){
//
//
//                }
//                else{
//
//                }
//            }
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


    public static boolean question_14(String a,String b){
        int n = a.length();
        int m = b.length();

        int i = 0 ;
        int j = 0;

        int count = 0;

        while(i<n && j<m){
            char f = a.charAt(i);
            char s = b.charAt(j);
            if(f==s){
                count++;
                i++;
                j++;
            }
            else{
                i++;
            }
        }
        if(count>=m-1) return true;
        return false;

    }


    // TODO once again wrong answer
    public static int question_16(int[] arr,int L,int R){
        // 2 5
        // 2 3 4 5
        int n = arr.length;
        int i = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int min = Integer.MAX_VALUE;
        int length = R-L+1;
        for(int j=0;j<n;j++){
            while(arr[i]<L || arr[i]>R){
                if(m1.containsKey(arr[i])){
                    int ans = m1.get(arr[i])-1;
                    if(ans!=0) m1.put(arr[i],ans);
                    else m1.remove(arr[i]);
                }
                i++;
            }
            if(arr[j]>=L && arr[j]<=R){
                m1.put(arr[j],m1.getOrDefault(arr[j],0)+1);
                if(m1.size() == length ){
                    min = Math.min(min,j-i+1);
                }
            }
            else continue;

        }
        return min;
    }

}
