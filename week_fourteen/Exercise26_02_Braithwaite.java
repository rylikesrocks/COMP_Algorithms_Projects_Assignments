

public class Exercise26_02_Braithwaite {

    //Had to import the BST with height class because it didn't have a .java file of its own

    static class BSTWithHeight<E extends Comparable<E>> extends BST<E> {

        public int height() {
            return height(root);
        }

        private int height(TreeNode<E> node) {
            if(node == null){
                return -1;
            }
            return Math.max(height(node.left), height(node.right)) + 1;
        }
    }

    //Tree declarations for testing

        static AVLTree<Integer> treeOne = new AVLTree<>();
        static BSTWithHeight<Integer> treeTwo = new BSTWithHeight<>();

    //Utilizing two different no args that start at the root of each tree. I had some trouble trying to get a generalized method to work, so I used two separate.

        static public boolean isBalanced(){
            return isBalanced(treeOne.root) != -1;
        }

        static public boolean isBalancedBST(){
            return isBalanced(treeTwo.root) != -1;
        }

    //Recursive helper to check for imbalancing, returns -1 if imbalanced.

        public static <E> int isBalanced(BST.TreeNode<E> node){
                if(node != null){
                    int leftSubCheck = isBalanced(node.left);
                    if(leftSubCheck == -1){
                        return -1;
                    }

                    int rightSubCheck = isBalanced(node.right);
                    if (rightSubCheck == -1){
                        return -1;
                    }

                    if(Math.abs(leftSubCheck - rightSubCheck) > 1){
                        return -1;
                    }

                    return Math.max(leftSubCheck, rightSubCheck) + 1;
                }
            return 0;
        }

    //Testing

    public static void main(String[] args) {

        int[] valueOne = {10, 20, 30, 40, 50, 60, 70, 80};
        for (int v : valueOne) {
            treeOne.insert(v);
        }

        int[] valueTwo = {10, 20, 30, 40, 50, 60, 70, 810};

        for (int i = 0; i < valueTwo.length; i++) {
            treeTwo.insert(valueTwo[i]);
        }

        System.out.println("AVL tree returns: " + isBalanced());
        System.out.println("BST returns: " + isBalancedBST());
    }
}

//Credit to claude with help debugging logic errors.
