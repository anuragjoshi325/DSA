class Solution {
    public int majorityElement(int[] nums) {
        //hashmap key -> num and cnt -> value
        //iterate hashmap n/2 > majority
        //3/2-> 1 -> 1.5 floor and ceil floor
        //[2,2,3,3,3] 
        //o(1) constant space hashmap x
        int cnt1 =0;
        int el1 = 0;
        for(int i=0;i<nums.length;i++){
            if(cnt1 == 0){
                el1 = nums[i];
            }if(el1==nums[i]){
                cnt1++;
            }else{
                cnt1--;
            }
        }
        return el1;
    }
}