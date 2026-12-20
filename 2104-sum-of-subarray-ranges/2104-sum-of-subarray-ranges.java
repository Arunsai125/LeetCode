class Solution {
    public long subArrayRanges(int[] nums) {
        return subArrayMaximum(nums) - subArrayMinimum(nums);
    }
    public long subArrayMaximum(int[] nums){
        int nge[] = findNGE(nums);
        int pge[] = findPGE(nums);
        long ans=0;
        for(int i=0;i<nums.length;i++){
            ans += ((long)nums[i]*(nge[i]-i)*(i-pge[i]));
        }
    return ans;
    }
    public long subArrayMinimum(int[] nums){
        int nse[] = findNSE(nums);
        int pse[] = findPSE(nums);
        long ans=0;
        for(int i=0;i<nums.length;i++){
            ans += ((long)nums[i]*(nse[i]-i)*(i-pse[i]));
        }
    return ans;
    }
    public int[] findNGE(int[] nums){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i]) st.pop();
            if(st.isEmpty()) ans[i] = nums.length;
            else ans[i] = st.peek();
            st.push(i);
        }
    return ans; 
    }
    public int[] findNSE(int[] nums){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
            if(st.isEmpty()) ans[i] = nums.length;
            else ans[i] = st.peek();
            st.push(i);
        }
    return ans; 
    }
    public int[] findPSE(int[] nums){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            if(st.isEmpty()) ans[i] = -1;
            else ans[i] = st.peek();
            st.push(i);
        }
    return ans;
    }
    public int[] findPGE(int[] nums){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();
            if(st.isEmpty()) ans[i] = -1;
            else ans[i] = st.peek();
            st.push(i);
        }
    return ans;
    }
    

}