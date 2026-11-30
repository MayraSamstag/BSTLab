// BST Lab checker. Do not change this file.
//
//     javac *.java
//     java BSTLab
//
// Each check prints what your code gives (got) next to what it should
// give (expected). Finish a step, run, and move on when it says OK.

public class BSTLab {
    static int ok = 0;
    static int total = 0;

    static void check(String what, Object got, Object expected) {
        total = total + 1;
        boolean same = String.valueOf(got).equals(String.valueOf(expected));
        if (same) {
            ok = ok + 1;
        }
        System.out.println(what);
        System.out.println("   got:      " + got);
        System.out.println("   expected: " + expected + (same ? "   OK" : "   <-- not yet"));
    }

    // Runs a traversal and returns what it printed on the screen.
    static String printed(Runnable traversal) {
        java.io.PrintStream screen = System.out;
        java.io.ByteArrayOutputStream captured = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(captured));
        try {
            traversal.run();
        } finally {
            System.setOut(screen);
        }
        return captured.toString().trim();
    }

    static IntBST build(int[] values) {
        IntBST t = new IntBST();
        for (int i = 0; i < values.length; i++) {
            t.insert(values[i]);
        }
        return t;
    }

    static String minOrError(IntBST t) {
        try {
            return String.valueOf(t.min());
        } catch (IllegalStateException e) {
            return "IllegalStateException: " + e.getMessage();
        } catch (NullPointerException e) {
            return "NullPointerException";
        }
    }

    static String maxOrError(IntBST t) {
        try {
            return String.valueOf(t.max());
        } catch (IllegalStateException e) {
            return "IllegalStateException: " + e.getMessage();
        } catch (NullPointerException e) {
            return "NullPointerException";
        }
    }

    public static void main(String[] args) {
        // Wednesday's worksheet tree and Wednesday's board tree.
        IntBST w = build(new int[] {45, 25, 65, 15, 35, 55, 75, 30});
        IntBST b = build(new int[] {50, 25, 100, 17, 32, 105, 5, 21});
        IntBST empty = new IntBST();

        System.out.println("== Given: insert and preOrder ==");
        check("worksheet tree, preOrder()", printed(() -> w.preOrder()), "45 25 15 35 30 65 55 75");
        check("board tree, preOrder()", printed(() -> b.preOrder()), "50 25 17 5 21 32 100 105");

        System.out.println();
        System.out.println("== Step 1: inOrder ==");
        check("worksheet tree, inOrder()", printed(() -> w.inOrder()), "15 25 30 35 45 55 65 75");
        check("board tree, inOrder()", printed(() -> b.inOrder()), "5 17 21 25 32 50 100 105");

        System.out.println();
        System.out.println("== Step 2: postOrder ==");
        check("worksheet tree, postOrder()", printed(() -> w.postOrder()), "15 30 35 25 55 75 65 45");
        check("board tree, postOrder()", printed(() -> b.postOrder()), "5 21 17 32 25 105 100 50");

        System.out.println();
        System.out.println("== Step 3: contains ==");
        check("worksheet tree, contains(30)", w.contains(30), true);
        check("worksheet tree, contains(45), the root", w.contains(45), true);
        check("worksheet tree, contains(40)", w.contains(40), false);
        check("board tree, contains(105)", b.contains(105), true);
        check("empty tree, contains(7)", empty.contains(7), false);

        System.out.println();
        System.out.println("== Step 4: min ==");
        check("worksheet tree, min()", minOrError(w), "15");
        check("board tree, min()", minOrError(b), "5");
        check("empty tree, min()", minOrError(empty), "IllegalStateException: empty tree");

        System.out.println();
        System.out.println("== Step 5: max ==");
        check("worksheet tree, max()", maxOrError(w), "75");
        check("board tree, max()", maxOrError(b), "105");
        check("empty tree, max()", maxOrError(empty), "IllegalStateException: empty tree");

        System.out.println();
        System.out.println("== Step 6: size ==");
        check("worksheet tree, size()", w.size(), 8);
        check("board tree, size()", b.size(), 8);
        check("empty tree, size()", empty.size(), 0);
        IntBST twice = build(new int[] {45, 25, 45, 25});
        check("insert 45, 25, 45, 25, size()", twice.size(), 2);

        System.out.println();
        System.out.println("== Step 7: sum ==");
        check("worksheet tree, sum()", w.sum(), 345);
        check("board tree, sum()", b.sum(), 355);
        check("empty tree, sum()", empty.sum(), 0);

        System.out.println();
        System.out.println(ok + " of " + total + " checks OK");
    }
}
