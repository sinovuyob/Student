public class StudentReport {
    public static void printReport(Student[] students) {
        System.out.println("===== Student Grade Report =====");
        System.out.printf("%-10s %-10s %-6s%n", "Name", "Average", "Pass?");
        System.out.println("--------------------------------");

        for (Student s : students) {
            System.out.printf("%-10s %-10.2f %-6s%n",
                    s.getName(), s.calculateAverage(),
                    s.hasPassed() ? "Yes" : "No");
        }
        System.out.println("================================");
    }
}
