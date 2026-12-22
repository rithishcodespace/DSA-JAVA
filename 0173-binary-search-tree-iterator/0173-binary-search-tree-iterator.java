// i need to traverse in inorder

class BSTIterator {

    Stack<TreeNode> stack = new Stack<>();

    public BSTIterator(TreeNode root) {
        // go to the deepest left node
        while(root != null){
            stack.push(root);
            root = root.left;
        }
    }
    
    public int next() {
        TreeNode node = stack.pop(); // answer 
        // current stack top will be the root
        if(node.right != null){
            stack.push(node.right); // add right node
            while(stack.peek().left != null){ // push left side nodes
                stack.push(stack.peek().left);
            }

        }
        return node.val;

    }
    
    public boolean hasNext() {
        return !stack.isEmpty();
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */