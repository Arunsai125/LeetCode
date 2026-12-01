class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
       boolean aliceTurn = true;
       int value = 10;
       while(n>=0){
            n-= value;
            aliceTurn = !aliceTurn;
            value--;
       }
    return aliceTurn;
    }
}