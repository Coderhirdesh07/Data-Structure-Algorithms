package dsacourse851.Hashing;

import java.util.Arrays;
import java.util.HashMap;

public class Hashing {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int q = sc.nextInt();
//        int[] queries = new int[q];
//        int[] arr = new int[n];
        int[] input = {-5,10,-2};
        int[] a = {5,6,7,8,10,4,3,2,1};
        int[] b = {1,5,8,1,4,1,8};

//        for(int i=0;i<q;i++){
//            queries[i] = sc.nextInt();
//        }
//        for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }
        int ans =  question_51_brute(b,3,2);
        System.out.println(ans);
    }

    public static void question_1_brute(int[] arr,int[] queries,int n,int m){

        for(int i=0;i<m;i++){
            int count = 0;
            for(int j=0;j<n;j++){
                if(arr[j] == queries[i]){
                    count++;
                }
            }
            System.out.println(count);
        }
    }

    public static void question_1_optimise(int[] arr,int[] queries,int n,int m){
        int[] freq = new int[50];
        for(int i=0;i<n;i++){
            int val = arr[i];
            freq[val]++;
        }

        for(int i=0;i<m;i++){
            int find = queries[i];
            System.out.println(freq[find]);
        }
    }

    public static void question_1_optimised(int[] arr,int[] queries,int n,int m){
        HashMap<Integer,Integer> m1 = new HashMap<>();
        for(int i=0;i<n;i++){
            int val = arr[i];
            m1.put(val,m1.getOrDefault(val,0)+1);
        }

        for(int i=0;i<m;i++){
            int find = queries[i];
            if(m1.containsKey(find)){
                System.out.println(m1.get(find));
            }
            else System.out.println(-1);
        }
    }

    public static void question_2_brute(int[] arr,int n){
        int maxElement = -1;
        for(int x:arr){
            maxElement = Math.max(x,maxElement);
        }
        int[] freq = new int[maxElement+1];
        for(int i=0;i<n;i++){
            int val = arr[i];
            freq[val]++;
        }
        int maxIndex = 0;
        int maxFreq = Integer.MIN_VALUE;
        int minFreq = Integer.MAX_VALUE;
        int minIndex = 0;
        for(int i=0;i<=maxElement;i++){
            if(maxFreq<freq[i]){
                maxFreq = freq[i];
                maxIndex = i;
            }
            if(minFreq>freq[i]){
                minFreq = freq[i];
                minIndex = i;
            }
        }
        System.out.println(maxIndex + "" + minIndex);

    }
    public static void question_2_optimise(int[] arr,int n){

        HashMap<Integer,Integer> m1 = new HashMap<>();
        for(int i=0;i<n;i++){
            int val = arr[i];
            m1.put(val,m1.getOrDefault(val,0)+1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int minFreq = Integer.MAX_VALUE;
        int maxIndex = 0;
        int minIndex = 0;
        for(int it:m1.keySet()){
            if(m1.get(it) > maxFreq){
                maxFreq = m1.get(it);
                maxIndex = it;
            }
            if(m1.get(it)<minFreq){
                minFreq = m1.get(it);
                minIndex = it;
            }
        }
        System.out.println( maxIndex + "" + minIndex);

    }

    public static boolean question_3_optimise(int[] arr,int n,int k){
        HashMap<Integer,Integer> m1 = new HashMap<>();
        boolean flag = false;
        for(int i=0;i<n;i++){
            int val  = arr[i];
            if(m1.containsKey(val) == true && i - m1.get(val) <= k){
                    flag = true;
                    break;
            }
            m1.put(val,i);
        }
        return flag;
    }

    public static int question_4_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int sum = arr[i] + arr[j];
                if(sum == k){
                    count++;
                }
            }
        }
        return count;
    }
    public static int question_4_optimise(int[] arr,int n,int k){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        m1.put(0,0);
        for(int j=0;j<n;j++){
            int find = k - arr[j];
            if(m1.containsKey(find) && m1.get(find) != j){
                count++;
            }
            m1.put(arr[j],j);
        }
        return  count;
    }

    public static int question_5_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int diff = arr[i] - arr[j];
                if(diff == k){
                    count++;
                }
            }

        }
        return count;
    }
    public static int question_5_optimise(int[] arr,int n,int k){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        m1.put(0,0);
        for(int j=0;j<n;j++){
            int find = k + arr[j];
            if(m1.containsKey(find) && m1.get(find) != j){
                count++;
            }
            m1.put(arr[j],j);
        }
        return  count;
    }

    public static int question_6_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int diff = arr[i] - arr[j];
                if(diff == k || diff == -1*k){
                    count++;
                }
            }
        }
        return  count;
    }
    public static int question_6_optimise(int[] arr,int n,int k){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        m1.put(0,0);
        for(int j=0;j<n;j++){
            int find_1 = k - arr[j];
            int find_2 = k + arr[j];
            if(m1.containsKey(find_1) && m1.get(find_1) !=j || m1.containsKey(find_2) && m1.get(find_2)!=j ){
                count++;
            }
            m1.put(arr[j],j);
        }
        return  count;
    }


    // largest subarray sum with sum k
    public static int question_7_optimise_1(int[] arr,int n,int k){
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int sum = 0;
        int max = -1;
        m1.put(0,0);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(m1.containsKey(sum - k)){
                int ind = m1.get(sum -k);
                max = Math.max(max,Math.abs(ind-i+1));
            }
            m1.put(sum,i);
        }

        return max;
    }

    public static int question_7_optimise_2(int[] arr,int n,int k){
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int sum = 0;
        int min = Integer.MAX_VALUE;
        m1.put(0,1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(m1.containsKey(sum - k)){
                int ind = m1.get(sum -k);
                min = Math.max(min,Math.abs(ind-i+1));
            }
            m1.put(sum,i);
        }

        return min;
    }


    // here k=5
    public static int question_8_optimise(int[] arr,int val){
        int n = arr.length;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int count = 0;
        for(int i=0;i<n;i++){
            int value = arr[i]%val;
            int find = val - value;
            find = find%val;
            if(m1.containsKey(find)){
                count+=m1.get(find);
            }
            m1.put(value,m1.getOrDefault(value,0)+1);
        }
        return count;
    }


    public static int question_9_optimise(int[] arr,int k){
        int n = arr.length;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int count = 0;
        for(int i=0;i<n;i++){
            int value = arr[i]%k;
            int find = k - value;
            find = find%k;

            if(m1.containsKey(find)){
                count+=m1.get(find);
            }
            m1.put(value,m1.getOrDefault(value,0)+1);
        }
        return count;
    }

    public static int question_10_brute(int[] arr,int n,int d){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    int sum = arr[i] + arr[j] + arr[k];
                    if(sum%d == 0){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static int question_10_optimise(int[] arr,int n,int d){
        return 0;
    }


    public static int question_12_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum == k){
                    count++;
                }
            }
        }
        return count;
    }

    //  1 2 4 6  k=6


    // TODO :- DO it once again
    public static int question_12_optimise(int[] arr,int n,int k){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int sum = 0;
        m1.put(0,1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(m1.containsKey(sum - k)){
                count+=m1.get(sum-k);
            }
            m1.put(sum,m1.getOrDefault(sum,0)+1);
        }
        return count;
    }

    public static int question_14_brute(int[] arr,int n,int k){
        int count = 0;
        for(int i=0;i<n;i++){
            int val = arr[i];
            for(int j=i;j<n;j++){
                val^=arr[j];
                if(val == k){
                    count++;
                }
            }
        }
        return count;
    }

    public static int question_14_optimise(int[] arr,int n,int k){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int val = 0;
        for(int i=0;i<n;i++){
            val^=arr[i];
            if(m1.containsKey(val^k)){
                count+=m1.get(val);
            }
            m1.put(val,m1.getOrDefault(val,0)+1);
        }

        return count;
    }
    public static int question_18_brute(int[] arr,int n){
        int[] pmax = new int[n];
        pmax[0] = arr[0];
        for(int i=1;i<n;i++){
            pmax[i] = Math.max(pmax[i-1]+arr[i],arr[i]);
        }
        int[] smax = new int[n];
        smax[n-1] = arr[n-1];
        for(int i=n-2;i>=0;i--){
            smax[i] = Math.max(smax[i+1]+arr[i],arr[i]);
        }

        int answer = 0;
        for(int i=0;i<n;i++){
            int left = pmax[i];
            int right_max = Integer.MIN_VALUE;
            int right = i+1;
            while(right<n){
                right_max = Math.max(right_max,smax[right]);
                right++;
            }
            answer = Math.max(answer,left+right_max);
        }


        return answer;
    }

    public static int question_18_optimise(int[] arr,int n){
        int[] pmax = new int[n];
        pmax[0] = arr[0];
        for(int i=1;i<n;i++){
            pmax[i] = Math.max(pmax[i-1]+arr[i],arr[i]);
        }
        int[] smax = new int[n];
        smax[n-1] = arr[n-1];
        for(int i=n-2;i>=0;i--){
            smax[i] = Math.max(smax[i+1]+arr[i],arr[i]);
        }
        int[] Smax = new int[n];
        for(int i=n-1;i>=0;i--){
            Smax[i] = Math.max(Smax[i],smax[i]);
        }

        int answer = 0;
        for(int i=0;i<n;i++){
            int left = pmax[i];
            int right = i+1;
            int right_max = Smax[right];
            answer = Math.max(answer,left+right_max);
        }

        return answer;
    }

    public static int question_19(int[] arr,int n,int k){
        int[] pmax = new int[n];
        pmax[0] = arr[0];
        for(int i=1;i<n;i++){
            pmax[i] = Math.max(pmax[i-1]+arr[i],arr[i]);
        }

        int sum = 0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }

        int[] kmax = new int[n];
        for(int i=k;i<n;i++){
            sum+=arr[i];
            kmax[i] = Math.max(sum,pmax[i-k]+sum);
            sum-=arr[i-k+1];

        }
        int answer = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            kmax[i] = Math.max(kmax[i],answer);
        }
        return answer;
    }

    public static int question_19_optimise(int[] arr,int n,int k){
        int[] pmax = new int[n];
        pmax[0] = arr[0];
        for(int i=1;i<n;i++){
            pmax[i] = Math.max(pmax[i-1]+arr[i],arr[i]);
        }

        int sum = 0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }

        int[] kmax = new int[n];
        int answer = Integer.MIN_VALUE;
        for(int i=k;i<n;i++){
            sum+=arr[i];
            int kmaxi = Math.max(sum,pmax[i-k]+sum);
            answer = Math.max(kmaxi,answer);
            sum-=arr[i-k+1];
        }


        return answer;
    }

    public static int question_19_follow_up_brute(int[] arr,int n,int k){

        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                int length = j - i + 1;
                if(length%k == 0){
                    maxSum = Math.max(maxSum,sum);
                }
            }
        }
        return maxSum;
    }

     // TODO zscaler oa problem
