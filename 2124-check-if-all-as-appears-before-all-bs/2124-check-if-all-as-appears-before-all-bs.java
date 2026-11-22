class Solution {
    public boolean checkString(String s) {
        boolean appear = false;

        for(char c: s.toCharArray()){
            if(c=='b'){
                appear = true;
            }
            else if(appear && c=='a'){
                return false;
            }
        }
        return true;
    }
}