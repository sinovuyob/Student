public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", new int[]{80, 75, 90}),
                new Student("Bob", new int[]{45, 50, 40}),
                new Student("Charlie", new int[]{60, 70, 65})
        };

        StudentReport.printReport(students);
    }
}
