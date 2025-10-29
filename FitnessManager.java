import java.util.ArrayList;

public class FitnessManager {
    private ArrayList<UserRecord> records;

    public FitnessManager() {
        records = new ArrayList<>();
    }

    public void addRecord(UserRecord record) {
        records.add(record);
    }

    public ArrayList<UserRecord> getAllRecords() {
        return records;
    }

    public int getTotalSteps() {
        int total = 0;
        for (UserRecord r : records) {
            total += r.getSteps();
        }
        return total;
    }

    public int getTotalCalories() {
        int total = 0;
        for (UserRecord r : records) {
            total += r.getCalories();
        }
        return total;
    }
}
