class Solution {
    public int minDeletion(String s, int k) {
        int ans=0;
        int size=0;
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            if(arr[s.charAt(i)-'a']==0) size++;
            arr[s.charAt(i)-'a']++;
        }
        if(size==k) return 0;
        k=size-k;
        Arrays.sort(arr);
        for(int i=0;i<26 && k>0;i++){
            if(arr[i]==0) continue;
            else{
                k--;
                ans += arr[i];
            }
        }
    return ans;
    }
}