package view.gui;

import controller.Controller;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import adt.*;
import values.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainWindowController {

    // FXML Elements matching your .fxml file
    @FXML private TextField numberOfPrgStatesTextField;
    @FXML private TableView<Map.Entry<Integer, Value>> heapTableView;
    @FXML private TableColumn<Map.Entry<Integer, Value>, Integer> addressColumn;
    @FXML private TableColumn<Map.Entry<Integer, Value>, String> valueColumn;
    @FXML private ListView<String> outListView;
    @FXML private ListView<String> fileTableListView;
    @FXML private ListView<Integer> prgStateListListView;
    @FXML private TableView<Map.Entry<String, Value>> symbolTableView;
    @FXML private TableColumn<Map.Entry<String, Value>, String> variableNameColumn;
    @FXML private TableColumn<Map.Entry<String, Value>, String> variableValueColumn;
    @FXML private ListView<String> exeStackListView;
    @FXML private Button runOneStepButton;

    private Controller controller;

    @FXML
    public void initialize() {
        // Initialize Heap Table Columns
        addressColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getKey()).asObject());
        valueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));

        // Initialize Symbol Table Columns
        variableNameColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getKey()));
        variableValueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));

        // Ensure only one item can be selected in the list
        prgStateListListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }

    public void setController(Controller controller) {
        this.controller = controller;
        populate(); // Initial population of the view
    }

    // THIS IS THE METHOD THAT WAS MISSING
    @FXML
    private void populate() {
        if (controller == null) return;

        // 1. Populate Heap (common for all states)
        if (!controller.getRepo().getPrgList().isEmpty()) {
            MyIHeap heap = controller.getRepo().getPrgList().get(0).getHeap();
            List<Map.Entry<Integer, Value>> heapTableList = new ArrayList<>(heap.getContent().entrySet());
            heapTableView.setItems(FXCollections.observableArrayList(heapTableList));
        }

        // 2. Populate Out (common for all states)
        if (!controller.getRepo().getPrgList().isEmpty()) {
            MyIList<Value> outList = controller.getRepo().getPrgList().get(0).getOut();
            outListView.setItems(FXCollections.observableArrayList(outList.getList().stream()
                    .map(Object::toString)
                    .collect(Collectors.toList())));
        }

        // 3. Populate File Table (common for all states)
        if (!controller.getRepo().getPrgList().isEmpty()) {
            MyIFileTable fileTable = controller.getRepo().getPrgList().get(0).getFileTable();
            fileTableListView.setItems(FXCollections.observableArrayList(fileTable.getContent().keySet().stream()
                    .map(Object::toString)
                    .collect(Collectors.toList())));
        }

        // 4. Populate Program State Identifiers
        List<PrgState> prgStates = controller.getRepo().getPrgList();
        List<Integer> idList = prgStates.stream().map(PrgState::getId).collect(Collectors.toList());
        prgStateListListView.setItems(FXCollections.observableArrayList(idList));

        // Update number of program states
        numberOfPrgStatesTextField.setText(String.valueOf(prgStates.size()));

        // 5 & 6. Populate Symbol Table and Execution Stack (Specific to selected thread)
        updateSelectedPrgStateDetails();
    }

    // Helper to update parts of UI that depend on which thread (PrgState) is selected
    private void updateSelectedPrgStateDetails() {
        PrgState currentPrgState = getCurrentPrgState();
        if (currentPrgState != null) {
            // Symbol Table
            List<Map.Entry<String, Value>> symbolList = new ArrayList<>(currentPrgState.getSymTable().getContent().entrySet());
            symbolTableView.setItems(FXCollections.observableArrayList(symbolList));

            // Execution Stack
            List<String> stackList = currentPrgState.getStk().getReverse(); // Assuming getReverse() exists, otherwise create a list
            exeStackListView.setItems(FXCollections.observableArrayList(stackList));
        } else {
            // Clear if nothing selected or program finished
            symbolTableView.getItems().clear();
            exeStackListView.getItems().clear();
        }
    }

    private PrgState getCurrentPrgState() {
        if (controller.getRepo().getPrgList().isEmpty())
            return null;

        Integer selectedId = prgStateListListView.getSelectionModel().getSelectedItem();
        if (selectedId == null) {
            // If nothing selected, try to select the first one by default
            return controller.getRepo().getPrgList().get(0);
        }

        for (PrgState state : controller.getRepo().getPrgList()) {
            if (state.getId() == selectedId)
                return state;
        }
        return null;
    }

    @FXML
    private void handleRunOneStep() {
        if (controller == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "No program selected!", ButtonType.OK);
            alert.showAndWait();
            return;
        }

        if (controller.getRepo().getPrgList().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Program is finished!", ButtonType.OK);
            alert.showAndWait();
            return;
        }

        try {
            // Execute one step for all threads
            controller.oneStep();
            // Update the UI after execution
            populate();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alert.showAndWait();
        }
    }
}