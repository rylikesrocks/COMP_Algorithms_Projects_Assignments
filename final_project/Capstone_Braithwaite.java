import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InaccessibleObjectException;
import java.util.*;
import java.util.stream.Collectors;


public class Capstone_Braithwaite {
    
    class HistoryFullException extends RuntimeException{
        public HistoryFullException(String mes){
            super(mes);
        }
    }

    class HistoryEmptyException extends RuntimeException{
        public HistoryEmptyException(String mes){
            super(mes);
        }
    }

    class LibraryException extends RuntimeException{
        public LibraryException(String mes){
            super(mes);
        }
    }

    class ItemNotAvailableException extends LibraryException{
        public ItemNotAvailableException(String mes){
            super(mes);
        }
    }

    class InvalidISBNException extends LibraryException{
        public InvalidISBNException(String mes){
            super(mes);
        }
    }

    class HoldLimitExceededException extends LibraryException{
        public HoldLimitExceededException(String mes){
            super(mes);
        }
    }

    abstract class LibraryItem implements Comparable<LibraryItem>{
        String title;
        String isbn;
        int year;
        int checkoutCnt;
        int loanPeriod;

        public LibraryItem(){
            title = null;
            isbn = null;
            year = -1;
            checkoutCnt = -1;
            loanPeriod = -1;
        }

        public LibraryItem(String title, String isbn, int year, int checkoutCnt){
            this.title = title;
            this.isbn = isbn;
            this.year = year;
            this.checkoutCnt = checkoutCnt;
            this.loanPeriod = 0;
        }

        abstract int getLoanPeriodDays();
        abstract String getIsbn();
        abstract int getCheckoutCnt();

        @Override
        public String toString(){
            return "Loan Period Days: " + getLoanPeriodDays();
        }
    }

    public class Book extends LibraryItem implements Renewable{
        boolean hardCover;
        Author author;

        public Book(String title, String isbn, Integer year, int checkoutCnt, boolean hardCover, String name, int birthYear){
            super(title, isbn, year, checkoutCnt);
            this.loanPeriod = 20;
            this.hardCover = hardCover;
            this.author = new Author(name, birthYear);
        }

        public int hardCoverCheck(){
            if(hardCover){
                loanPeriod = loanPeriod + 5;
            }
            return loanPeriod;
        }

        @Override 
        public int getLoanPeriodDays(){
            return loanPeriod;
        }

        public String getTitle(){
            return title;
        }

        public Author getAuthor(){
            return author;
        }

        @Override
        public int compareTo(LibraryItem obj){
            if(obj == null){
                return 1;
            }
            int comparing = Integer.compare(this.year, obj.year);
            if(comparing != 0) {
                return comparing;
            }

            if(this.isbn == null && obj.isbn == null) return 0;
            if (this.isbn == null) return -1;
            if (obj.isbn == null) return 1;

            return this.isbn.compareTo(obj.isbn);
        }

        @Override
        public boolean equals(Object o){
            if(this == o){ return true; 
            }else if(o == null || getClass() != o.getClass()){ return false; }
            Book book = (Book) o;
            return isbn.equals(book.isbn);
        }

        @Override 
        public int hashCode(){
            return Objects.hash(isbn);
        }

        @Override 
        public boolean renew(){
            return true;
        }
        @Override
        public String getIsbn(){
            return isbn;
        }
        @Override
        public int getCheckoutCnt(){
            return checkoutCnt;
        }
    }

    public class Author{
        String name;
        int birthYear;

        public Author(String name, int birthYear){
            this.name = name;
            this.birthYear = birthYear;
        }
    }

    public class DVD extends LibraryItem{
        String type;
        String publisher;

        public DVD(String title, String isbn, int year, int checkoutCnt, String type, String publisher){
            super(title, isbn, year, checkoutCnt);
            this.loanPeriod = 14;
            this.type = type;
            this.publisher = publisher;
        }

        @Override
        public int getLoanPeriodDays(){
            return loanPeriod;
        }

