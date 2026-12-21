class Solution {
    public boolean checkValidString(String s) {
        int max = 0;
        int min = 0;

        for(char ch : s.toCharArray()){
            if(ch == '('){
                min++;
                max++;
            } else if(ch == ')'){
                min--;
                max--;
            } else {
                min--;  // ch = )  -> it means we got one closing
                max++;  // ch = (  -> it means got another opening 
            }

            if(max < 0){
                return false;
            }

            min = Math.max(min, 0);
        }

        return min == 0;
    }
}