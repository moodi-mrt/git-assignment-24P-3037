public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Mehmood khan", "24P-3037", new int[] {88, 92, 79}),
            new Student("Ali Raza", "24P-3012", new int[] {72, 65, 80}),
            new Student("Sara Ahmed", "24P-3054", new int[] {95, 89, 91})
        };

        for (Student s : students) {
            System.out.printf("%-14s %-10s Average: %.2f%n",
                    s.getName(), s.getRollNumber(), s.average());
        }
    }
}
