class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        findCombination(ans, curr, candidates, 0, target);
        return ans;
    }

    public void findCombination(List<List<Integer>> ans, List<Integer> curr, int candidates[], int index, int target){
        if(index == candidates.length){
            if(target == 0){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }

        if(candidates[index] <= target){
            curr.add(candidates[index]);
            target = target - candidates[index];

            findCombination(ans, curr, candidates, index, target);
            curr.remove(curr.size() - 1);
            target = target + candidates[index];
        }

        findCombination(ans, curr, candidates, index +1, target);
    }
}