        @Override 
            public int compareTo(LibraryItem obj){
            if(obj == null){
                return 1;
            }
            int comparing = Integer.compare(this.year, obj.year);
            if(comparing != 0) {
                return comparing;
            }

            if(this.isbn == null && obj.isbn == null) return 0;
            if (this.isbn == null) return -1;
            if (obj.isbn == null) return 1;

            return this.isbn.compareTo(obj.isbn);
        }
        @Override
        public boolean equals(Object o){
            if(this == o){ return true; 
            }else if(o == null || getClass() != o.getClass()){ return false; }
            DVD dvd = (DVD) o;
            return isbn.equals(dvd.isbn);
        }

        @Override 
        public int hashCode(){
            return Objects.hash(isbn);
        }

        @Override
        public String getIsbn(){
            return isbn;
        }
        @Override
        public int getCheckoutCnt(){
            return checkoutCnt;
        }
    }

    public class AudioBook extends LibraryItem implements Renewable{
        int lengthMinutes;
        String speaker;

        public AudioBook(String title, String isbn, int year, int checkoutCnt, int lengthMinutes, String speaker){
            super(title, isbn, year, checkoutCnt);
            this.loanPeriod = 14;
            this.lengthMinutes = lengthMinutes;
            this.speaker = speaker;
        }

        @Override
        int getLoanPeriodDays() {
            return loanPeriod;
        }

        public int sampleListen(){
            System.out.println("Now playing " + title + " with speaker " + speaker + ". Length: " + lengthMinutes);
            return lengthMinutes;
        }

        @Override 
        public boolean renew(){
            return false;
        }

        @Override 
            public int compareTo(LibraryItem obj){
            if(obj == null){
                return 1;
            }
            int comparing = Integer.compare(this.year, obj.year);
            if(comparing != 0) {
                return comparing;
            }

            if(this.isbn == null && obj.isbn == null) return 0;
            if (this.isbn == null) return -1;
            if (obj.isbn == null) return 1;

            return this.isbn.compareTo(obj.isbn);
        }
        @Override
        public boolean equals(Object o){
            if(this == o){ return true; 
            }else if(o == null || getClass() != o.getClass()){ return false; }
            DVD dvd = (DVD) o;
            return isbn.equals(dvd.isbn);
        }

        @Override 
        public int hashCode(){
            return Objects.hash(isbn);
        }
        public String getIsbn(){
            return isbn;
        }

        @Override
        public int getCheckoutCnt(){
            return checkoutCnt;
        }
    }

    interface Renewable{
        public boolean renew();
    }

    public class Patron{
        String name;
        int age;
        int cardId;
        int holdLimit;
        boolean member;
        public int currentHold;

        public Patron(String name, int age, int cardId, boolean member){
            this.name = name;
            this.age = age;
            this.cardId = cardId;
            holdLimit = 3;
            currentHold = 0;
            this.member = member;
        }

        public int increase(){
            currentHold++;
            return holdLimit - currentHold;
        }

        public String getName(){
            return name;
        }

        public boolean getMembershipStatus(){
            return member;
        }
    }

    // Bounded Checkout Stack

    public class BoundedHistoryStack<T>{
        private T[] history;
        private int top;
        private final int cap;

        @SuppressWarnings("unchecked")
        public BoundedHistoryStack(int size){
            this.history = (T[]) new Object[size];
            top = -1;
            cap = size;
        }

        public void push(T value){
            try{
                boolean isFound = false;
                for(int i = 0; i < catalog.size(); i++){
                    if(catalog.get(i).title.equals(value)){
                        isFound = true;
                    }
                }
                if(isFound == false){
                    throw new ItemNotAvailableException("Item was not discovered");
                }
                history[++top] = value;
            }catch(HistoryFullException e){
                System.out.println("Exception: Attempting to add to a stack that has reached maximum capacity: " + cap + " "+ e.getMessage());
            }catch(ItemNotAvailableException e){
                System.out.println("Item was not discovered within the catalog for checkout, please try again");
            }
        }