//    public static int question_20_brute(int[] arr,int n){
//
//    }

    public static int question_24(int[] nums){
        int n = nums.length;
        HashMap<Integer,Boolean> m1 = new HashMap<>();
        for(int x:nums){
            m1.put(x,true);
        }

        int answer = Integer.MIN_VALUE;


        for(int i=0;i<n;i++){
            int length = 0;
            int ref = nums[i];
            while(m1.containsKey(ref)){
                length++;
                ref++;
            }
            answer = Math.max(answer,length);
        }
        return answer;
    }

    public static int question_25_brute(int[] nums,int n,int k){
        int answer = 0;
        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                int length = j - i +1;
                if(sum%k == length){
                    answer++;
                }
            }
        }
        return answer;
    }

    public static int question_25_optimise(int[] nums,int n,int k){
       HashMap<Integer,Integer> m1 = new HashMap<>();
       int answer = 0;
       int[] prefix = new int[n];

       prefix[0] = nums[0];

       for(int i=1;i<n;i++){
           prefix[i] = prefix[i-1] + nums[i];
       }
        m1.put(0,1);

       for(int j=0;j<n;j++){
           int ref = ((prefix[j]%k - j%k + k )%k);
           if(m1.containsKey(ref)){
               answer+=m1.get(ref);
           }
           m1.put(ref,m1.getOrDefault(ref,0)+1);
       }
        if(k==1) return 0;

       return answer;
    }

    // leetcode contest problem
    public static int question_27(String input){
        int n = input.length();
        int[] number_of_l = new int[n];

        Arrays.fill(number_of_l,0);

        if(input.charAt(0)=='L') number_of_l[0] = 1;

        int count = 0;
        for(int i=1;i<n;i++){
            if(input.charAt(i) == 'C'){
                count+=number_of_l[i-1];
            }
            else{
                number_of_l[i] = number_of_l[i-1]+1;
            }
        }
        return count;

    }


    public static int question_34_optimise(int[] arr){
        HashMap<Integer,Integer> m1 = new HashMap<>();

        int trips = 0;

        for(int x:arr){
            m1.put(x,m1.getOrDefault(x,0)+1);
        }

        for(int it:m1.keySet()){
           if(m1.get(it)%3 ==0){
               trips+=m1.get(it)/3;
           }
           else if(m1.get(it)%2 ==0){
               trips+=m1.get(it)/2;
           }
           else return -1;
        }

        return trips;
    }
    // 51 71 17 42
    public static int digitSum(int input){
        int sum = 0;
        while(input>0){
            sum+=input%10;
            input/=10;
        }
        return sum;
    }

    public static int question_22_optimise(int[] arr){
        int n = arr.length;
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int[] digi = new int[n];
        int ind = 0;
        for(int x:arr){
           digi[ind++] =  digitSum(x);

        }
        int maxSum = 0;

        for(int i=0;i<n;i++){
            int dif = digi[i];
            if(m1.containsKey(dif)){
               int  sum=m1.get(dif) + arr[i];
               maxSum=Math.max(sum,maxSum);

            }
             m1.put(dif,arr[i]);
        }

        return maxSum;
    }

    public static void question_28(int[][] queries,int n){
        int[] arr = new int[n];
        int m = queries.length;
        for(int i=0;i<m;i++){
            int start  = queries[i][0];
            int end = queries[i][1];
            arr[start]+=1;
            arr[end+1]-=1;
        }
    }

    // agoda oa problem
