import java.time.LocalDate;

public class Workout {
    LocalDate date;
    String exercise;
    int minutes;
    int steps;
    int calories;

    public Workout(LocalDate date, String exercise, int minutes, int steps, int calories) {
        this.date = date;
        this.exercise = exercise;
        this.minutes = minutes;
        this.steps = steps;
        this.calories = calories;
    }

    public String toString() {
        return date + " | " + exercise + " | " + minutes + " min | "
                + steps + " steps | " + calories + " kcal";
    }
}
