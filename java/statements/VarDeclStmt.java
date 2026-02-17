package statements;
import adt.MyIDictionary;
import adt.PrgState;
import types.Type;
import values.Value;
import exceptions.MyException;

public class VarDeclStmt implements IStmt {
    private final String name;
    private final Type typ;
    public VarDeclStmt(String name, Type typ){ this.name = name; this.typ = typ; }
    @Override public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        if(symTbl.isDefined(name)) throw new MyException("variable is already declared: " + name);
        symTbl.put(name, typ.defaultValue());
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        typeEnv.put(name, typ);
        return typeEnv;
    }

    @Override public String toString(){ return typ + " " + name; }
}