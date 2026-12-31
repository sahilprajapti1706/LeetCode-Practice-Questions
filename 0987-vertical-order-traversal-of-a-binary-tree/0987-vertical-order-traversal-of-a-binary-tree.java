/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    static class Entry {
        TreeNode node;
        int col;
        int row;

        Entry(TreeNode node, int col, int row) {
            this.node = node;
            this.col = col;
            this.row = row;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if (root == null) return ans;

        Map<Integer, List<int[]>> map = new TreeMap<>();
        Deque<Entry> q = new ArrayDeque<>();

        q.offer(new Entry(root, 0, 0));

        while (!q.isEmpty()) {

            Entry curr = q.poll();

            if (curr.node.left != null) {
                q.offer(new Entry(curr.node.left, curr.col - 1, curr.row + 1));
            }

            if (curr.node.right != null) {
                q.offer(new Entry(curr.node.right, curr.col + 1, curr.row + 1));
            }

            map.putIfAbsent(curr.col, new ArrayList<>());
            map.get(curr.col).add(new int[]{curr.row, curr.node.val});
        }

        for (List<int[]> list : map.values()) {

            list.sort((a, b) -> {
                if (a[0] != b[0]) {
                    return a[0] - b[0];
                }
                return a[1] - b[1];
            });

            List<Integer> temp = new ArrayList<>();

            for (int[] node : list) {
                temp.add(node[1]);
            }

            ans.add(temp);
        }

        return ans;
    }
}