import java.util.ArrayList;
import java.util.HashMap;

public class ExperimentManager {
    private ArrayList<Experiment> experiments;
    private HashMap<String, Experiment> experimentMap;

    public ExperimentManager() {
        experiments = new ArrayList<>();
        experimentMap = new HashMap<>();
    }

    public ArrayList<Experiment> getExperiments() {
        return experiments;
    }

    public boolean addExperiment(Experiment e) {
        if (experimentMap.containsKey(e.getExperimentId())) {
            return false;
        }

        experiments.add(e);
        experimentMap.put(e.getExperimentId(), e);
        FileManager.saveExperiments(this);
        return true;
    }

    public void addLoadedExperiment(Experiment e) {
        if (!experimentMap.containsKey(e.getExperimentId())) {
            experiments.add(e);
            experimentMap.put(e.getExperimentId(), e);
        }
    }

    public Experiment searchExperiment(String id) {
        return experimentMap.get(id);
    }

    public void viewAllExperiments() {
        if (experiments.isEmpty()) {
            System.out.println("No experiments found.");
            return;
        }

        for (Experiment e : experiments) {
            System.out.println(e.getExperimentId() + " - "
                    + e.getSeedVariety() + " - "
                    + e.getSampleSize() + " seeds");
        }
    }

    public boolean addObservation(String id, int day, int count) {
        Experiment e = searchExperiment(id);

        if (e == null || day <= 0 || count < 0) {
            return false;
        }

        if (e.getTotalGerminated() + count > e.getSampleSize()) {
            return false;
        }

        for (Observation o : e.getObservations()) {
            if (o.getDay() == day) {
                return false;
            }
        }

        e.addObservation(new Observation(day, count));
        e.getObservations().sort((a, b) -> a.getDay() - b.getDay());
        FileManager.saveExperiments(this);
        return true;
    }
}
