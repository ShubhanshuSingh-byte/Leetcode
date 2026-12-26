class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        
        for(int i: bulbs){
            if (set.contains(i)) {
                set.remove(i);
            } else {
                set.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>(set);
        Collections.sort(ans);

        return ans;
    }
}