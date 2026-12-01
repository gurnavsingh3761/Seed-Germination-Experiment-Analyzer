import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ReportGenerator {

    public static void exportCSV(ArrayList<Experiment> experiments) {
        try {
            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("germination_report.csv"));

            writer.write("Experiment ID,Seed Variety,Sample Size,Batch,"
                    + "Temperature,Light Condition,Germinated,Percentage");
            writer.newLine();

            for (Experiment e : experiments) {
                writer.write(e.getExperimentId() + ","
                        + e.getSeedVariety() + ","
                        + e.getSampleSize() + ","
                        + e.getBatch() + ","
                        + e.getTemperature() + ","
                        + e.getLightCondition() + ","
                        + e.getTotalGerminated() + ","
                        + String.format("%.2f", e.getGerminationPercentage()));
                writer.newLine();
            }

            writer.close();
            System.out.println("CSV report created successfully.");
        } catch (IOException e) {
            System.out.println("Error creating CSV report.");
        }
    }
}
