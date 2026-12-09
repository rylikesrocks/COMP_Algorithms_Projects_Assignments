import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Scanner;

public class Exercise27_01_Braithwaite {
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

        @SuppressWarnings ("unchecked")
        public MyHashMap(){
            this.capacity = 16;
            this.storage = new LinkedList[capacity];
            this.size = 0;

            for(int i = 0; i < capacity; i++){
                storage[i] = new LinkedList<>();
            }
        }

        public int size(){
            return size;
        }

        public int getHashIndex(K key){
            return Math.abs(key.hashCode()) % capacity;
        }

        public void put(K key, V value){
            if(size == capacity){
                return;
            }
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

        public boolean remove(K key){
            if(size == 0){
                return false;
            }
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
    }


    //Demonstration

    public static void main(String[] args) {
        MyHashMap<Integer, String> hashTest = new MyHashMap<>();
        Scanner scanner = new Scanner(System.in);

        try{
        System.out.println("How many values would you like to insert? (Must be greater than or equal to 1)");
        int leng = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i <= leng; i++){
            System.out.println("Enter your next value: ");
            String insert = scanner.nextLine();

            hashTest.put(i, insert);
            System.out.println("Read into HashTable: " + hashTest.get(i));
        }

        scanner.close();
        }catch(InputMismatchException e){
            System.out.println("Wrong input, must be a type of integer greater than or equal to 1!");
        }

        //Sample values

        //hashTest.put(1, "Arthur Morgan");
        //hashTest.put(2, "Dutch Van der linde");
        //hashTest.put(3, "Micah 'The Rat' Bell");
        //hashTest.put(4, "John Marston");
        //hashTest.put(5, "Sadie Alder");



        System.out.println(hashTest.containsKey(4));

        System.out.println("Size before removal: " + hashTest.size());
        hashTest.remove(3);
        System.out.println("Size after removal: " + hashTest.size());
    }
}
