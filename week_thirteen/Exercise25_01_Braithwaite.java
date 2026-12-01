/*
 * ============================================================================
 *  COMP 2247 - Algorithms and Data Structures - Fall 2026
 *  Exercise 25.1 - BSTWithHeight                       Due: Dec 6  |  25 pts
 * ----------------------------------------------------------------------------
 *  Author:   Rylan Braithwaite
 *  Date:     11/30/2026
 *
 *  BEFORE YOU START: rename this file AND the class to use your last name,
 *  for example  Exercise25_01_Smith.java  containing  class Exercise25_01_Smith.
 *  Keep it in the same folder as BST.java, Tree.java and AbstractTree.java and
 *  compile everything with   javac *.java   then run   java Exercise25_01_Smith
 *  Submit ONLY your Exercise25_01_YourLastName.java file to D2L.
 *
 *  STATUS:   Compiles and runs as-is; every height prints -1 until you finish
 *            the TODO below.
 *
 *  RULES:    - Extend BST. Do NOT copy or rewrite BST - that is the point.
 *            - height() must be computed RECURSIVELY from the root every time
 *              it is called. Do not add a height field to the nodes and do
 *              not keep a running count in insert().
 *
 *  Rubric:   Correctness & completeness      18 pts
 *            Sample run (height after each insert)   5 pts
 *            Code style & comments            2 pts
 * ============================================================================
 */
public class Exercise25_01_Braithwaite {

    // ------------------------------------------------------------------------
    //  BSTWithHeight extends BST, so it already has insert(), search(),
    //  delete(), the traversals, getSize(), and the protected field  root.
    //
    //  Height means the number of EDGES on the longest path from the root down
    //  to a leaf:
    //        empty tree      ->  -1
    //        one node        ->   0
    //        root + 1 child  ->   1
    //  The height of a node is 1 + the larger of its two children's heights,
    //  and a missing child (null) has height -1.
    // ------------------------------------------------------------------------
    static class BSTWithHeight<E extends Comparable<E>> extends BST<E> {

        /**
         * Returns the height of the whole tree.
         *
         * TODO: call a recursive helper starting at root. For example:
         *           return height(root);
         */
        public int height() {
            return height(root);      // COMPLETED
        }

        /**
         * Returns the height of the subtree rooted at node.
         *
         * TODO: base case  - node == null          -> return -1
         *       recursive  - 1 + Math.max(height(node.left), height(node.right))
         *
         * (TreeNode<E> is BST's node class. It has element, left and right.)
         */
        private int height(TreeNode<E> node) {
            if(node == null){
                return -1;
            }
            return Math.max(height(node.left), height(node.right)) + 1;      // COMPLETED
        }
    }

    // ------------------------------------------------------------------------
    //  Test driver - already written. It inserts 8 values one at a time and
    //  prints the height after each insert. Do not change the values.
    // ------------------------------------------------------------------------
    public static void main(String[] args) {
        BSTWithHeight<Integer> tree = new BSTWithHeight<>();

        System.out.println("Empty tree height: " + tree.height()
                + "      (expected -1)");

        int[] values = {50, 30, 70, 20, 40, 60, 80, 10};
        int[] expected = {0, 1, 1, 2, 2, 2, 2, 3};

        for (int i = 0; i < values.length; i++) {
            tree.insert(values[i]);
            System.out.println("Inserted " + values[i] + " -> height " + tree.height()
                    + "      (expected " + expected[i] + ")");
        }

        // A tree built from sorted values degenerates into a chain, so its
        // height is n - 1.
        BSTWithHeight<Integer> chain = new BSTWithHeight<>();
        for (int v = 1; v <= 6; v++) {
            chain.insert(v);
        }
        System.out.println("Sorted inserts 1..6 -> height " + chain.height()
                + "      (expected 5)");

        // TODO (written answer): in a comment below, explain in one or two
        //       sentences why a tree built from sorted values is so tall.


        //Answer: The reason a tree built from sorted values is so tall is because each value is inserted only on one side.
        //If you wanted a shorter BST, inserting based on "spread out" values (or alternating between inserting left and right) could decrease the depth, and diminish worst case.
        //Instead, since the values are already sorted, the branch only extends to one side and increases the "depth" instead of "width."
    }
}
