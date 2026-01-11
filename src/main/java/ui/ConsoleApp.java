package ui;

import dao.StudentDao;
import model.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private final StudentDao dao = new StudentDao();
    private final Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addStudent(); break;
                    case "2": listStudents(); break;
                    case "3": updateStudent(); break;
                    case "4": deleteStudent(); break;
                    case "5": searchByBranch(); break;
                    case "6": sortByName(); break;
                    case "7": sortByAge(); break;
                    case "8": searchById(); break;
                    case "9": searchByEmail(); break;
                    case "10": showStatistics(); break;
                    case "11": showOverallStatistics(); break;
                    case "0": System.out.println(" Exiting..."); return;
                    default: System.out.println(" Invalid choice. Try again.");
                }
            } catch (Exception e){
                System.out.println("mvnError: "+e.getMessage());
            }
        }
    }
    private void printMenu() {
        System.out.println("\n Student Management Menu");
        System.out.println("1) Add student");
        System.out.println("2) List all students");
        System.out.println("3) Update student");
        System.out.println("4) Delete student");
        System.out.println("5) Search students by branch");
        System.out.println("6) Sort students by name");
        System.out.println("7) Sort students by age");
        System.out.println("8) Search student by ID");
        System.out.println("9) Search student by Email");
        System.out.println("10) Show branch Statistics");
        System.out.println("11) Show overall statistics");
        System.out.println("0) Exit");
        System.out.print("Choose an option: ");
    }

    private void addStudent() throws Exception {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Age: "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("Branch: "); String branch = sc.nextLine();

        Student s = new Student(name, email, age, branch);
        int id = dao.insert(s);
        s.setId(id);
        System.out.println(" Student added with ID: " + id);
    }

    private void listStudents() throws Exception {
        List<Student> students = dao.findAll();
        if (students.isEmpty()) {
            System.out.println(" No students found.");
        } else {
            System.out.println(" Students:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private void updateStudent() throws Exception {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("New Name: "); String name = sc.nextLine();
        System.out.print("New Email: "); String email = sc.nextLine();
        System.out.print("New Age: "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("New Branch: "); String branch = sc.nextLine();

        Student s = new Student(id, name, email, age, branch);
        boolean updated = dao.update(s);
        System.out.println(updated ? " Student updated!" : " Update failed.");
    }

    private void deleteStudent() throws Exception {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean deleted = dao.delete(id);
        System.out.println(deleted ? " Student deleted!" : " Delete failed.");
    }

    private void searchByBranch() throws Exception {
        System.out.print("Enter branch to search: ");
        String branch = sc.nextLine();

        List<Student> students = dao.findAll();
        boolean found = false;
        for (Student s : students) {
            if (s.getBranch().equalsIgnoreCase(branch)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No students found in branch: " + branch);
        }
    }

    private void sortByName() throws Exception {
        List<Student> students = dao.findAll();
        students.sort(Comparator.comparing(Student::getName));
        System.out.println(" Students sorted by name:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void sortByAge() throws Exception {
        List<Student> students = dao.findAll();
        students.sort(Comparator.comparing(Student::getAge));
        System.out.println(" Students sorted by age:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void searchById() throws Exception {
        System.out.print("Enter student ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        Student s = dao.findById(id);
        if (s != null) {
            System.out.println(" Found :  "+s);
        }else{
            System.out.println(" No StudentFound with this ID :  "+id);
        }
    }

    private void searchByEmail() throws Exception {
        System.out.print("Enter student email to search: ");
        String email = sc.nextLine();
        Student s = dao.findByEmail(email);
        if (s != null) {
            System.out.println(" Found :  "+s);
        }else {
            System.out.println(" No StudentFound with this email :  "+email);
        }
    }
    private void showStatistics() throws Exception {
        List<String> stats = dao.getBranchStatistics();
        System.out.println("\n Branch Statistics:");
        for (String s : stats) {
            System.out.println(s);
        }

    }

    private void showOverallStatistics() throws Exception {
        String stats = dao.getOverallStatistics();
        System.out.println("\n Overall Statistics:");
        System.out.println(stats);
    }


    public static void main(String[] args) {
        new ConsoleApp().start();
    }
}