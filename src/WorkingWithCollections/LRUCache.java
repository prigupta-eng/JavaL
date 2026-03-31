package WorkingWithCollections;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> extends LinkedHashMap<K,V> {
    private int capacity;

    public LRUCache(int capacity){
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args){
        LRUCache<String, Integer> map = new LRUCache<>(3);

        map.put("Bob", 1);
        map.put("Alex", 2);
        map.put("Alice", 3);
        map.put("Skye", 4);
        for (Map.Entry<String, Integer> student : map.entrySet()) {
            System.out.println("name "+ student.getKey() + " id : "+student.getValue());
        }


    }

}
