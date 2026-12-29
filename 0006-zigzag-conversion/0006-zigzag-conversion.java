class Solution {
    public String convert(String s, int numRows) {
        if(numRows ==1 || numRows > s.length())return s ;
        List<StringBuilder> rows = new ArrayList<>();
        for(int i = 0; i< numRows ; i++){
            rows.add(new StringBuilder());
        }
        int row = 0;
        int direction = 1;
        for(int i = 0; i<s.length() ; i++){
            rows.get(row).append(s.charAt(i));

            if(row == 0){
                direction = 1;
            }
            if(row == numRows -1){
                direction = -1;
            }
            row += direction;
        }
        StringBuilder ans = new StringBuilder();
        for(StringBuilder r : rows){
            ans.append(r);
        }
        return ans.toString();


    }
}