//    public static int question_29(int[] start,int[] end,int k){
//
//    }

    public static int[] question_30(int[][] lamps,int[] points,int max){
        int[] arr = new int[max+2];
        int n = lamps.length;
        for(int i=0;i<n;i++){
            int start = lamps[i][0];
            int end = lamps[i][1];

            arr[start]=arr[start]+1;
            arr[end+1] = arr[end+1]-1;
        }
        int[] prefix = new int[max+2];
        prefix[0] = arr[0];
        for(int i=0;i<=max+1;i++){
            prefix[i] += arr[i-1];
        }
        int m = points.length;
        int[] result = new int[m];
        for(int i=0;i<m;i++){
            result[i] = prefix[points[i]];
        }
        return  result;
    }


    public static int question_35_brute(int[] arr,int n,int x,int y){
        int count = 0;
        for(int i=0;i<n;i++){
            int count_x=0;
            int count_y=0;
            for(int j=i;j<n;j++){
                if(arr[i]==x) count_x++;
                if(arr[i]==y) count_y++;

                if(count_x == count_y){
                    count++;
                }
            }
        }
        return count;
    }

    public static int question_35_optimise(int[] arr,int n,int x,int y){
        for(int i=0;i<n;i++){
            if(arr[i] == x) arr[i] = -1;
            if(arr[i] == y) arr[i] = 1;
        }

        HashMap<Integer,Integer> m1 = new HashMap<>();
        int sum = 0;

        int count = 0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(m1.containsKey(sum-0)){
                count+=m1.get(sum);
            }
            m1.put(sum,m1.getOrDefault(sum,0)+1);

        }
        return count;
    }
    // hackerrank oa TODO please test it

    public static String  question_36(String[] arr,int n,int k){
        int m = 24*60;
        int[] minutes = new int[m+1];

        for(int i=0;i<n;i++){
            String[] ref = arr[i].split(" ");
            int left = convertToMinutes(ref[2]);
            int right = convertToMinutes(ref[3]);
            minutes[left]++;
            minutes[right+1]--;
        }
        for(int i=1;i<=m;i++){
            minutes[i]+=minutes[i-1];
        }

        int count = 0;
        int start_point = -1;
        for(int i=0;i<n;i++){
            if(minutes[i]!=0){
                if(count>0){
                    count=0;
                    start_point=-1;
                }
            }
            if(minutes[i]==0){
                count++;
                if(start_point==-1){
                    start_point = i;
                }
                if(count>=k){
                    break;
                }
            }
        }

        int hours = start_point/60;
        int min = start_point%60;

        return "" + hours + ":" + min;

    }

    public static int convertToMinutes(String time){
        String[] hour = time.split(":");
        int hr = Integer.parseInt(hour[0]);
        int min = Integer.parseInt(hour[1]);

        int total_time = hr*60+min;
        return total_time;
    }

    // grow oa problem
    public static int question_45_brute(int[] arr,int n,int k){
        int maxi = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                int diff = Math.abs(arr[i] - arr[j]);
                if(diff == k){
                    maxi = Math.max(maxi,sum);
                }
            }
        }
        return maxi;
    }

    public static int question_45_optimise(int[] arr,int n,int k){
        HashMap<Integer,Integer> m1 = new HashMap<>();
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i=1;i<n;i++){
            prefix[i] = arr[i] + prefix[i-1];
        }

        int maxi = Integer.MIN_VALUE;
        // 10 20 30 40
        int sum = 0;


        for(int i=0;i<n;i++){
            sum+=arr[i];
            int val1 = k+arr[i];
            int val2 = Math.abs(k-arr[i]);
            // arr[i] - arr[j] = k
            // arr[i] = k + arr[j]
            // arr[i] = k - arr[j]
            if(m1.containsKey(val1)){
                int ind = m1.get(val1);
                int sum_2 = sum;
                if(ind>0) sum_2 -= prefix[ind-1];
                maxi = Math.max(maxi,sum_2);
            }
           else if(m1.containsKey(val2)){
                int ind = m1.get(val2);
                int sum_2 = sum;
                if(ind>0) sum_2 -= prefix[ind-1];
                maxi = Math.max(maxi,sum_2);

            }
            m1.put(arr[i],i);
        }
        if(k==0){
            for(int x:arr){
                maxi = Math.max(maxi,Math.max(x,0));
            }
        }

        return maxi;
    }


    // nutanix oa
    public static int question_46_brute(int[] a,int[] b,int[] c,int[] d,int[] e,int n){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    for(int l=0;l<n;l++){
                        for(int m=0;m<n;m++){
                            int sum = a[i] + b[j] + c[k] + d[l] + e[m];
                            if(sum ==0){
                                count++;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    public static int question_46_optimise_1(int[] a,int[] b,int[] c,int[] d,int[] e,int n){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();

        for(int x:e){
            m1.put(x,m1.getOrDefault(x,0)+1);
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    for(int l=0;l<n;l++){
                        int sum = a[i] + b[j] + c[k] + d[l];
                        if(m1.containsKey(-1*sum)){
                            count+=m1.get(-1*sum);
                        }
                    }
                }
            }
        }
        return count;
    }

    public static int question_46_optimise_2(int[] a,int[] b,int[] c,int[] d,int[] e,int n){
        int count = 0;
        HashMap<Integer,Integer> m1 = new HashMap<>();

        for(int x:e){
            m1.put(x,m1.getOrDefault(x,0)+1);
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    for(int l=0;l<n;l++){
                        int sum = a[i] + b[j] + c[k] + d[l];
                        if(m1.containsKey(-1*sum)){
                            count+=m1.get(-1*sum);
                        }
                    }
                }
            }
        }
        return count;
    }


    public static int question_48_brute(int[] arr,int n){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]<arr[j] && arr[k]>arr[j]){
                        count++;
                    }
                }
            }
        }
        return count;
    }

