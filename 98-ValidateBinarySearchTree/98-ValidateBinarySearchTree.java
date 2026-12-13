// Last updated: 12/13/2026, 9:33:25 AM
class Solution {
    public boolean isValidBST(TreeNode root) {
        return ValidBST(root).isbst;
    }

    public BstPair ValidBST(TreeNode root){
        // ✅ Base case to avoid NullPointerException
        if (root == null) return new BstPair();

        BstPair lbp = ValidBST(root.left);
        BstPair rbp = ValidBST(root.right);

        // ✅ Fixed typo: BstPair (not BSTPair)
        BstPair sbp = new BstPair();

        sbp.min = Math.min(root.val, Math.min(lbp.min, rbp.min));
        sbp.max = Math.max(root.val, Math.max(lbp.max, rbp.max));

        sbp.isbst = lbp.isbst && rbp.isbst &&
                    (lbp.max < root.val) && (rbp.min > root.val);

        return sbp;
    }

    // ✅ Ensure class name matches
    class BstPair {
        boolean isbst = true;
        long max = Long.MIN_VALUE;
        long min = Long.MAX_VALUE;
    }
}
