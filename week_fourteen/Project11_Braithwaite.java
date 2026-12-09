import java.util.*;

public class Project11_Braithwaite {

// BST and Node implementation

    public static class Node<E>{
        E key;
        Node<E> left;
        Node<E> right;

        public Node(E key){
            this.key = key;
            left = right;
            right = null;
        }
    }
    public static class BST<E extends Comparable<E>>{
        Node<E> root;
        private int size;

        public BST(){
            root = null;
            size = 0;
        }


        public void insert(E key){
            root = recursiveInsert(root, key);
            size++;
        }

        private Node<E> recursiveInsert(Node<E> root, E key){
            if(root == null){
                root = new Node<>(key);
                return root;
            }else if(key.compareTo(root.key) < 0){
                root.left = recursiveInsert(root.left, key);
            }else{
                root.right = recursiveInsert(root.right, key);
            }
            return root;
        }

        public void delete(E key){
            root = recursiveDelete(root, key);
            if(root != null){
                size--;
            }
        }

        private Node<E> recursiveDelete(Node<E> root, E key){
            if(root == null){
                return root;
            } else if(key.compareTo(root.key) < 0){
                root.left = recursiveDelete(root.left, key);
            } else if (key.compareTo(root.key) > 0){
                root.right = recursiveDelete(root.right, key);
            } else{
                if(root.right == null){
                    return root.left;
                }else if(root.left == null){
                    return root.right;
                }
                E temp = lowestVal(root.right);
                root.key = temp;
                root.right = recursiveDelete(root.right, temp);
            }
            return root;
        }

        public boolean search(E key){
            return recursiveSearch(root, key);
        }

        private boolean recursiveSearch(Node<E> root, E key){
            if(root == null){
                return false;
            }else if(root.key == key){
                return true;
            } else if(key.compareTo(root.key) > 0){
                return recursiveSearch(root.right, key);
            }
            return recursiveSearch(root.left, key);
        }

        public int height(){
            return recursiveHeight(root);
        }

        private int recursiveHeight(Node<E> root){
            if(root == null){
                return -1;
            }
            return Math.max(recursiveHeight(root.left), recursiveHeight(root.right)) + 1;
        }

        private E lowestVal(Node<E> root){
            E minimum = root.key;
            while(root.left != null){
                minimum = root.left.key;
                root = root.left;
            }
            return minimum;
        }

        public List<E> inOrder = new ArrayList<>();

        public List<E> inorder(){
            recursiveInorder(root);
            return inOrder;

        }
        private E recursiveInorder(Node<E> root){
            if(root != null){
                recursiveInorder(root.left);
                inOrder.add(root.key);
                recursiveInorder(root.right);
                return root.key;
            }
            return null;
        }

        public List<E> preOrder = new ArrayList<>();

        public List<E> preorder(){
            recursivePreorder(root);
            return preOrder;
        }

        private E recursivePreorder(Node<E> root){
            if(root != null){
                preOrder.add(root.key);
                recursivePreorder(root.left);
                recursivePreorder(root.right);
                return root.key;
            }
            return null;
        }

        public List<E> postorder(){
            recursivePostorder(root);
            return postOrder;
        }

        public List<E> postOrder = new ArrayList<>();

        private E recursivePostorder(Node<E> root){
            if(root != null){
                recursivePostorder(root.left);
                recursivePostorder(root.right);
                postOrder.add(root.key);
                return root.key;
            }
            return null;
        }

        public int size(){
            return size;
        }
    }

    //Inseting in order is less beneficial than inserting properly by root. Inserting in order from 1 to 7 results in a height of 6.
    //This is because BSTs don't have rotation implementation, so they have no way of balancing the tree.
    //This degenerates time complexity and Big O because it takes longer to sift through an unordered BST to find a value.
    //Additionally, inserting in the proper root order results in a height of 2, in which the BST is properly ordered.
    //Instead of 1 being declared as the root and adding to the right side constantly, 4 is declared as the root and dispursed evenly based on insertion order.
    //In this case, 2 is the left child of 4, and 6 is the right, and so on.

    /*
    AVL Tree Explanation using Diagrams:

    Step 1, insertion: 10

    The AVL tree starts with the insertion 10. Since it's the first node, 10 is registered as the root, and no rotation is needed.

                                            10

    Step 2, insertion: 20

    The AVL tree has 20 inserted on the right side of 10, since 20 > 10. The tree height has not exceeded the subtree height yet, so there is no rotation needed.

                                            10
                                               \
                                                20

    Step 3, insertion: 30
    The AVL tree is now inserted with 30, and that node made the tree become right heavy. The right side exceeds the subtree height h, so a RR (left rotation) is needed. 
    Before Rotation:
                                            10
                                               \
                                                20
                                                  \
                                                   30

    After Rotation: The value 20 will replace the value of 10, shifting it down into the leftmost spot, making 10 the left child of 20 and 30 the right child of 20.
                                            20
                                          /    \       
                                        10      30

    Step 4, insertion; 40
    The AVL tree will now have the value of 40 inserted into the tree. It will go on the right side of 30. Since the tree's height does not exceed the height of subtrees yet, the tree is still balanced and no rotation is needed.

                                            20
                                          /    \
                                        10     30
                                                \
                                                40
    
    Step 5, insertion: 50
    Now the AVL tree will become unbalanced with the insertion of 50. It will exceed h + 1, so a RR rotation is needed. 30 will move up into the root, 20 will become the leftchild of 30, 40 the right, and 50 the right of 40, 10 the left of 20:
    Before rotation:
                                            20
                                          /   \
                                        10    30
                                               \
                                               40
                                                \
                                                50
    After rotation:
                                            30
                                          /   \
                                        20    40
                                       /       \
                                     10        50

    Final step, insertion: 25
    The 25 insertion doe not imbalance the AVL tree, as it goes on the right side of 20. As a result, no rotation is needed, and the tree is complete for now.
                                            30
                                          /   \
                                        20    40
                                       /  \     \
                                     10    25    50
    
    
    */

// Hashmap implementation

