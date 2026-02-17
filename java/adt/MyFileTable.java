package adt;

import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;
import exceptions.MyException;
import values.StringValue;

public class MyFileTable implements MyIFileTable {
    private final Map<StringValue, BufferedReader> table;

    public MyFileTable(){ table = new HashMap<>(); }

    @Override
    public void put(StringValue key, BufferedReader reader) throws MyException {
        if(table.containsKey(key)) throw new MyException("File already opened: " + key.getVal());
        table.put(key, reader);
    }

    @Override
    public BufferedReader lookup(StringValue key) throws MyException {
        if(!table.containsKey(key)) throw new MyException("File not opened: " + key.getVal());
        return table.get(key);
    }

    @Override
    public boolean isDefined(StringValue key){ return table.containsKey(key); }

    @Override
    public void remove(StringValue key) throws MyException {
        if(!table.containsKey(key)) throw new MyException("File not opened: " + key.getVal());
        table.remove(key);
    }

    @Override
    public Map<StringValue, BufferedReader> getContent(){ return table; }

    @Override
    public String toString(){ return table.keySet().toString(); }
}
