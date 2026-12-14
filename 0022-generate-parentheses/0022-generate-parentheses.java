class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        String curr = new String();

        generateAns(ans, curr, n, 0, 0);
        return ans;
    }

    public void generateAns(List<String> ans, String curr, int n, int open, int close){
        if(curr.length() == 2*n){
            ans.add(curr);
            return;
        }

        if(open < n){
            generateAns(ans, curr + "(", n, open +1, close);
        }

        if(close < open){
            generateAns(ans, curr + ")", n, open, close +1);
        }
    }
}