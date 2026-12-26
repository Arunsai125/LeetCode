class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int[] switched = new int[101];
        for(int i : bulbs){
            if(switched[i]==0) switched[i] = 1;
            else switched[i] = 0;
        }
        for(int i=1;i<=100;i++) if(switched[i]==1) ans.add(i);
    return ans;
    }
}