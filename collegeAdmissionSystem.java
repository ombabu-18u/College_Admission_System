import java.util.*;

class Student {
    int id;
    String name;
    int age;
    int marks;
    String course;
    String caste;

    Student(int id, String name, int age, int marks, String course, String caste) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.course = course;
        this.caste = caste;
    }
}

class CollegeAdmissionSystem {
    static List<Student> students = new ArrayList<>();
    static int nextId = 1;

    // Seats per department
    static Map<String, Integer> deptSeats = new HashMap<>();
    // Seats per caste inside each department
    static Map<String, Map<String, Integer>> deptCasteSeats = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample data
        deptSeats.put("CSE", 5);
        deptSeats.put("ECE", 5);

        // caste-based quota per department
        deptCasteSeats.put("CSE", new HashMap<>());
        deptCasteSeats.get("CSE").put("GEN", 2);
        deptCasteSeats.get("CSE").put("OBC", 2);
        deptCasteSeats.get("CSE").put("SC", 1);

        deptCasteSeats.put("ECE", new HashMap<>());
        deptCasteSeats.get("ECE").put("GEN", 2);
        deptCasteSeats.get("ECE").put("OBC", 2);
        deptCasteSeats.get("ECE").put("SC", 1);

        while (true) {
            System.out.println("\n--- College Admission System ---");
            System.out.println("1. Register Student");
            System.out.println("2. View Students");
            System.out.println("3. View Seats Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    registerStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    viewSeatStatus();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void registerStudent(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter course (CSE/ECE): ");
        String course = sc.nextLine();

        System.out.print("Enter caste (GEN/OBC/SC): ");
        String caste = sc.nextLine();

        if (!deptSeats.containsKey(course)) {
            System.out.println("Invalid course.");
            return;
        }

        Map<String, Integer> casteSeats = deptCasteSeats.get(course);
        if (casteSeats.containsKey(caste) && casteSeats.get(caste) > 0) {
            students.add(new Student(nextId++, name, age, marks, course, caste));
            casteSeats.put(caste, casteSeats.get(caste) - 1);
            deptSeats.put(course, deptSeats.get(course) - 1);
            System.out.println("Student registered successfully!");
        } else {
            System.out.println("No seats available for " + caste + " in " + course);
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
        } else {
            System.out.println("---------------------------------------------------------------------------------");
            System.out.printf("%-5s %-15s %-5s %-7s %-10s %-10s\n", "ID", "Name", "Age", "Marks", "Course", "Caste");
            System.out.println("---------------------------------------------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-5d %-15s %-5d %-7d %-10s %-10s\n", 
                                  s.id, s.name, s.age, s.marks, s.course, s.caste);
            }
            System.out.println("---------------------------------------------------------------------------------");
        }
    }

    static void viewSeatStatus() {
        System.out.println("\n--- Seat Availability Table ---");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s\n", "Dept", "GEN", "OBC", "SC", "Total");
        System.out.println("-------------------------------------------------------------");
        for (String dept : deptSeats.keySet()) {
            Map<String, Integer> casteSeats = deptCasteSeats.get(dept);
            int gen = casteSeats.getOrDefault("GEN", 0);
            int obc = casteSeats.getOrDefault("OBC", 0);
            int sc = casteSeats.getOrDefault("SC", 0);
            int total = deptSeats.get(dept);

            System.out.printf("%-10s %-10d %-10d %-10d %-10d\n", dept, gen, obc, sc, total);
        }
        System.out.println("-------------------------------------------------------------");
    }
}
