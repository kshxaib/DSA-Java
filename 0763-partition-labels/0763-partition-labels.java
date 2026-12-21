class Solution {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();

        List<Integer> ans = new ArrayList<>();
        int start = 0;

        while(start < n){
            int end = s.lastIndexOf(s.charAt(start));

            int i = start;
            while(i <= end){
                int last = s.lastIndexOf(s.charAt(i));
                end = Math.max(end, last);
                i++;
            }

            ans.add(end - start + 1);
            start = end +1;
        }

        return ans;
    }
}