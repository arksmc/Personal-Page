package gradeTracker;

import java.util.ArrayList;
import java.util.List;

public class Subjects {
    public enum GradingStyle { POINTS, WEIGHTED };

    private String name;
    private GradingStyle style;
    private List<Category> categories;

    public Subjects(String name, GradingStyle style) {
        this.name = name;
        this.categories = new ArrayList<>();
        this.style = style;
    }

    public static class Category {
        String name;
        double weight;
        double earnedPoints;
        double totalPoints;

        public Category(String name, double weight) {
            this.name = name;
            this.weight = weight;
            this.earnedPoints = 0;
            this.totalPoints = 0;
        }
    }

    public void addCategory(String name, double weight) {
        categories.add(new Category(name, weight));
    }

    public String getName() {
        return name;
    }

    public GradingStyle getstyle() {
        return style;
    }
}
