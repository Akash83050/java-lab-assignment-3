import java.util.*;

// Custom Exception
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

// Runnable for Loading Simulation
class Loader implements Runnable {
    @Override
    public void run() {
        try {
            System.out.print("Loading");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(300);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            System.out.println("Loading interrupted.");
        }
    }
}

// Student Data Class
class Student {
    private Integer rollNo; // Wrapper Class Usage
    private String name, email, course;
    private Double marks;   // Wrapper Class Usage
    private String grade;

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 90) grade = "A";
        else if (marks >= 75) grade = "B";
        else grade = "C";
    }

    public Integer getRollNo() { return rollNo; }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

// Interface
interface RecordActions {
    void addStudent(Student s);
    Student searchStudent(int rollNo) throws StudentNotFoundException;
}

// Manager Class
class StudentManager implements RecordActions {

    private Map<Integer, Student> studentMap = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        studentMap.put(s.getRollNo(), s);
    }

    @Override
    public Student searchStudent(int rollNo) throws StudentNotFoundException {
        if (!studentMap.containsKey(rollNo)) {
            throw new StudentNotFoundException("Student with roll number " + rollNo + " not found.");
        }
        return studentMap.get(rollNo);
    }
}

// Main Class
public class EnhancedSMS {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            System.out.print("Enter Roll No (Integer): ");
            Integer roll = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) throw new Exception("Name cannot be empty!");

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (email.isEmpty()) throw new Exception("Email cannot be empty!");

            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            if (course.isEmpty()) throw new Exception("Course cannot be empty!");

            System.out.print("Enter Marks: ");
            Double marks = Double.parseDouble(sc.nextLine()); // Wrapper Class
            if (marks < 0 || marks > 100)
                throw new Exception("Marks must be between 0 and 100!");

            // Multithreaded Loading Simulation
            Thread t = new Thread(new Loader());
            t.start();
            t.join();

            // Autoboxing happens automatically when passing primitives
            Student s = new Student(roll, name, email, course, marks);
            manager.addStudent(s);

            s.display();

        } 
        catch (NumberFormatException e) {
            System.out.println("Invalid number format! Use valid Integer/Double.");
        }
        catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            System.out.println("Program execution completed.");
        }
    }
}
