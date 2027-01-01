package dsacourse851;

public class BitManipulation {
    public static void main(String[] args) {
        int ans = question_1(10,15);
        System.out.println(ans);

    }
    // return z where y|z =k
    public static int question_1(int y,int k){
        int result = 0;
        boolean flag = false;

        for(int i=0;i<=30;i++){
            int bit_1 = ((y>>i)&1);
            int bit_2 = ((k>>i)&1);
            if(bit_1==0 && bit_2==1){
                result = result | 1<<i;
            }
            else if(bit_1==1 && bit_2==0){
                flag = true;
                break;
            }
            else result+=0;
        }
        if(flag==true) return -1;
        return result;
    }

    public static boolean question_2(int[] arr) {
        int count = 0;

        for(int x:arr){
            if((x&1)==0){
                count++;
            }
        }
        if(count>=2) return true;
        return false;
    }

    public static int question_3(int num1, int num2) {
        int count = 0;

        for(int i=0;i<30;i++){
            int res = ((num2>>i) & 1);
            if(res==1) count++;
        }

        int x = 0;
        for(int i=30;i>=0;i--){
            int val = ((num1>>i) & 1);
            if(val==1){
                x = x | 1<<i;
                count--;
                if(count==0) break;
            }
        }
        if(count == 0){
            return x;
        }
        for(int i=0;i<30;i++){
            int r = ((num1>>i)&1);
            if(r==0 && count>0){
                x = x | 1<<i;
                count--;
            }
        }
        return x;
    }

    //
    public static int question_4_part_1_brute(int[] arr,int x){
        int count = 0;
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int val = arr[i] ^ arr[j];
                if(val == x) count++;
            }
        }
        return count;
    }

    public static int question_4_part_2_brute(int[] arr,int x){
        int count = 0;
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int val = arr[i] | arr[j];
                if(val == x) count++;
            }
        }
        return count;
    }



    public static long question_5(int[] arr) {
        // code here
        long answer = 0;
        int n = arr.length;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                answer += arr[i]&arr[j];
            }
        }
        return answer;

    }

    public static int question_9(int[] arr){
        int n = arr.length;
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int res = arr[i]^arr[j];
                int val = arr[i]&arr[j];
                if(res>val){
                    count++;
                }
            }
        }
        return count;
    }

}
