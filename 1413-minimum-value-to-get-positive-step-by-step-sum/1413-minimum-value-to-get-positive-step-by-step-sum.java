class Solution {
    public int minStartValue(int[] nums) {
        int t=1;
        int i;
        while(true){
            int s=t;
            for(i=0;i<nums.length;i++){
                s=s+nums[i];
                if(s<1)
                    break;
            }
            if(i!=nums.length)
                t++;
            else
                break;
        }
        return t;

        
    }
}