class Solution {
    public boolean isAnagram(String s, String t) {
        // char[] ch = s.toCharArray();
        // char[] th = t.toCharArray();
        // Arrays.sort(ch);
        // Arrays.sort(th);
        // String sortedS = new String(ch);
        // String sortedT = new String(th);
        // if(sortedS.equals(sortedT))return true;
        
        // return false;

       if(s.length() != t.length())return false;
        HashMap<Character , Integer> mpp = new HashMap<>();
        for(char c : s.toCharArray()){
            mpp.put(c , mpp.getOrDefault(c,0)+1);
        }

        for(char th : t.toCharArray()){
            
            if(!mpp.containsKey(th) || mpp.get(th) == 0){
                return false;
            }
             mpp.put(th, mpp.get(th) - 1);
        }
        return true;
    }
}