        public T pop(){
            try {
                T temp = history[top];
                history[top] = null;
                top--;
                return temp;
            } catch (HistoryEmptyException e) {
                System.out.println("Exception: Attempt to remove an empty stack! Capacity: " + cap + " " + e.getMessage());
                return null;
            }
        }

        public T peek(){
            try {
                return history[top];
            } catch (HistoryEmptyException e) {
                System.out.println("Exception: Attempt to look at a NULL stack! Capacity: " + cap + " " + e.getMessage());
                return null;
            }
        }
    }


    // NODE //

    public static class Node<E>{
        E key;
        Node<E> next;
        Node<E> left;
        Node<E> right;

        public Node(E key){
            this.key = key;
            left = right;
            right =null;
        }
    }

    // NODE //

    // Beginning of HoldQueue

    public class HoldQueue implements Iterable<Patron>{
        private Node<Patron> head;
        private Node<Patron> tail;
        private int size;


        public HoldQueue(){
            this.head = null;
            this.tail = null;

            head.next = tail;
            
        }

        public void enqueue(Patron person){
            try{
                Node<Patron> newPerson = new Node<>(person);
                if(isEmpty()){
                    tail = newPerson;
                }
                newPerson.next = head;
                head = newPerson;
                size++;
                if(person.increase() < 0){
                    throw new HoldLimitExceededException("Hold Limit Exceeeded for Patron " + person.getName());
                }
            }catch(HoldLimitExceededException e){
                System.out.println("Further hold limit exceeded with: " + e.getMessage());
            }
        }

        public Patron dequeue(){
            if(isEmpty()){
                throw new NoSuchElementException("Cannot remove on an empty queue");
            }
            Patron temporary = head.key;
            head = head.next;
            size--;

            if(head == null){
                tail = null;
            }
            return temporary;
        }

        public Patron peek(){
            if(isEmpty()){
                throw new NoSuchElementException("Cannot peek on an Empty list");
            }

            return head.key;
        }

        public int size(){
            return size;
        }

        public boolean isEmpty(){
            return size == 0;
        }

        @Override
        public Iterator<Patron> iterator(){
            return new ListIterator();
        }

         public class ListIterator implements Iterator<Patron>{
            Node<Patron> index = head;

            @Override 
            public boolean hasNext() {
                return index != tail;
            }

            @Override
            public Patron next(){
                if (!hasNext()){
                    throw new NoSuchElementException("next() has no next element in the List");
                }
                index = index.next;
                return index.key;
            }
        }
    }

    // End of Hold Queue

    //Catalog Sort Start

    static ArrayList<LibraryItem> catalog = new ArrayList<>();

    //BubbleSort Algorithm

    public void bubbleSort(List<LibraryItem> catalog){
        for(int i = 1; i < catalog.size(); i++){
            for(int j = 0; j < catalog.size() - i; j++){
                if(catalog.get(j).title.compareToIgnoreCase(catalog.get(j).title) > 0){
                    LibraryItem temporary = catalog.get(j);
                    catalog.set(j, catalog.get(j + 1));
                    catalog.set(j + 1, temporary);
                }
            }
        }
    }

    //Collections sort algorithm
    
    public void collectionSort(List<LibraryItem> catalog){
        Collections.sort(catalog, Comparator.comparing(LibraryItem::getIsbn));
    }

    //Binary Search Algorithm

    public int binarySearch(List<LibraryItem> catalog, String target){
        int low = 0;
        int high = catalog.size() -1;
        while(low <= high){
            int middle = low + (high - low) / 2;

            if(catalog.get(middle).title.equals(target)){
                return middle;
            }else if(catalog.get(middle).title.compareTo(target) < 0){
                low = middle + 1;
            }else{
                high = middle -1;
            }
        }
        return -1;
    }

