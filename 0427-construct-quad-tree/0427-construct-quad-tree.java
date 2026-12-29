/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(int[][] grid) {
        return quad_tree(grid, 0, grid.length-1, 0, grid[0].length-1);
    }
    public Node quad_tree(int[][] grid, int tr, int br, int lc, int rc){
        boolean res = isValid(grid, tr, br, lc, rc);

        Node root;

        if(res){
            root = new Node(grid[tr][lc]==1, true);
        }
        else{ // divide into 4
            int midRow = (tr + br) / 2;
            int midCol = (lc + rc) / 2;

            Node topLeft = quad_tree(grid, tr, midRow, lc, midCol);
            Node topRight = quad_tree(grid, tr, midRow, midCol + 1, rc);
            Node bottomLeft = quad_tree(grid, midRow + 1, br, lc, midCol);
            Node bottomRight = quad_tree(grid, midRow + 1, br, midCol + 1, rc);

            root = new Node();

            root.topLeft = topLeft;
            root.topRight = topRight;
            root.bottomLeft = bottomLeft;
            root.bottomRight = bottomRight;
        }

        return root;
    }
    public boolean isValid(int[][] grid, int tr, int br, int lc, int rc){
        for(int i=tr;i<=br;i++){
            for(int j=lc;j<=rc;j++){
                if(grid[i][j] != grid[tr][lc]){
                    return false;
                }
            }
        }
        return true;
    }
}