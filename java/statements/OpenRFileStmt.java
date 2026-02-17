package statements;
import adt.MyIFileTable;
import adt.MyIDictionary;
import exceptions.MyException;
import adt.PrgState;
import expressions.Exp;
import values.Value;
import values.StringValue;
import types.Type;
import types.StringType;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class OpenRFileStmt implements IStmt {
    private final Exp exp;
    public OpenRFileStmt(Exp e){ this.exp = e; }
    @Override
    public PrgState execute(PrgState state) throws MyException {
        Value v = exp.eval(state.getSymTable(), state.getHeap());
        if(!v.getType().equals(new types.StringType())) throw new MyException("openRFile: expression is not a string");
        StringValue sv = (StringValue)v;
        MyIFileTable ft = state.getFileTable();
        if(ft.isDefined(sv)) throw new MyException("openRFile: file already opened: " + sv.getVal());
        try {
            BufferedReader br = new BufferedReader(new FileReader(sv.getVal()));
            ft.put(sv, br);
        } catch (FileNotFoundException e) { throw new MyException("openRFile: file not found: " + sv.getVal()); }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new StringType()))
            return typeEnv;
        else
            throw new MyException("OpenRFile: expression is not a string");
    }

    @Override public String toString(){ return "openRFile(" + exp + ")"; }
}