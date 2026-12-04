public class Student {
    private String name;
    private String rollNumber;
    private int[] marks;

    public Student(String name, String rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int[] getMarks() {
        return marks;
    }

    public double average() {
        if (marks.length == 0) {
            return 0;
        }
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return (double) total / marks.length;
    }
}
