import java.io.*;
import java.util.*;

// Class to store daily records
class DailyRecord implements Serializable {
    private String date;
    private double waterIntake; // in liters
    private double sleepHours; // in hours
    private int exerciseMinutes; // in minutes
    private ArrayList<String> habitsCompleted;

    public DailyRecord(String date, double waterIntake, double sleepHours, int exerciseMinutes, ArrayList<String> habitsCompleted) {
        this.date = date;
        this.waterIntake = waterIntake;
        this.sleepHours = sleepHours;
        this.exerciseMinutes = exerciseMinutes;
        this.habitsCompleted = habitsCompleted;
    }

    public String getDate() {
        return date;
    }

    public double getWaterIntake() {
        return waterIntake;
    }

    public double getSleepHours() {
        return sleepHours;
    }

    public int getExerciseMinutes() {
        return exerciseMinutes;
    }

    public ArrayList<String> getHabitsCompleted() {
        return habitsCompleted;
    }

    public void displayRecord() {
        System.out.println("Date: " + date);
        System.out.println("Water Intake: " + waterIntake + " liters");
        System.out.println("Sleep Hours: " + sleepHours);
        System.out.println("Exercise Minutes: " + exerciseMinutes);
        System.out.println("Habits Completed: " + habitsCompleted);
        System.out.println("-------------------------------");
    }
}

// Class to manage all records
class Tracker {
    private ArrayList<DailyRecord> records;
    private final String FILE_NAME = "health_tracker_data.ser";

    public Tracker() {
        records = new ArrayList<>();
        loadFromFile();
    }

    // Add a new daily record
    public void addNewRecord(DailyRecord record) {
        records.add(record);
        saveToFile();
        System.out.println("Record added successfully!");
    }

    // Update existing record by date
    public void updateRecord(String date, DailyRecord updatedRecord) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getDate().equals(date)) {
                records.set(i, updatedRecord);
                saveToFile();
                System.out.println("Record updated successfully!");
                return;
            }
        }
        System.out.println("Record not found for the given date.");
    }

    // View record by date
    public void viewRecordByDate(String date) {
        for (DailyRecord r : records) {
            if (r.getDate().equals(date)) {
                r.displayRecord();
                return;
            }
        }
        System.out.println("No record found for date: " + date);
    }

    // View weekly summary (average water, sleep, total exercise)
    public void viewWeeklySummary() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double totalWater = 0;
        double totalSleep = 0;
        int totalExercise = 0;
        int totalHabits = 0;
        int habitCount = 0;

        for (DailyRecord r : records) {
            totalWater += r.getWaterIntake();
            totalSleep += r.getSleepHours();
            totalExercise += r.getExerciseMinutes();
            totalHabits += r.getHabitsCompleted().size();
            habitCount += 1;
        }

        System.out.println("----- Weekly Summary -----");
        System.out.printf("Average Water Intake: %.2f liters\n", totalWater / records.size());
        System.out.printf("Average Sleep Hours: %.2f hours\n", totalSleep / records.size());
        System.out.println("Total Exercise Minutes: " + totalExercise + " mins");
        System.out.printf("Average Habits Completed per Day: %.2f\n", (double) totalHabits / habitCount);
        System.out.println("--------------------------");
    }

    // Save records to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(records);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load records from file
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            records = (ArrayList<DailyRecord>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}

// Main class
public class HealthHabitTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tracker tracker = new Tracker();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Health & Habit Tracker ---");
            System.out.println("1. Add Daily Record");
            System.out.println("2. Update Existing Record");
            System.out.println("3. View Record by Date");
            System.out.println("4. View Weekly Summary");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Enter water intake (liters): ");
                    double water = sc.nextDouble();
                    System.out.print("Enter sleep hours: ");
                    double sleep = sc.nextDouble();
                    System.out.print("Enter exercise minutes: ");
                    int exercise = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter habits completed (comma-separated): ");
                    String habitsInput = sc.nextLine();
                    ArrayList<String> habits = new ArrayList<>(Arrays.asList(habitsInput.split(",")));
                    DailyRecord record = new DailyRecord(date, water, sleep, exercise, habits);
                    tracker.addNewRecord(record);
                    break;

                case 2:
                    System.out.print("Enter date of record to update (YYYY-MM-DD): ");
                    String updateDate = sc.nextLine();
                    System.out.print("Enter water intake (liters): ");
                    double uWater = sc.nextDouble();
                    System.out.print("Enter sleep hours: ");
                    double uSleep = sc.nextDouble();
                    System.out.print("Enter exercise minutes: ");
                    int uExercise = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter habits completed (comma-separated): ");
                    String uHabitsInput = sc.nextLine();
                    ArrayList<String> uHabits = new ArrayList<>(Arrays.asList(uHabitsInput.split(",")));
                    DailyRecord updatedRecord = new DailyRecord(updateDate, uWater, uSleep, uExercise, uHabits);
                    tracker.updateRecord(updateDate, updatedRecord);
                    break;

                case 3:
                    System.out.print("Enter date to view (YYYY-MM-DD): ");
                    String viewDate = sc.nextLine();
                    tracker.viewRecordByDate(viewDate);
                    break;

                case 4:
                    tracker.viewWeeklySummary();
                    break;

                case 5:
                    exit = true;
                    System.out.println("Exiting... Stay Healthy!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}