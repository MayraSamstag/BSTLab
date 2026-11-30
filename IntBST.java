// BST Lab. Change only the methods marked TODO, one step at a time.
//
//     javac *.java
//     java BSTLab
//
// The rule from Wednesday: start at the root; smaller goes left,
// bigger goes right; stop at null.

public class IntBST {
    private TreeNode root;

    // Given. Insert: start at the root, smaller goes left, bigger goes right.
    public void insert(int x) {
        if (root == null) {
            root = new TreeNode(x);
            return;
        }
        TreeNode current = root;
        while (true) {
            if (x < current.item) {
                if (current.left == null) {
                    current.left = new TreeNode(x);
                    return;
                }
                current = current.left;
            } else if (x > current.item) {
                if (current.right == null) {
                    current.right = new TreeNode(x);
                    return;
                }
                current = current.right;
            } else {
                return; // already in the tree: do nothing
            }
        }
    }

    // Given. Pre-order (VLR): visit, left, right. Wednesday's board rule in code.
    // The public preOrder() starts at the root; the private one does the work.
    // node == null is the stop: an empty side prints nothing, so just return.
    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.item + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    // Step 1: in-order (LVR): left, visit, right.
    // inOrder() is given; write the private inOrder(node) below it.
    // Copy the body of the private preOrder(node) and change two things:
    //   1. Every preOrder call becomes inOrder.
    //   2. Move the System.out.print line so it sits BETWEEN the left and right calls.
    // On a BST the answer comes out sorted.
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(TreeNode node) {
        // TODO
    }

    // Step 2: post-order (LRV): left, right, visit.
    // Same as Step 1, but the System.out.print line goes LAST, after both calls.
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(TreeNode node) {
        // TODO
    }


    // Step 3: contains, with a loop (no recursion).
    // Return true if x is in the tree, false if it is not.
    //   1. Make a variable current and start it at root.
    //   2. Loop while current is not null.
    //   3. Inside the loop:
    //        - if x equals current.item, return true (found it)
    //        - if x is smaller, move current to current.left
    //        - otherwise, move current to current.right
    //   4. After the loop, return false (you fell off the tree at null).
    // Hint: it is insert's walk, but you never add a node.
    public boolean contains(int x) {
        // TODO
        return false;
    }

    // Step 4: min, the smallest item in the tree.
    //   1. If root is null, throw new IllegalStateException("empty tree");
    //   2. Start current at root.
    //   3. Loop while current.left is not null: move current to current.left.
    //   4. Return current.item (the node with nothing to its left).
    public int min() {
        // TODO
        return -1;
    }

    // Step 5: max, the biggest item in the tree.
    // Same steps as min, but go right instead of left.
    //   1. If root is null, throw new IllegalStateException("empty tree");
    //   2. Start current at root.
    //   3. Loop while current.right is not null: move current to current.right.
    //   4. Return current.item.
    public int max() {
        // TODO
        return -1;
    }

    // Step 6: size, how many items are in the tree.
    // A loop cannot do this alone (it can only follow one path), so use
    // recursion, the same shape as inOrder. size() is given; write the
    // private size(node) below it.
    public int size() {
        return size(root);
    }

    //   1. If node is null, return 0 (an empty tree has no items).
    //   2. Otherwise return 1 (this node)
    //        + size(node.left)   (everything on the left)
    //        + size(node.right)  (everything on the right).
    private int size(TreeNode node) {
        // TODO
        return -1;
    }

    // Step 7: sum, all the items added up.
    // Same shape as size, but add node.item instead of 1.
    //   1. If node is null, return 0.
    //   2. Otherwise return node.item + sum(node.left) + sum(node.right).
    public int sum() {
        return sum(root);
    }

    private int sum(TreeNode node) {
        // TODO
        return -1;
    }
}
