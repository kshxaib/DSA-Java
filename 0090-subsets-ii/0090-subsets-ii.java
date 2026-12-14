class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(nums);

        findSubsets(ans, curr, nums, 0);
        return ans;
    }

    public void findSubsets(List<List<Integer>> ans, List<Integer> curr, int nums[], int index){
        ans.add(new ArrayList<>(curr));

        for(int i=index; i<nums.length; i++){
            if(i>index && nums[i] == nums[i-1]){
                continue;
            }

            curr.add(nums[i]);
            findSubsets(ans, curr, nums, i+1);
            curr.remove(curr.size() -1);
        }
    }
}