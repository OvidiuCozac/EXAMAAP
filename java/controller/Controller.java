package controller;

import repo.IRepo;
import adt.PrgState;
import exceptions.MyException;
import values.Value;
import values.RefValue;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller {
    private IRepo repo;
    private ExecutorService executor;

    public Controller(IRepo repo) {
        this.repo = repo;
    }

    public IRepo getRepo() {
        return repo;
    }

    // ==========================================================
    // 1. oneStep() -> USED BY GUI (Step-by-Step Execution)
    // ==========================================================
    // ==========================================================
    // 1. oneStep() -> USED BY GUI (Step-by-Step Execution)
    // ==========================================================
    public void oneStep() throws MyException {
        executor = Executors.newFixedThreadPool(2);
        List<PrgState> prgList = removeCompletedPrg(repo.getPrgList());

        if (prgList.size() > 0) {
            // Garbage Collection
            prgList.get(0).getHeap().setContent(
                    safeGarbageCollector(
                            getAddrFromSymTable(prgList.stream().flatMap(p -> p.getSymTable().getContent().values().stream()).collect(Collectors.toList())),
                            getAddrFromHeap(prgList.get(0).getHeap().getContent().values()),
                            prgList.get(0).getHeap().getContent()
                    )
            );

            // Execute ONE step for all threads
            oneStepForAllPrg(prgList);

            // --- DELETE or COMMENT OUT this line ---
            // prgList = removeCompletedPrg(repo.getPrgList());
            // ---------------------------------------
            // Explanation: We intentionally keep the finished threads in the list
            // for this specific step so the GUI can 'see' the final output (e.g. print(20)).
            // The NEXT time oneStep() is called, the clean-up at the top of this method
            // will remove them.
        }

        executor.shutdownNow();
        repo.setPrgList(prgList);
    }

    // ==========================================================
    // 2. allSteps() -> USED BY RUNEXAMPLE (Text Menu)
    // ==========================================================
    public void allSteps() throws MyException {
        executor = Executors.newFixedThreadPool(2);
        List<PrgState> prgList = removeCompletedPrg(repo.getPrgList());

        while (prgList.size() > 0) {
            // Garbage Collection
            prgList.get(0).getHeap().setContent(
                    safeGarbageCollector(
                            getAddrFromSymTable(prgList.stream().flatMap(p -> p.getSymTable().getContent().values().stream()).collect(Collectors.toList())),
                            getAddrFromHeap(prgList.get(0).getHeap().getContent().values()),
                            prgList.get(0).getHeap().getContent()
                    )
            );

            // Execute ONE step
            oneStepForAllPrg(prgList);

            // Remove finished threads
            prgList = removeCompletedPrg(repo.getPrgList());
        }

        executor.shutdownNow();
        repo.setPrgList(prgList);
    }

    // ==========================================================
    // Helper Methods
    // ==========================================================

    private void oneStepForAllPrg(List<PrgState> prgList) throws MyException {
        // Log before execution
        prgList.forEach(prg -> {
            try { repo.logPrgStateExec(prg); } catch (MyException e) { System.out.println(e.getMessage()); }
        });

        // Prepare threads
        List<Callable<PrgState>> callList = prgList.stream()
                .map((PrgState p) -> (Callable<PrgState>) (p::oneStep))
                .collect(Collectors.toList());

        try {
            // Start threads and collect new threads (from fork)
            List<PrgState> newPrgList = executor.invokeAll(callList).stream()
                    .map(future -> {
                        try { return future.get(); } catch (ExecutionException | InterruptedException e) { return null; }
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            // Add new threads to the list
            prgList.addAll(newPrgList);

            // Log after execution
            prgList.forEach(prg -> {
                try { repo.logPrgStateExec(prg); } catch (MyException e) { System.out.println(e.getMessage()); }
            });

            repo.setPrgList(prgList);

        } catch (InterruptedException e) {
            throw new MyException(e.getMessage());
        }
    }

    private List<PrgState> removeCompletedPrg(List<PrgState> inPrgList) {
        return inPrgList.stream().filter(PrgState::isNotCompleted).collect(Collectors.toList());
    }

    private Map<Integer, Value> safeGarbageCollector(List<Integer> symTableAddr, List<Integer> heapAddr, Map<Integer, Value> heap) {
        return heap.entrySet().stream()
                .filter(e -> symTableAddr.contains(e.getKey()) || heapAddr.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private List<Integer> getAddrFromSymTable(Collection<Value> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddr())
                .collect(Collectors.toList());
    }

    private List<Integer> getAddrFromHeap(Collection<Value> heapValues) {
        return heapValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddr())
                .collect(Collectors.toList());
    }
}