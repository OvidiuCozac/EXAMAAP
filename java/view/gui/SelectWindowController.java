package view.gui;

import controller.Controller;
import exceptions.MyException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import adt.*;
import statements.*;
import types.*;
import values.*;
import expressions.*;
import repo.Repository;
// import view.RunExample; // Not needed if we use PrgState directly

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SelectWindowController {
    @FXML private ListView<IStmt> programListView;
    @FXML private Button runButton;

    @FXML
    public void initialize() throws MyException {
        programListView.setItems(FXCollections.observableArrayList(getExamples()));
    }

    @FXML
    private void handleRun() {
        IStmt selectedStmt = programListView.getSelectionModel().getSelectedItem();
        if (selectedStmt == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a program!").showAndWait();
            return;
        }

        try {
            // 1. Mandatory TypeChecking
            selectedStmt.typecheck(new MyDictionary<>());

            // 2. Create PrgState and Controller
            PrgState initialPrg = new PrgState(
                    new MyStack<>(),
                    new MyDictionary<>(),
                    new MyList<>(),
                    new MyFileTable(),
                    new MyHeap<>(),
                    selectedStmt
            );

            // Note: Ensure your Repository constructor matches this.
            // If it requires a file path, valid syntax is new Repository(initialPrg, "log.txt");
            Repository repo = new Repository(initialPrg, "gui_log.txt");
            Controller controller = new Controller(repo);

            // 3. Load Main Window
            // IMPORTANT: The path must match where your FXML file is located in 'resources'
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/gui/MainWindow.fxml"));
            Parent root = loader.load();

            // 4. Pass Controller to Main Window
            MainWindowController mainCtrl = loader.getController();
            mainCtrl.setController(controller);

            Stage stage = new Stage();
            stage.setTitle("Interpreter Execution");
            stage.setScene(new Scene(root, 1000, 700));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private List<IStmt> getExamples() throws MyException {
        List<IStmt> examples = new ArrayList<>();

        // Logic:
// int v; v=20;
// int x; x=2;
// while( (v > 10) and ( (v != 15) or (v == 20) ) ) {
//    print(v);
//    v = (v - (2 * 1)) + (4 / 2); // arithmetic mix
//    if (v <= 18) x = x + 1;      // relational <=
//    if (v < 15) x = x * 2;       // relational <
// }
// print(x);

        IStmt program = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("x", new IntType()),
                                new CompStmt(
                                        new AssignStmt("x", new ValueExp(new IntValue(2))),
                                        new CompStmt(
                                                new WhileStmt(
                                                        new LogicExp("and",
                                                                new RelationalExp(">", new VarExp("v"), new ValueExp(new IntValue(10))),
                                                                new LogicExp("or",
                                                                        new RelationalExp("!=", new VarExp("v"), new ValueExp(new IntValue(15))),
                                                                        new RelationalExp("==", new VarExp("v"), new ValueExp(new IntValue(20)))
                                                                )
                                                        ),
                                                        new CompStmt(
                                                                new PrintStmt(new VarExp("v")),
                                                                new CompStmt(
                                                                        new AssignStmt("v",
                                                                                new ArithExp('+',
                                                                                        new ArithExp('-',
                                                                                                new VarExp("v"),
                                                                                                new ArithExp('*', new ValueExp(new IntValue(2)), new ValueExp(new IntValue(1)))
                                                                                        ),
                                                                                        new ArithExp('/', new ValueExp(new IntValue(4)), new ValueExp(new IntValue(2)))
                                                                                )
                                                                        ),
                                                                        new CompStmt(
                                                                                new IfStmt(
                                                                                        new RelationalExp("<=", new VarExp("v"), new ValueExp(new IntValue(18))),
                                                                                        new AssignStmt("x", new ArithExp('+', new VarExp("x"), new ValueExp(new IntValue(1)))),
                                                                                        new NopStmt()
                                                                                ),
                                                                                new IfStmt(
                                                                                        new RelationalExp(">=", new VarExp("v"), new ValueExp(new IntValue(11))),
                                                                                        new AssignStmt("v", new ArithExp('-', new VarExp("v"), new ValueExp(new IntValue(1)))),
                                                                                        new NopStmt()
                                                                                )
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new PrintStmt(new VarExp("x"))
                                        )
                                )
                        )
                )
        );

        examples.add(program);

        IStmt forEx = new CompStmt(
                new VarDeclStmt("a", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("a", new ValueExp(new IntValue(20))),
                        new CompStmt(
                                new ForStmt(
                                        "v",
                                        new ValueExp(new IntValue(1)),
                                        new ValueExp(new IntValue(14)),
                                        new ArithExp('+', new VarExp("v"), new ValueExp(new IntValue(1))),
                                        new ForkStmt(
                                                new CompStmt(
                                                        new PrintStmt(new VarExp("v")),
                                                        new AssignStmt("v", new ArithExp('*', new VarExp("v"), new ReadHeapExp(new VarExp("a"))))
                                                )
                                        )
                                ),
                                new PrintStmt(new ReadHeapExp(new VarExp("a")))
                        )
                )
        );

        examples.add(forEx);
        return examples;
    }
}