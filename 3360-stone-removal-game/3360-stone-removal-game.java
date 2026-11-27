class Solution {
    public boolean canAliceWin(int n) {
        boolean alice = true;
        int i=10;

        while(n>=0){
            n-=i;
            i--;
            alice = !alice;
        }

        return alice;
    }
}