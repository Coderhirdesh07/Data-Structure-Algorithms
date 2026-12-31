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

    public static boolean question_2(int[] nums) {
        int count = 0;

        for(int x:nums){
            if((x&1)==0){
                count++;
            }
        }
        if(count>=2) return true;
        return false;
    }
}
