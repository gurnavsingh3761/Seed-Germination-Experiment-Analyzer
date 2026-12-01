import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GerminationAnalyzer {

    public static void showResults(ArrayList<Experiment> experiments) {
        if (experiments.isEmpty()) {
            System.out.println("No experiments available.");
            return;
        }

        for (Experiment e : experiments) {
            System.out.println(e.getExperimentId() + " | "
                    + e.getSeedVariety() + " | "
                    + e.getTotalGerminated() + "/" + e.getSampleSize()
                    + " | " + String.format("%.2f",
                    e.getGerminationPercentage()) + "%");
        }
    }

    public static void rankExperiments(ArrayList<Experiment> experiments) {
        ArrayList<Experiment> ranked = new ArrayList<>(experiments);

        ranked.sort(Comparator.comparingDouble(
                Experiment::getGerminationPercentage).reversed());

        System.out.println("\nExperiments ranked by germination percentage:");

        int rank = 1;
        for (Experiment e : ranked) {
            System.out.println(rank + ". " + e.getExperimentId()
                    + " - " + e.getSeedVariety() + " - "
                    + String.format("%.2f", e.getGerminationPercentage()) + "%");
            rank++;
        }
    }

    public static void filterByVariety(ArrayList<Experiment> experiments,
                                       String variety) {
        List<Experiment> result = experiments.stream()
                .filter(e -> e.getSeedVariety().equalsIgnoreCase(variety))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("No experiment found for this variety.");
            return;
        }

        result.forEach(e -> System.out.println(e.getExperimentId()
                + " - " + e.getGerminationPercentage() + "%"));

        double average = result.stream()
                .mapToDouble(Experiment::getGerminationPercentage)
                .average()
                .orElse(0.0);

        System.out.printf("Average germination: %.2f%%%n", average);
    }
}
