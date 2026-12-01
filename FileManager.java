import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "experiments.txt";

    public static void saveExperiments(ExperimentManager manager) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Experiment e : manager.getExperiments()) {
                writer.write(e.getExperimentId() + "|" + e.getSeedVariety() + "|"
                        + e.getSampleSize() + "|" + e.getBatch() + "|"
                        + e.getTemperature() + "|" + e.getLightCondition() + "|");

                for (Observation o : e.getObservations()) {
                    writer.write(o.getDay() + ":" + o.getGerminatedCount() + ";");
                }

                writer.newLine();
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving experiment data.");
        }
    }

    public static void loadExperiments(ExperimentManager manager) {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length < 7) {
                    continue;
                }

                Experiment e = new Experiment(data[0], data[1],
                        Integer.parseInt(data[2]), data[3],
                        Double.parseDouble(data[4]), data[5]);

                if (!data[6].isEmpty()) {
                    String[] observationData = data[6].split(";");

                    for (String item : observationData) {
                        if (!item.isEmpty()) {
                            String[] values = item.split(":");
                            int day = Integer.parseInt(values[0]);
                            int count = Integer.parseInt(values[1]);
                            e.addObservation(new Observation(day, count));
                        }
                    }
                }

                manager.addLoadedExperiment(e);
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("Error loading saved data.");
        }
    }
}
