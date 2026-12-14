class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();

        findPartition(ans, curr, s, 0);
        return ans;
    }

    public void findPartition(List<List<String>> ans, List<String> curr, String s, int index){
        if(index == s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=index; i<s.length(); i++){
            if(isPalindrome(s, index, i)){
                curr.add(s.substring(index, i+1));
                findPartition(ans, curr, s, i+1);
                curr.remove(curr.size() -1);
            }
        }
    }

    public boolean isPalindrome(String s, int index, int i) {
        while (index < i) { 
            if (s.charAt(index) != s.charAt(i)) {
                return false;
            }

            index++;
            i--;
        }

        return true;
    }
}