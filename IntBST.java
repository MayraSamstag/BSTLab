// BST Lab. Change only the methods marked TODO, one step at a time.
//
// javac *.java
// java BSTLab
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
    // Every recursive method needs a stop: an empty side prints nothing, so just return.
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
    // 1. Every preOrder call becomes inOrder.
    // 2. Move the System.out.print line so it sits BETWEEN the left and right calls.
    // On a BST the answer comes out sorted.
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.item + " ");
        inOrder(node.right);
    }

    // Step 2: post-order (LRV): left, right, visit.
    // Same idea as Step 1, except the System.out.print line goes LAST, after both calls.
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.item + " ");
    }

    // Step 3: contains, with a loop (no recursion).
    // Return true if x is in the tree, false if it is not.
    // 1. Make a variable current and start it at root.
    // 2. Loop while current is not null.
    // 3. Inside the loop:
    // - if x equals current.item, return true (found it)
    // - if x is smaller, move current to current.left
    // - otherwise, move current to current.right
    // 4. After the loop, return false (you fell off the tree at null).
    // Hint: it is insert's walk, but you never add a node.
    public boolean contains(int x) {
        TreeNode current = root;
        while (current != null) {
            if (x == current.item) {
                return true;
            } else if (x < current.item) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    // Step 4: min, the smallest item in the tree.
    // 1. If root is null, throw new IllegalStateException("empty tree");
    // 2. Make current start at root.
    // 3. Loop while current.left is not null: move current to current.left.
    // 4. Return current.item (the node with nothing to its left).
    public int min() {
        if (root == null) {
            throw new IllegalStateException("empty tree");
        }
        TreeNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.item;
    }

    // Step 5: max, the biggest item in the tree.
    // Same idea as min, except go right instead of left.
    // 1. If root is null, throw new IllegalStateException("empty tree");
    // 2. Make current start at root.
    // 3. Loop while current.right is not null: move current to current.right.
    // 4. Return current.item.
    public int max() {
        if (root == null) {
            throw new IllegalStateException("empty tree");
        }
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.item;
    }

    // Step 6: size, how many items are in the tree.
    // A loop cannot do this alone (it can only follow one path), so use
    // recursion, the same shape as inOrder. size() is given; write the
    // private size(node) below it.
    public int size() {
        return size(root);
    }

    private int size(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + size(node.left) + size(node.right);
    }

    // Step 7: sum, add all the items in the tree.
    // Same idea as size; write both sum() and sum(node).
    // Empty tree: return 0 (adding 0 changes nothing).
    // Non-empty: return node.item + sum(node.left) + sum(node.right).
    public int sum() {
        return sum(root);
    }

    private int sum(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return node.item + sum(node.left) + sum(node.right);
    }
}