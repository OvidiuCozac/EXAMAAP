package expressions;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;
import types.BoolType;
import types.Type;
import values.BoolValue;
import values.Value;

public class NotExp implements Exp{
    private final Exp exp;

    public NotExp(Exp exp) {
        this.exp = exp;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException {
        Value val = exp.eval(tbl, heap);
        if(!val.getType().equals(new BoolType())){
            throw new MyException("Not a Bool");
        }
        boolean bVal = ((BoolValue) val).getVal();
        return new BoolValue(!bVal);
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type type =  exp.typecheck(typeEnv);
        if(type.equals(new BoolType())){
            return new BoolType();
        }
        else {
            throw new MyException("Not a Bool");
        }
    }

    @Override
    public String toString(){
        return "!(" + exp.toString() + ")";
    }
}

