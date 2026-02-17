package adt;
import java.util.Map;
import exceptions.MyException;

public interface MyIHeap<V> {
    int allocate(V value);
    void update(int address, V value) throws MyException;
    V get(int address) throws MyException;
    boolean containsKey(int address);
    Map<Integer, V> getContent();
    void setContent(Map<Integer, V> content);
}