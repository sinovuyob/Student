public class Student extends Person {
    private int[] grades; // information hiding

    public Student(String name, int[] grades) {
        super(name);
        setGrades(grades);
    }

    public int[] getGrades() {
        return grades.clone(); // defensive copy
    }

    public void setGrades(int[] grades) {
        if (grades == null || grades.length == 0) {
            throw new IllegalArgumentException("Grades cannot be empty");
        }
        for (int grade : grades) {
            if (grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Invalid grade: " + grade);
            }
        }
        this.grades = grades.clone();
    }

    public double calculateAverage() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public boolean hasPassed() {
        return calculateAverage() >= 50;
    }
}

