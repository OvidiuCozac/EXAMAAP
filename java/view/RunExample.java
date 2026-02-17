package view;
import controller.Controller;
import exceptions.MyException;

public class RunExample extends Command {
    private final Controller ctr;
    public RunExample(String key, String desc, Controller ctr){
        super(key, desc);
        this.ctr = ctr;
    }
    @Override public void execute() {
        try {
            ctr.allSteps();
        } catch (MyException e) {
            System.out.println("Runtime error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}