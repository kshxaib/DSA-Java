class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inorderIndexMap = new HashMap<>(); 
        for(int i=0; i<inorder.length; i++){
            inorderIndexMap.put(inorder[i], i);
        }

        TreeNode root = buildTree(inorderIndexMap, preorder, 0, preorder.length -1, inorder, 0, inorder.length -1);
        return root;
    }

    private TreeNode buildTree(Map<Integer, Integer> inorderIndexMap, int preorder[], int preStart, int preEnd,  int inorder[], int inStart, int inEnd){
        if(preStart > preEnd || inStart > inEnd){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);

        int inRoot = inorderIndexMap.get(preorder[preStart]);
        int inLeftNums = inRoot - inStart;

        root.left = buildTree(inorderIndexMap, preorder, preStart +1, preStart + inLeftNums, inorder, inStart, inRoot -1);
        root.right = buildTree(inorderIndexMap, preorder, preStart + inLeftNums +1, preEnd, inorder, inRoot +1, inEnd);

        return root;
    }
}