package expressions;

import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;
import types.IntType;
import types.BoolType;
import types.Type;
import values.BoolValue;
import values.IntValue;
import values.Value;

public class RelationalExp implements Exp {
    private final Exp e1, e2;
    private final String op;
    public RelationalExp(String op, Exp left, Exp right){
        this.op = op; this.e1 = left; this.e2 = right;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap<Value> heap) throws MyException {
        Value v1 = e1.eval(tbl, heap);
        if(!v1.getType().equals(new IntType())) throw new MyException("First operand is not an integer");
        Value v2 = e2.eval(tbl, heap);
        if(!v2.getType().equals(new IntType())) throw new MyException("Second operand is not an integer");
        int n1 = ((IntValue)v1).getVal();
        int n2 = ((IntValue)v2).getVal();

        switch (op) {
            case "<": return new BoolValue(n1 < n2);
            case "<=": return new BoolValue(n1 <= n2);
            case "==": return new BoolValue(n1 == n2);
            case "!=": return new BoolValue(n1 != n2);
            case ">": return new BoolValue(n1 > n2);
            case ">=": return new BoolValue(n1 >= n2);
            default: throw new MyException("Unknown relational operator: " + op);
        }
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ1, typ2;
        typ1 = e1.typecheck(typeEnv);
        typ2 = e2.typecheck(typeEnv);
        if (typ1.equals(new IntType())) {
            if (typ2.equals(new IntType())) {
                return new BoolType();
            } else throw new MyException("RelationalExp: second operand is not an integer");
        } else throw new MyException("RelationalExp: first operand is not an integer");
    }

    @Override public String toString(){ return "(" + e1 + " " + op + " " + e2 + ")"; }
}