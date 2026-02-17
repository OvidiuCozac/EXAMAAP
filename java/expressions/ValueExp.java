package expressions;
import values.Value;
import types.Type;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;

public class ValueExp implements Exp {
    private final Value val;
    public ValueExp(Value v){ val = v; }
    @Override public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) { return val; }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        return val.getType();
    }

    @Override public String toString(){ return val.toString(); }
}