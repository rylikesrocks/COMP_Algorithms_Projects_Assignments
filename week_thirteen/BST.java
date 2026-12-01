/*
 * ============================================================================
 *  COMP 2247 - Algorithms and Data Structures - Fall 2026
 *  Week 13 starter - BST.java             (DO NOT EDIT - provided for you)
 * ----------------------------------------------------------------------------
 *  A complete binary search tree (Chapter 25). You EXTEND this class in
 *  Exercise 25.1 (BSTWithHeight) and AVLTree extends it too - you do not
 *  rewrite it.
 *
 *  Things you will want to know:
 *    - root and size are protected, so a subclass can read them.
 *    - Nodes are BST.TreeNode<E>. A node has element, left and right.
 *      An empty tree has root == null.
 *    - The three traversal methods PRINT each element followed by a space.
 *    - path(e) returns the nodes from the root down to e (see Exercise 26.1).
 *    - There is deliberately NO height() method. Writing it is Exercise 25.1.
 *
 *  Keep every file from this folder in the SAME directory and compile with:
 *      javac *.java
 * ============================================================================
 */
import java.util.ArrayList;
import java.util.Iterator;

public class BST<E extends Comparable<E>> extends AbstractTree<E> {

    protected TreeNode<E> root;
    protected int size = 0;

    /** Creates an empty tree. */
    public BST() { }

    /** Creates a tree from an array, inserting the elements in order. */
    public BST(E[] objects) {
        for (E o : objects) {
            insert(o);
        }
    }

    // ------------------------------------------------------------------ search

    @Override
    public boolean search(E e) {
        TreeNode<E> current = root;
        while (current != null) {
            if (e.compareTo(current.element) < 0) {
                current = current.left;
            } else if (e.compareTo(current.element) > 0) {
                current = current.right;
            } else {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ insert

    /** Inserts e as a new leaf. Duplicates are not allowed. */
    @Override
    public boolean insert(E e) {
        if (root == null) {
            root = createNewNode(e);
        } else {
            TreeNode<E> parent = null;
            TreeNode<E> current = root;
            while (current != null) {
                if (e.compareTo(current.element) < 0) {
                    parent = current;
                    current = current.left;
                } else if (e.compareTo(current.element) > 0) {
                    parent = current;
                    current = current.right;
                } else {
                    return false;               // duplicate
                }
            }
            if (e.compareTo(parent.element) < 0) {
                parent.left = createNewNode(e);
            } else {
                parent.right = createNewNode(e);
            }
        }
        size++;
        return true;
    }

    /** Subclasses (AVLTree) override this to build a different kind of node. */
    protected TreeNode<E> createNewNode(E e) {
        return new TreeNode<>(e);
    }

    // ------------------------------------------------------------------ delete

    /**
     * Deletes e using the three cases from the reading:
     *   1. leaf             - unlink it
     *   2. one child        - replace the node with its child
     *   3. two children     - copy the in-order successor (smallest value in
     *                         the right subtree) into the node, then unlink
     *                         the successor
     */
    @Override
    public boolean delete(E e) {
        TreeNode<E> parent = null;
        TreeNode<E> current = root;
        while (current != null) {
            if (e.compareTo(current.element) < 0) {
                parent = current;
                current = current.left;
            } else if (e.compareTo(current.element) > 0) {
                parent = current;
                current = current.right;
            } else {
                break;
            }
        }
        if (current == null) {
            return false;                       // not found
        }

        TreeNode<E> changedParent;              // lowest node whose subtree changed
        if (current.left == null || current.right == null) {
            TreeNode<E> child = (current.left != null) ? current.left : current.right;
            if (parent == null) {
                root = child;
            } else if (parent.left == current) {
                parent.left = child;
            } else {
                parent.right = child;
            }
            changedParent = parent;
        } else {
            TreeNode<E> parentOfSuccessor = current;
            TreeNode<E> successor = current.right;
            while (successor.left != null) {
                parentOfSuccessor = successor;
                successor = successor.left;
            }
            current.element = successor.element;
            if (parentOfSuccessor.left == successor) {
                parentOfSuccessor.left = successor.right;
            } else {
                parentOfSuccessor.right = successor.right;
            }
            changedParent = parentOfSuccessor;
        }
        size--;
        afterDelete(changedParent);
        return true;
    }

    /** Hook for subclasses (AVLTree rebalances here). BST does nothing. */
    protected void afterDelete(TreeNode<E> changedParent) { }

    // -------------------------------------------------------------- traversals

    @Override
    public void inorder() {
        inorder(root);
    }

    protected void inorder(TreeNode<E> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.element + " ");
        inorder(node.right);
    }

    @Override
    public void preorder() {
        preorder(root);
    }

    protected void preorder(TreeNode<E> node) {
        if (node == null) return;
        System.out.print(node.element + " ");
        preorder(node.left);
        preorder(node.right);
    }

    @Override
    public void postorder() {
        postorder(root);
    }

    protected void postorder(TreeNode<E> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.element + " ");
    }

    // -------------------------------------------------------------------- misc

    /** Returns the nodes from the root down to the node holding e. */
    public ArrayList<TreeNode<E>> path(E e) {
        ArrayList<TreeNode<E>> list = new ArrayList<>();
        TreeNode<E> current = root;
        while (current != null) {
            list.add(current);
            if (e.compareTo(current.element) < 0) {
                current = current.left;
            } else if (e.compareTo(current.element) > 0) {
                current = current.right;
            } else {
                break;
            }
        }
        return list;
    }

    @Override
    public int getSize() {
        return size;
    }

    /** Returns the root node (null for an empty tree). */
    public TreeNode<E> getRoot() {
        return root;
    }

    /** Removes every element. */
    public void clear() {
        root = null;
        size = 0;
    }

    /** Iterates the elements in inorder (sorted) order. */
    @Override
    public Iterator<E> iterator() {
        return new InorderIterator();
    }

    private class InorderIterator implements Iterator<E> {
        private final ArrayList<E> list = new ArrayList<>();
        private int current = 0;

        InorderIterator() {
            collect(root);
        }

        private void collect(TreeNode<E> node) {
            if (node == null) return;
            collect(node.left);
            list.add(node.element);
            collect(node.right);
        }

        @Override
        public boolean hasNext() {
            return current < list.size();
        }

        @Override
        public E next() {
            return list.get(current++);
        }
    }

    // -------------------------------------------------------------------- node

    /** A node in the tree. An empty child is null. */
    public static class TreeNode<E> {
        protected E element;
        protected TreeNode<E> left;
        protected TreeNode<E> right;

        public TreeNode(E e) {
            element = e;
        }
    }
}
