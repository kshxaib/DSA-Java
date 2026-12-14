class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean used[] = new boolean[nums.length];

        generateAns(ans, curr, used, nums);
        return ans;
    }

    public void generateAns(List<List<Integer>> ans, List<Integer> curr, boolean used[], int nums[]){
        if(curr.size() == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(used[i]){
                continue;
            }

            curr.add(nums[i]);
            used[i] = true;

            generateAns(ans, curr, used, nums);

            curr.remove(curr.size() -1);
            used[i] = false;
        }
    }
}