//    public static int question_48_optimise(int[] arr,int n){
//        int count = 0;
//        for(int i=0;i<n;i++){
//            for(int j=i+1;j<n;j++){
//                for(int k=j+1;k<n;k++){
//                    if(arr[i]<arr[j] && arr[k]>arr[j]){
//                        count++;
//                    }
//                }
//            }
//        }
//        return count;
//    }


    // [5 6 7 8 10 4 3 2 1] K = 8
    public static int question_50_brute(int[] arr,int n,int k){
        int minLength = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum = arr[i] + arr[j];
                if(sum==k){
                    int len = j-i+1;
                    if(len>=2) minLength = Math.min(minLength,len);
                }
            }
        }
        return minLength;
    }

    public static int question_50_optimise(int[] arr,int n,int k){
        HashMap<Integer,Integer> m1 = new HashMap<>();

        int minLength = Integer.MAX_VALUE;

        for(int j=0;j<n;j++){
            int diff = k - arr[j];
            if(m1.containsKey(diff)){
                int ind = m1.get(diff);
                if(j-ind+1>=2) minLength = Math.min(minLength,j-ind+1);
            }
            m1.put(arr[j],j);
        }

        return minLength;
    }

    public static int question_51_brute(int[] arr,int x,int y){
       int n = arr.length;
       // 0  1 2 3 4 5 6
      //  1  5 8 1 4 5 8
       int min = Integer.MAX_VALUE;
       for(int i=0;i<n;i++){
           int j = i;
           int element = 0;
           int sum = 0;
           while(j<n-y){
               sum+=arr[j];
               j=j+y;
               element++;
               if(element == x){
                   min = Math.min(sum,min);
               }
           }
       }
       return min;
    }

}
