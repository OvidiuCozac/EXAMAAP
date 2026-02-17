package adt;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MyStack<T> implements MyIStack<T> {
    private final Stack<T> stack;

    public MyStack(){
        stack = new Stack<>();
    }

    @Override
    public T pop() throws Exception {
        if(stack.isEmpty()) throw new Exception("Stack is empty");
        return stack.pop();
    }

    @Override
    public void push(T v){
        stack.push(v);
    }

    @Override
    public boolean isEmpty(){
        return stack.isEmpty();
    }

    @Override
    public List<T> getReversedList() {
        List<T> list = new ArrayList<>(stack);
        Collections.reverse(list);
        return list;
    }

    @Override
    public String toString(){
        return stack.toString();
    }

    @Override
    public List<String> getReverse() {
        return List.of();
    }
}