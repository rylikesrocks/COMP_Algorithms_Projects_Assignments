
/*
 * ============================================================================
 *  COMP 2247 - Algorithms and Data Structures - Fall 2026
 *  Exercise 26.1 - Build and Traverse an AVL Tree      Due: Dec 6  |  25 pts
 * ----------------------------------------------------------------------------
 *  Author:   Rylan Braithwaite
 *  Date:     11/30/2026
 *
 *  BEFORE YOU START: rename this file AND the class to use your last name,
 *  for example  Exercise26_01_Smith.java  containing  class Exercise26_01_Smith.
 *  Keep it in the same folder as AVLTree.java, BST.java, Tree.java and
 *  AbstractTree.java and compile everything with   javac *.java
 *  then run   java Exercise26_01_Smith
 *  Submit ONLY your Exercise26_01_YourLastName.java file to D2L.
 *
 *  STATUS:   Compiles and runs as-is; the output is empty until you finish
 *            the TODOs.
 *
 *  This week you only USE the AVLTree - you do not write or change it. Its
 *  insert() already rebalances. You are exercising the BST behavior it
 *  inherits: insert, search, the three traversals, path and getSize.
 *
 *  Handy facts about the tree you are given (read BST.java):
 *    - tree.inorder(), tree.preorder(), tree.postorder() PRINT each element
 *      followed by a space. They do not return anything, so print your label
 *      first with System.out.print(...) and end the line yourself afterward.
 *    - tree.path(x) returns an ArrayList of nodes from the root down to x.
 *      Read a node's value with  node.element .
 *    - tree.getSize() returns the number of nodes.
 *
 *  Rubric:   Correctness & completeness              18 pts
 *            Sample run (traversals, search, path, count)   5 pts
 *            Code style & comments                    2 pts
 * ============================================================================
 */

public class Exercise26_01_Braithwaite {

    public static void main(String[] args) {
        AVLTree<Integer> tree = new AVLTree<>();

        // ---------------------------------------------------------------
        // Step 1 - insert at least 7 values. These 8 are given; keep them.
        // ---------------------------------------------------------------
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10};
        for (int v : values) {
            tree.insert(v);
        }

        // ---------------------------------------------------------------
        // Step 2 - print the tree three ways, one line each.
        //
        // TODO: print the label, call the traversal, then end the line:
        //           System.out.print("Inorder:   ");
        //           tree.inorder();
        //           System.out.println();
        //       Do the same for preorder and postorder. - COMPLETED
        //
        //   (expected)  Inorder:   10 20 30 40 50 60 70 80
        //   (expected)  Preorder:  50 30 20 10 40 70 60 80
        //   (expected)  Postorder: 10 20 40 30 60 80 70 50
        // ---------------------------------------------------------------
        System.out.print("Inorder: ");
        tree.inorder();
        System.out.println();
        System.out.print("Preorder: ");
        tree.preorder();
        System.out.println();
        System.out.print("Postorder: ");
        tree.postorder();
        System.out.println();

        // ---------------------------------------------------------------
        // Step 3 - search for a value that IS in the tree and print the
        //          path from the root to it.
        //
        // TODO: search for 40 and print the boolean result, then call
        //       tree.path(40) and print each node's element in order,
        //       separated by " -> ". - COMPLETED
        //
        //   (expected)  search(40): true
        //   (expected)  Path from root to 40: 50 -> 30 -> 40
        // ---------------------------------------------------------------
        int target = 40;
        System.out.println("search(" + target + "): " + tree.search(target));
        System.out.print("Path from root to " + target + ": ");
        boolean isFirst = true;

        for(BST.TreeNode<Integer> findNode : tree.path(target)){
            if(isFirst == true){
                System.out.print(findNode.element);
                isFirst = false;
            }else{
                System.out.print(" -> " + findNode.element);
            }

        }
        System.out.println();

        // ---------------------------------------------------------------
        // Step 4 - report the total number of nodes.
        //
        // TODO: print tree.getSize(). - COMPLETED
        //
        //   (expected)  Number of nodes: 8
        // ---------------------------------------------------------------

        System.out.println("Number of nodes: " + tree.getSize());
    }
}
