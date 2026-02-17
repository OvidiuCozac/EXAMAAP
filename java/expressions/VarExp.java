package expressions;

import values.Value;
import types.Type;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;

public class VarExp implements Exp {
    private final String id;
    public VarExp(String id){ this.id = id; }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException {
        try {
            return tbl.lookup(id);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        try {
            return typeEnv.lookup(id);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override public String toString(){ return id; }
}