class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        //for ech whitespace we need i/3 + (i%3==0 ? 0:+1) bulbs

        int bulbs = 0;
        int ws = 0;
        int coverage=0;

        for(int i=0; i<n; i++){
            coverage += diff[i];
            if(coverage==0){
                ws++;
            }
            else{
                bulbs += (ws+2)/3;
                ws=0;
            }
        }

        bulbs += (ws+2)/3;
        return bulbs;
    }
}