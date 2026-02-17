package adt;
import java.util.Map;

public interface MyIDictionary<K,V> {
    void put(K key, V val);
    V lookup(K key) throws Exception;
    boolean isDefined(K key);
    void update(K key, V val) throws Exception;
    Map<K,V> getContent();
    MyIDictionary<K, V> clone();
    String toString();
}