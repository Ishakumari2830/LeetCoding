class Solution {
    public int maxNumberOfBalloons(String text) {
        String s = "balloon";
        HashMap<Character, Integer> mp = new HashMap<>();
        for(char c : text.toCharArray()){
            mp.put(c, mp.getOrDefault(c,0)+1);

        }
        int ans = Integer.MAX_VALUE;

        for(char c : s.toCharArray()) {

            int freq = mp.getOrDefault(c, 0);

            if(c == 'l' || c == 'o') {
                freq = freq / 2;
            }

            ans = Math.min(ans, freq);
        }

        return ans;
    }
}