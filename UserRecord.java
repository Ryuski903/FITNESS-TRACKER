public class UserRecord {
    private String date;
    private int steps;
    private int calories;
    private String exercise;

    public UserRecord(String date, int steps, int calories, String exercise) {
        this.date = date;
        this.steps = steps;
        this.calories = calories;
        this.exercise = exercise;
    }

    public String getDate() { return date; }
    public int getSteps() { return steps; }
    public int getCalories() { return calories; }
    public String getExercise() { return exercise; }

    public void setDate(String date) { this.date = date; }
    public void setSteps(int steps) { this.steps = steps; }
    public void setCalories(int calories) { this.calories = calories; }
    public void setExercise(String exercise) { this.exercise = exercise; }

    @Override
    public String toString() {
        return date + " | Steps: " + steps + " | Calories: " + calories + " | Exercise: " + exercise;
    }
}
