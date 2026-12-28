class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {

        // find most recent parent
        // then get the instructions to get their from left in reverse
        // right straight forward

        StringBuilder toStart = new StringBuilder();
        if(!findPath(root, startValue, toStart)) {
            return "";
        }

        StringBuilder toEnd = new StringBuilder();
        if (!findPath(root, destValue, toEnd)) {
            return "";
        }

        int minLength = Math.min(toStart.length(), toEnd.length());

        int i = 0;
        while (i < minLength && toStart.charAt(i) == toEnd.charAt(i)) {
            i++;
        }

        toStart.delete(0, i);
        toEnd.delete(0, i);

        StringBuilder res = new StringBuilder();
        for (int k = 0; k < toStart.length(); k++) {
            res.append('U');
        }

        res.append(toEnd);
        return res.toString();
    }

    public boolean findPath(TreeNode node, int target, StringBuilder path) {
        if (node == null) {
            return false;
        }
        if (node.val == target) {
            return true;
        }

        // choose, explore, unchoose
        path.append('L');
        if (findPath(node.left, target, path)) {
            return true;
        }

        path.deleteCharAt(path.length() - 1);

        path.append('R');
        if (findPath(node.right, target, path)) {
            return true;
        }

        path.deleteCharAt(path.length() - 1);
        return false;
    }
}
