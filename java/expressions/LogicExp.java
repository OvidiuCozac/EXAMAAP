package expressions;

import values.Value;
import values.BoolValue;
import types.BoolType;
import types.Type;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;

public class LogicExp implements Exp {
    private final Exp e1, e2;
    private final String op;
    public LogicExp(String op, Exp left, Exp right){ this.op = op; this.e1 = left; this.e2 = right; }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException {
        Value v1 = e1.eval(tbl, heap);
        if(!v1.getType().equals(new BoolType())) throw new MyException("Operand1 is not a boolean");
        Value v2 = e2.eval(tbl, heap);
        if(!v2.getType().equals(new BoolType())) throw new MyException("Operand2 is not a boolean");

        boolean b1 = ((BoolValue)v1).getVal();
        boolean b2 = ((BoolValue)v2).getVal();

        if(op.equals("and")) return new BoolValue(b1 && b2);
        if(op.equals("or")) return new BoolValue(b1 || b2);
        throw new MyException("Unknown logic operator");
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ1, typ2;
        typ1 = e1.typecheck(typeEnv);
        typ2 = e2.typecheck(typeEnv);
        if (typ1.equals(new BoolType())) {
            if (typ2.equals(new BoolType())) {
                return new BoolType();
            } else throw new MyException("LogicExp: second operand is not a boolean");
        } else throw new MyException("LogicExp: first operand is not a boolean");
    }

    @Override public String toString(){ return "(" + e1 + " " + op + " " + e2 + ")"; }
}