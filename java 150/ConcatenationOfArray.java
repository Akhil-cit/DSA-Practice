class Solution {
    public int[] getConcatenation(int[] nums) {
        int x=nums.length;
        int y=x;
        x=2*x;
        int []ans= new int[x];
        for(int i=0;i<nums.length;i++){
           
          
                ans[i]=nums[i];
                ans[i+y]=nums[i];
            
        }


    
    return ans;
    }
}
