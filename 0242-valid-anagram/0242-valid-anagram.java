class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ch = s.toCharArray();
        char[] th = t.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(th);
        String sortedS = new String(ch);
        String sortedT = new String(th);
        if(sortedS.equals(sortedT))return true;
        
        return false;
    }
}