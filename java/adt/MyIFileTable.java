package adt;

import java.io.BufferedReader;
import java.util.Map;
import exceptions.MyException;
import values.StringValue;

public interface MyIFileTable {
    void put(StringValue key, BufferedReader reader) throws MyException;
    BufferedReader lookup(StringValue key) throws MyException;
    boolean isDefined(StringValue key);
    void remove(StringValue key) throws MyException;
    Map<StringValue, BufferedReader> getContent();
    String toString();
}
