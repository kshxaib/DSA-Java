class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        StringBuilder curr = new StringBuilder();

        if(digits.length() == 0) return ans;

        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        findCombinations(ans, curr, map, digits, 0);
        return ans;
    }

    public void findCombinations(List<String> ans, StringBuilder curr, String map[], String digits, int index){
        if(index == digits.length()){
            ans.add(curr.toString());
            return;
        }

        int currNum = digits.charAt(index) - '0';
        String letters = map[currNum];

        for(int i=0; i<letters.length(); i++){
            curr.append(letters.charAt(i));
            findCombinations(ans, curr, map, digits, index +1);
            curr.deleteCharAt(curr.length() -1);
        }
    }
}