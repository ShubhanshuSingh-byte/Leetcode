class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;

        for(char c: s.toCharArray()){
            if(c>=48 && c<=57){
                if(c-48>a){
                    b=a;
                    a=c-48;
                }
                else if(c-48>b && c-48!=a){
                    b=c-48;
                }
            }
        }

        return a==b ? -1 : b;
    }
}