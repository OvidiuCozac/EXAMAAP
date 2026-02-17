package expressions;
import values.Value;
import values.RefValue;
import types.Type;
import types.RefType;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;

public class ReadHeapExp implements Exp {
    private final Exp exp;
    public ReadHeapExp(Exp e) { this.exp = e; }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException {
        Value v = exp.eval(tbl, heap);
        if (!(v instanceof RefValue)) throw new MyException("ReadHeap argument is not a RefValue");

        int address = ((RefValue)v).getAddr();
        if (!heap.containsKey(address)) throw new MyException("Address " + address + " not defined in heap");

        return heap.get(address);
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ = exp.typecheck(typeEnv);
        if (typ instanceof RefType) {
            RefType reft = (RefType) typ;
            return reft.getInner();
        } else {
            throw new MyException("The rH argument is not a Ref Type");
        }
    }

    @Override public String toString() { return "rH(" + exp + ")"; }
}