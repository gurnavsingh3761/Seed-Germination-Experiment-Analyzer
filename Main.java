import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExperimentManager manager = new ExperimentManager();

        FileManager.loadExperiments(manager);

        int choice = 0;

        do {
            System.out.println("\n====================================");
            System.out.println(" SEED GERMINATION EXPERIMENT ANALYZER");
            System.out.println("====================================");
            System.out.println("1. Create New Experiment");
            System.out.println("2. View All Experiments");
            System.out.println("3. Search Experiment by ID");
            System.out.println("4. Record Daily Observation");
            System.out.println("5. View Germination Results");
            System.out.println("6. Compare / Rank Experiments");
            System.out.println("7. Export CSV Summary");
            System.out.println("8. Filter by Seed Variety (Streams)");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    System.out.print("Experiment ID: ");
                    String id = sc.nextLine();

                    System.out.print("Seed Variety: ");
                    String variety = sc.nextLine();

                    System.out.print("Sample Size: ");
                    int size = Integer.parseInt(sc.nextLine());

                    System.out.print("Batch: ");
                    String batch = sc.nextLine();

                    System.out.print("Temperature: ");
                    double temperature = Double.parseDouble(sc.nextLine());

                    System.out.print("Light Condition: ");
                    String light = sc.nextLine();

                    if (id.trim().isEmpty() || variety.trim().isEmpty() || size <= 0) {
                        System.out.println("Please enter valid experiment details.");
                    } else {
                        Experiment e = new Experiment(id, variety, size,
                                batch, temperature, light);

                        if (manager.addExperiment(e)) {
                            System.out.println("Experiment created successfully.");
                        } else {
                            System.out.println("Experiment ID already exists.");
                        }
                    }
                    break;

                case 2:
                    manager.viewAllExperiments();
                    break;

                case 3:
                    System.out.print("Enter Experiment ID: ");
                    Experiment found = manager.searchExperiment(sc.nextLine());

                    if (found == null) {
                        System.out.println("Experiment not found.");
                    } else {
                        System.out.println("ID: " + found.getExperimentId());
                        System.out.println("Variety: " + found.getSeedVariety());
                        System.out.println("Sample Size: " + found.getSampleSize());
                        System.out.println("Batch: " + found.getBatch());
                        System.out.println("Germinated: " + found.getTotalGerminated());
                        System.out.printf("Percentage: %.2f%%%n",
                                found.getGerminationPercentage());
                    }
                    break;

                case 4:
                    System.out.print("Experiment ID: ");
                    String expId = sc.nextLine();

                    System.out.print("Day Number: ");
                    int day = Integer.parseInt(sc.nextLine());

                    System.out.print("New germinated seeds today: ");
                    int count = Integer.parseInt(sc.nextLine());

                    if (manager.addObservation(expId, day, count)) {
                        System.out.println("Observation recorded successfully.");
                    } else {
                        System.out.println("Invalid entry. Check ID, day and seed count.");
                    }
                    break;

                case 5:
                    GerminationAnalyzer.showResults(manager.getExperiments());
                    break;

                case 6:
                    GerminationAnalyzer.rankExperiments(manager.getExperiments());
                    break;

                case 7:
                    ReportGenerator.exportCSV(manager.getExperiments());
                    break;

                case 8:
                    System.out.print("Enter seed variety: ");
                    String searchVariety = sc.nextLine();
                    GerminationAnalyzer.filterByVariety(
                            manager.getExperiments(), searchVariety);
                    break;

                case 9:
                    FileManager.saveExperiments(manager);
                    System.out.println("Thank you for using the project.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 9);

        sc.close();
    }
}