    /*
    
    Big O Analysis:

    For the bubbleSort algorithm, it is the least efficient out of all the sort and search algorithms. It's Big O notation is O(n^2), while the others are much more efficient.
    For the collectionSort algorithm, it is the middle ground between both bubbleSort and binarySearch. It follows O(n log n) notation and is decently reliable.
    For the binarySearch aLgorithm, it is the best out of all three algorithms, following O(log n) for time complexity.



    If I had to pick between collection sort and bubble sort for 50,000 items, I would choose collection sort every time.
    Collection sort is far more efficient with its time complexity, as its best case can be O(n), while average and worst cases follow O(n log n);
    Bubble sort is far inferior due to its average case of O(n^2), meaning that for every n values, the number of recursions and accesses will square each time.
    For a data amount of 4, the algorithm will need to recurse 16 times.


    
    
    */

    //Recursive algorithm that loops through the sorted catalog to find 

    public static int recurse(int index, String target){
        int end = catalog.size();

        if(index > end || index < 0){
            throw new InaccessibleObjectException("Cannot access objects outside of list!");
        }
        if(end > index){ // Base case
            String checkOne = catalog.get(index).title.toLowerCase();
            String checkTwo = target.toLowerCase();
            if(checkOne.contains(checkTwo)){
                System.out.print(" " + catalog.get(index).title + " ");
            }
            return recurse(index + 1, target); //Recursive Case
        }
        return end;

    }
    // BST implementation (From Project 11)
    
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

    //Hashmap implementation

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

    /*
    When making the File I/O, I found that it would have been easier to query a Map in a scenario where you need to have some sort of indexing method.
    A data key will point to a value established within the Hash Map, and would fit more traditionally in enhanced for loops.
    Generally, order would not matter within a hashmap as a key would directly point to the value desired within a hash; this results in  an extremely fast O(1) lookup.
    In this sytem, I would choose a HashMap for lookups, like searching for an author based on title, or a DVD based on ISBN

    On the other hand, BSTs would be better when the data structure points to the actual data instead of an indexing or key/value method.
    BSTs, in my observations, would fit better when the data explicitly needs to be ordered and traversed, then inserted into another data set.
    BSTs, depending on their insertion order, are more reliable for queries of minimum and maximum values, although the cache locality is worse.
    In this system, I used a BST inorder traversal to find all the items within the library and add it to the catalog for sorting and searching.

    
    */


    public static void authorGroup(){
        Map<String, List<Book>> authorGroup = catalog.stream()
        .filter(Book.class::isInstance)
        .map(Book.class::cast)
        .collect(Collectors.groupingBy(
            book -> book.getAuthor().name
        ));
        System.out.println("Grouping report based on Author");
        authorGroup.forEach((name, title) -> System.out.println("Author Name: " + name + " Book Title: " + title));
    }

    public static void checkoutGroup(){
        Map<Integer, List<LibraryItem>> checkoutGroup = catalog.stream()
        .collect(Collectors.groupingBy(LibraryItem::getCheckoutCnt
        ));

        System.out.println("Item report based on # checked out: ");
        checkoutGroup.forEach((title, checkoutCnt) -> System.out.println("Item Title: " + title + " Checkout Count: " + checkoutCnt));
        
    }



    public static void membershipCheck(){
        Set<Patron> membershipCheck = knownPatrons.stream()
        .filter(Patron::getMembershipStatus)
        .collect(Collectors.toSet());

        System.out.println("Known Premium Subscribers to the Capstone Newsletter: ");
        membershipCheck.forEach(patron -> System.out.println("Member Name: " + patron.getName()));
    }

    //For the collections and stream reporting, I would choose Maps in a scenario that needs a Key and a Value with O(1) lookup time.
    //Sets are better for single values that have a large amount of additions and deletions, especially for a membership reporting system like I established here.
    //Maps are better for lookup, Sets are better for changes.



    static BST<LibraryItem> indexUno = new BST<>();

    static MyHashMap<Integer, LibraryItem> indexDos = new MyHashMap<>();

    static ArrayList<Patron> knownPatrons = new ArrayList<>();

