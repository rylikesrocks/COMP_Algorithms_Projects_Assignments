/*
 * ============================================================================
 *  COMP 2247 - Algorithms and Data Structures - Fall 2026
 *  Week 13 starter - Tree.java            (DO NOT EDIT - provided for you)
 * ----------------------------------------------------------------------------
 *  The interface every tree in this chapter implements. BST and AVLTree both
 *  end up here, so anything you can do with a Tree you can do with either one.
 * ============================================================================
 */
public interface Tree<E> extends Iterable<E> {

    /** Returns true if the element is in the tree. */
    boolean search(E e);

    /** Inserts e. Returns true if inserted, false if it was already there. */
    boolean insert(E e);

    /** Deletes e. Returns true if deleted, false if it was not in the tree. */
    boolean delete(E e);

    /** Prints the elements left, root, right (sorted order for a BST). */
    void inorder();

    /** Prints the elements root, left, right. */
    void preorder();

    /** Prints the elements left, right, root. */
    void postorder();

    /** Returns the number of elements in the tree. */
    int getSize();

    /** Returns true if the tree has no elements. */
    boolean isEmpty();
}
