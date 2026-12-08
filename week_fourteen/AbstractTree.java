/*
 * ============================================================================
 *  COMP 2247 - Algorithms and Data Structures - Fall 2026
 *  Week 13 starter - AbstractTree.java    (DO NOT EDIT - provided for you)
 * ----------------------------------------------------------------------------
 *  Gives the traversal methods a default (do-nothing) body and implements
 *  isEmpty() once for every tree. BST overrides the traversals.
 * ============================================================================
 */
public abstract class AbstractTree<E> implements Tree<E> {

    @Override
    public void inorder() { }

    @Override
    public void preorder() { }

    @Override
    public void postorder() { }

    @Override
    public boolean isEmpty() {
        return getSize() == 0;
    }
}
