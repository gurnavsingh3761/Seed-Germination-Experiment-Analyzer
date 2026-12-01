import java.util.ArrayList;

public class Experiment {
    private String experimentId;
    private String seedVariety;
    private int sampleSize;
    private String batch;
    private double temperature;
    private String lightCondition;
    private ArrayList<Observation> observations;

    public Experiment(String experimentId, String seedVariety, int sampleSize,
                      String batch, double temperature, String lightCondition) {
        this.experimentId = experimentId;
        this.seedVariety = seedVariety;
        this.sampleSize = sampleSize;
        this.batch = batch;
        this.temperature = temperature;
        this.lightCondition = lightCondition;
        observations = new ArrayList<>();
    }

    public String getExperimentId() {
        return experimentId;
    }

    public String getSeedVariety() {
        return seedVariety;
    }

    public int getSampleSize() {
        return sampleSize;
    }

    public String getBatch() {
        return batch;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getLightCondition() {
        return lightCondition;
    }

    public ArrayList<Observation> getObservations() {
        return observations;
    }

    public void addObservation(Observation observation) {
        observations.add(observation);
    }

    public int getTotalGerminated() {
        int total = 0;

        for (Observation o : observations) {
            total = total + o.getGerminatedCount();
        }

        return total;
    }

    public double getGerminationPercentage() {
        return (getTotalGerminated() * 100.0) / sampleSize;
    }
}
