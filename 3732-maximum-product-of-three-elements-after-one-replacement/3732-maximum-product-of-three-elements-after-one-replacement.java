class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0; i<nums.length; i++){
            if(nums[i]<0) nums[i] = -1*nums[i];
        }

        long a=0,b=0;
        for(int i: nums){
            if(i>a){
                b=a;
                a=i;
            }
            else if(i>b){
                b=i;
            }
        }

        return a*b*100000;
    }
}