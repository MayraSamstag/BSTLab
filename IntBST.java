// BST Lab. Change only the methods marked TODO, one step at a time.
//
//     javac *.java
//     java BSTLab
//
// The rule from Wednesday: start at the root; smaller goes left,
// bigger goes right; stop at null.

public class IntBST {
    private TreeNode root;

    // Given (read it on the projector). The hand rule from Wednesday, in code.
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

    // Given. In-order (LVR): left, visit, right.
    public String inOrder() {
        return inOrder(root).trim();
    }

    private String inOrder(TreeNode node) {
        if (node == null) {
            return "";
        }
        return inOrder(node.left) + node.item + " " + inOrder(node.right);
    }

    // Given. Pre-order (VLR): visit, left, right.
    public String preOrder() {
        return preOrder(root).trim();
    }

    private String preOrder(TreeNode node) {
        if (node == null) {
            return "";
        }
        return node.item + " " + preOrder(node.left) + preOrder(node.right);
    }

    // Given. Post-order (LRV): left, right, visit.
    public String postOrder() {
        return postOrder(root).trim();
    }

    private String postOrder(TreeNode node) {
        if (node == null) {
            return "";
        }
        return postOrder(node.left) + postOrder(node.right) + node.item + " ";
    }

    // Step 1: contains, with a loop (no recursion).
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

    // Step 2: min, the smallest item in the tree.
    //   1. If root is null, throw new IllegalStateException("empty tree");
    //   2. Start current at root.
    //   3. Loop while current.left is not null: move current to current.left.
    //   4. Return current.item (the node with nothing to its left).
    public int min() {
        // TODO
        return -1;
    }

    // Step 3: max, the biggest item in the tree.
    // Same steps as min, but go right instead of left.
    //   1. If root is null, throw new IllegalStateException("empty tree");
    //   2. Start current at root.
    //   3. Loop while current.right is not null: move current to current.right.
    //   4. Return current.item.
    public int max() {
        // TODO
        return -1;
    }

    // Step 4: size, how many items are in the tree.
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
}
