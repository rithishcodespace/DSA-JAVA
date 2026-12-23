// level order traversal

class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int n = q.size();

            double sum=0, size = 0;
            for(int i=0;i<n;i++){
                TreeNode node = q.poll();

                if(node.left != null)q.add(node.left);
                if(node.right != null)q.add(node.right);

                sum += (double)node.val;
                size++;
            }

            list.add(sum/(double)size);
        }

        return list;
    }
}