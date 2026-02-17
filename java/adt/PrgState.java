package adt;

import statements.IStmt;
import values.Value;
import exceptions.MyException;

public class PrgState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, Value> symTable;
    private final MyIList<Value> out;
    private final MyIFileTable fileTable;
    private final MyIHeap<Value> heap;
    private final IStmt originalProgram;
    private final int id;
    private static int lastId = 0;

    public PrgState(MyIStack<IStmt> stk, MyIDictionary<String, Value> symtbl, MyIList<Value> out, MyIFileTable fileTable, MyIHeap<Value> heap, IStmt prg) {
        this.exeStack = stk;
        this.symTable = symtbl;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.originalProgram = prg;
        this.id = getNewId();
        stk.push(prg);
    }

    // Constructor for Fork (does not push originalProgram again if not needed, or handled by caller)
    // The previous constructor pushes 'prg' to stack. For fork, the stack is passed in ready.
    // We can overload or use the same one. Standard practice: pass the stack with the stmt already pushed or push it.
    // In this implementation, we stick to the existing constructor pattern.

    private synchronized static int getNewId() {
        lastId++;
        return lastId;
    }

    public int getId() { return id; }
    public MyIStack<IStmt> getStk(){ return exeStack; }
    public MyIDictionary<String, Value> getSymTable(){ return symTable; }
    public MyIList<Value> getOut(){ return out; }
    public MyIFileTable getFileTable(){ return fileTable; }
    public MyIHeap<Value> getHeap(){ return heap; }
    public IStmt getOriginalProgram(){ return originalProgram; }

    public boolean isNotCompleted() {
        return !exeStack.isEmpty();
    }

    public PrgState oneStep() throws MyException {
        if(exeStack.isEmpty()) throw new MyException("prgstate stack is empty");
        try {
            IStmt crtStmt = exeStack.pop();
            return crtStmt.execute(this);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override public String toString() {
        return "Id: " + id + "\nExeStack: " + exeStack + "\nSymTable: " + symTable + "\nOut: " + out + "\nFileTable: " + fileTable + "\nHeap: " + heap + "\n";
    }
}