    public static class MyHashMap<K, V>{
        
        private class Entry<K, V>{
            K key;
            V value;
            public Entry(K key, V value){
                this.key = key;
                this.value = value;
            }
        }

        private LinkedList<Entry<K, V>>[] storage;
        private int capacity;
        private int size;
        private final double LOAD_FACTOR = 0.75;

        @SuppressWarnings ("unchecked")
        public MyHashMap(){
            this.capacity = 16;
            this.storage = new LinkedList[capacity];
            this.size = 0;

            for(int i = 0; i < capacity; i++){
                storage[i] = new LinkedList<>();
            }
        }

        public int getSize(){
            return size;
        }

        public int getHashIndex(K key){
            return Math.abs(key.hashCode()) % capacity;
        }

        public void put(K key, V value){
            needsRehash();
            int hashIndex = getHashIndex(key);
            LinkedList<Entry<K, V>> store = storage[hashIndex];

            for(int i = 0; i < store.size(); i++){
                if(store.get(i).key.equals(key)){
                    store.get(i).value = value;
                    return;
                }
            }
            store.add(new Entry<>(key, value));
            size++;
        }

        public V get(K key){
            int hashIndex = getHashIndex(key);
            LinkedList<Entry<K,V>> store = storage[hashIndex];

            for(int i = 0; i < store.size(); i++){
                if(store.get(i).key.equals(key)){
                    return store.get(i).value;
                }
            }
            return null;
        }

        public void needsRehash(){
            double CURRENT_FACTOR = (1.0 * size) / capacity;
            if(CURRENT_FACTOR > LOAD_FACTOR){
                rehash();
            }
        }
        @SuppressWarnings ("unchecked")
        public void rehash(){
            LinkedList<Entry<K,V>>[] oldStorage = storage;
            capacity = capacity * 2;
            storage = new LinkedList[capacity];

            for(int i = 0; i < capacity; i++){
                storage[i] = new LinkedList<>();
            }
            size = 0;
            for(LinkedList<Entry<K,V>> store : oldStorage){
                for(Entry<K,V> entry : store){
                    put(entry.key, entry.value);
                }
            }
        }

        public boolean remove(K key){
            int hashIndex = getHashIndex(key);
            LinkedList<Entry<K, V>> store = storage[hashIndex];
            for(int i = 0; i < store.size(); i++){
                if(store.get(i).key.equals(key)){
                    store.remove(i);
                    size--;
                    return true;
                }
            }
            return false;
        }

        public boolean containsKey(K key){
            int hashIndex = getHashIndex(key);
            LinkedList<Entry<K, V>> store = storage[hashIndex];
            for(int i = 0; i < store.size(); i++){
                if(store.get(i).key.equals(key)){
                    return true;
                }
            }
            return false;
        }
        public void hashTableOut(){
            int count = 1;
            for(LinkedList<Entry<K, V>> store : storage){
                for(Entry<K,V> entry : store){
                    double percent = ((count * 100) / capacity);
                    System.out.print(" Value Distro: " + entry.value + ", Percent: " + percent + "\n");
                    count++;
                }
            }
        }
    }

    //Testing

    public static void main(String[] args) {
        BST<Integer> binary = new BST<>();
        BST<Integer> tree = new BST<>();

        binary.insert(1);
        binary.insert(2);
        binary.insert(3);
        binary.insert(4);
        binary.insert(5);
        binary.insert(6);
        binary.insert(7);

        System.out.println("Height of first BST: " + binary.height());

        tree.insert(4);
        tree.insert(2);
        tree.insert(6);
        tree.insert(1);
        tree.insert(3);
        tree.insert(5);
        tree.insert(7);

        System.out.println("Preorder: " + tree.preorder());
        System.out.println("Postorder: " + tree.postorder());
        System.out.println("Inorder: " + tree.inorder());

        System.out.println("Height of second BST: " + tree.height());

        MyHashMap<Integer, String> hashMap = new MyHashMap<>();

        hashMap.put(1, "Jimmy");
        hashMap.put(2, "Mary");
        hashMap.put(3, "Lucas");
        hashMap.put(4, "Ness");
        hashMap.put(5, "Martha");
        hashMap.put(6, "Steve");
        hashMap.put(7, "Christian");
        hashMap.put(8, "Robin");
        hashMap.put(9, "Jesse");
        hashMap.put(10, "Walter");
        hashMap.put(11, "Saul");
        hashMap.put(12, "Skyler");
        hashMap.put(13, "Gus");
        hashMap.put(14, "Mike");
        hashMap.put(15, "Hank");
        hashMap.put(16, "Junior");
        hashMap.put(17, "Judas");
        hashMap.put(18, "Sukuna");
        hashMap.put(19, "Gojo");
        hashMap.put(20, "I ran out of names!");

        System.out.println("\nBucket Distro of HashMap");
        hashMap.hashTableOut();

    }
}


// Credit to https://www.geeksforgeeks.org/java/java-program-to-implement-hash-table-chaining-with-list-heads/ and https://www.geeksforgeeks.org/java/java-program-to-construct-a-binary-search-tree/ for BST and HashMap ideas.
//Also watched https://www.youtube.com/watch?v=Gt2yBZAhsGM&t=175s for further BST elabroation
// Used Claude for debugging and elaboration of AVL tree methodology.