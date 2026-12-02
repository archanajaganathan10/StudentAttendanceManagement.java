import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentAttendanceManagement {

    static class AttendanceRecord {
        private final LocalDate date;
        private final boolean present;

        AttendanceRecord(LocalDate date, boolean present) {
            this.date = date;
            this.present = present;
        }

        public LocalDate getDate() {
            return date;
        }

        public boolean isPresent() {
            return present;
        }
    }

    static class Student {
        private final int id;
        private final String name;
        private final Map<LocalDate, AttendanceRecord> records = new HashMap<>();

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void markAttendance(LocalDate date, boolean present) {
            records.put(date, new AttendanceRecord(date, present));
        }

        public double getAttendancePercentage() {
            if (records.isEmpty()) {
                return 0.0;
            }

            long presentCount = records.values()
                    .stream()
                    .filter(AttendanceRecord::isPresent)
                    .count();

            return (presentCount * 100.0) / records.size();
        }

        public int getPresentCount() {
            int count = 0;
            for (AttendanceRecord record : records.values()) {
                if (record.isPresent()) {
                    count++;
                }
            }
            return count;
        }

        public int getAbsentCount() {
            return records.size() - getPresentCount();
        }
    }

    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT ATTENDANCE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View All Students");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    markAttendance(scanner);
                    break;
                case 3:
                    displayAllStudents();
                    break;
                case 4:
                    searchStudent(scanner);
                    break;
                case 5:
                    System.out.println("Thank you!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static void addStudent(Scanner scanner) {
        scanner.nextLine();

        System.out.print("Enter student ID: ");
        int id = readInt(scanner);

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        students.add(new Student(id, name));
        System.out.println("Student added successfully.");
    }

    private static void markAttendance(Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = readInt(scanner);

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter date (YYYY-MM-DD) or leave empty for today: ");
        scanner.nextLine();
        String dateInput = scanner.nextLine().trim();

        LocalDate date;
        try {
            date = dateInput.isEmpty()
                    ? LocalDate.now()
                    : LocalDate.parse(dateInput);
        } catch (Exception exception) {
            System.out.println("Invalid date format.");
            return;
        }

        System.out.print("Is the student present? (Y/N): ");
        String status = scanner.nextLine().trim();

        boolean present;
        if (status.equalsIgnoreCase("Y")) {
            present = true;
        } else if (status.equalsIgnoreCase("N")) {
            present = false;
        } else {
            System.out.println("Invalid attendance status.");
            return;
        }

        student.markAttendance(date, present);
        System.out.println("Attendance marked successfully.");
    }

    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nID\tName\tPresent\tAbsent\tAttendance");
        for (Student student : students) {
            System.out.printf(
                    "%d\t%s\t%d\t%d\t%.2f%%\n",
                    student.getId(),
                    student.getName(),
                    student.getPresentCount(),
                    student.getAbsentCount(),
                    student.getAttendancePercentage()
            );
        }
    }

    private static void searchStudent(Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = readInt(scanner);

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Present days: " + student.getPresentCount());
        System.out.println("Absent days: " + student.getAbsentCount());
        System.out.printf("Attendance: %.2f%%\n",
                student.getAttendancePercentage());
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
}