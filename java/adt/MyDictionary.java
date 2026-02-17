package adt;
import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K,V> implements MyIDictionary<K,V> {
    private final Map<K,V> map;

    public MyDictionary(){ map = new HashMap<>(); }

    @Override public void put(K key, V val){ map.put(key, val); }

    @Override public V lookup(K key) throws Exception {
        if(!map.containsKey(key)) throw new Exception("variable " + key + " is not defined");
        return map.get(key);
    }

    @Override public boolean isDefined(K key){ return map.containsKey(key); }

    @Override public void update(K key, V val) throws Exception {
        if(!map.containsKey(key)) throw new Exception("variable " + key + " is not defined");
        map.put(key, val);
    }

    @Override public Map<K,V> getContent(){ return map; }

    @Override
    public MyIDictionary<K, V> clone() {
        MyIDictionary<K, V> copy = new MyDictionary<>();
        for(K key : map.keySet())
            copy.put(key, map.get(key));
        return copy;
    }

    @Override public String toString(){ return map.toString(); }
}