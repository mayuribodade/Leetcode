class Solution {
    public void sortColors(int[] nums) {
        int zeroes = 0;
        int ones = 0;
        int twos = 0;

        for(int n : nums){
            if(n==0)zeroes++;

            else if(n==1)ones++;

            else twos++;
        }
        int idx = 0;
        while(zeroes>0){
            nums[idx++]=0;
            zeroes--;
        }
        while(ones>0){
            nums[idx++]=1;
            ones--;
        }
        while(twos>0){
            nums[idx++]=2;
            twos--;
        }
    }
}