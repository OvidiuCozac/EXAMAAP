package adt;
import java.util.HashMap;
import java.util.Map;
import exceptions.MyException;

public class MyHeap<V> implements MyIHeap<V> {
    private Map<Integer, V> map;
    private int freeLocation;

    public MyHeap() {
        this.map = new HashMap<>();
        this.freeLocation = 1;
    }

    @Override
    public int allocate(V value) {
        map.put(freeLocation, value);
        int allocated = freeLocation;
        freeLocation++;
        return allocated;
    }

    @Override
    public V get(int address) throws MyException {
        if (!map.containsKey(address)) throw new MyException("Heap address " + address + " not found");
        return map.get(address);
    }

    @Override
    public void update(int address, V value) throws MyException {
        if (!map.containsKey(address)) throw new MyException("Heap address " + address + " not found");
        map.put(address, value);
    }

    @Override
    public boolean containsKey(int address) { return map.containsKey(address); }

    @Override
    public Map<Integer, V> getContent() { return map; }

    @Override
    public void setContent(Map<Integer, V> content) { this.map = content; }

    @Override
    public String toString() { return map.toString(); }
}