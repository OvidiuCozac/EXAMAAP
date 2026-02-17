package expressions;

import values.Value;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;
import types.Type;

public interface Exp {
    Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException;
    Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException;
    String toString();
}