    public void loadIndexUno(){
        try (BufferedReader br = new BufferedReader(new FileReader("library.txt"))){
            while(br.readLine() != null){
                String check = br.readLine();
                if(check.equals("Book")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCount = Integer.parseInt(br.readLine().trim());
                    boolean hardCover = Boolean.parseBoolean(br.readLine().trim());
                    String name = br.readLine();
                    int birth = Integer.parseInt(br.readLine().trim());

                    Book bookAdd = new Book(title, isbn, year, checkoutCount, hardCover, name, birth);

                    indexUno.insert(bookAdd);
                }else if(check.equals("DVD")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCnt = Integer.parseInt(br.readLine().trim());
                    String type = br.readLine();
                    String publisher = br.readLine();

                    DVD dvdAdd = new DVD(title, isbn, year, checkoutCnt, type, publisher);

                    indexUno.insert(dvdAdd);

                }else if(check.equals("AudioBook")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCnt = Integer.parseInt(br.readLine().trim());
                    int lengthMinutes = Integer.parseInt(br.readLine().trim());
                    String speaker = br.readLine();

                    AudioBook audioAdd = new AudioBook(title, isbn, year, checkoutCnt, lengthMinutes, speaker);
                    indexUno.insert(audioAdd);
                }
            }
        }catch(IOException e){
            System.out.println("An IO error occureed: " + e.getMessage());
        }
    }

    public void loadIndexDos(){
        int loaded = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("library.txt"))){
            int count = 1;
            while(br.readLine() != null){
                String check = br.readLine();
                if(check.equals("Book")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCount = Integer.parseInt(br.readLine().trim());
                    boolean hardCover = Boolean.parseBoolean(br.readLine().trim());
                    String name = br.readLine();
                    int birth = Integer.parseInt(br.readLine().trim());

                    Book bookAdd = new Book(title, isbn, year, checkoutCount, hardCover, name, birth);

                    indexDos.put(count, bookAdd);
                }else if(check.equals("DVD")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCnt = Integer.parseInt(br.readLine().trim());
                    String type = br.readLine();
                    String publisher = br.readLine();

                    DVD dvdAdd = new DVD(title, isbn, year, checkoutCnt, type, publisher);

                    indexDos.put(count, dvdAdd);

                }else if(check.equals("AudioBook")){
                    String title = br.readLine();
                    String isbn = br.readLine();
                    int year = Integer.parseInt(br.readLine().trim());
                    int checkoutCnt = Integer.parseInt(br.readLine().trim());
                    int lengthMinutes = Integer.parseInt(br.readLine().trim());
                    String speaker = br.readLine();

                    AudioBook audioAdd = new AudioBook(title, isbn, year, checkoutCnt, lengthMinutes, speaker);
                    indexDos.put(count, audioAdd);
                }
                count++;
                loaded++;
            }
        }catch(IOException e){
            System.out.println("An IO error occured: " + e.getMessage());
        }finally{
            System.out.println("Items Loaded: " + loaded);
        }
    }

    public void loadPatrons(){
        int loaded = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("patrons.txt"))){
            while(br.readLine() != null){
                String name = br.readLine();
                int age = Integer.parseInt(br.readLine().trim());
                int cardId = Integer.parseInt(br.readLine().trim());
                boolean ismember = Boolean.parseBoolean(br.readLine().trim());

                Patron patron = new Patron(name, age, cardId, ismember);
                knownPatrons.add(patron);
                loaded++;
            }
        }catch(IOException e){

        }finally{
            System.out.println("Patrons loaded into index: " + loaded);
        }
    }


    public static void main(String[] args) {
        PriorityQueue<LibraryItem> ProcessingQueue = new PriorityQueue<>(Comparator.comparingInt(LibraryItem::getLoanPeriodDays));

        Capstone_Braithwaite library = new Capstone_Braithwaite();

        try {
            library.loadIndexUno();
            catalog.addAll(indexUno.inorder());
            library.loadIndexDos();
        } catch (InvalidISBNException e) {
            System.out.println("Isbn was invalid and could not be added to the sorting catalog " + e.getMessage());
        }
            
        
        
    }
}


//Credit:
// https://www.geeksforgeeks.org/dsa/binary-search/
