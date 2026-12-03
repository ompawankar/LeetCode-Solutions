import java.util.*;
class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int x=0;
        for(int i=0;i<=nums.length;i++){
            int count=0;
            for(int j=0;j<=nums.length-1;j++){
            if(i==nums[j]){
                count++;
            }
            }
            if(count==0){
                x=i;
            }

        }
        return x;
    }
}
