import model.Student;
import model.Internship;
import model.Placement;

import service.StudentService;
import service.StudentServiceImpl;

import dao.InternshipDAO;
import dao.InternshipDAOImpl;
import dao.PlacementDAO;
import dao.PlacementDAOImpl;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        StudentService studentService = new StudentServiceImpl();
        InternshipDAO internshipDAO = new InternshipDAOImpl();
        PlacementDAO placementDAO = new PlacementDAOImpl();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n----- Internship & Placement System -----");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Add Internship");
            System.out.println("7. View Internships");
            System.out.println("8. Add Placement");
            System.out.println("9. View Placements");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {
                    Student s = new Student();
                    System.out.print("Enter ID: ");
                    s.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("Enter Email: ");
                    s.setEmail(sc.nextLine());

                    System.out.print("Enter Branch: ");
                    s.setBranch(sc.nextLine());

                    System.out.print("Enter phone: ");
                    s.setPhone(sc.nextLine());

                    studentService.addStudent(s);
                    System.out.println("Student added successfully");
                    break;
                }

                case 2: {
                    List<Student> list = studentService.getAllStudents();
                    list.forEach(System.out::println);
                    break;
                }

                case 3: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    Student s = studentService.getStudentById(id);
                    System.out.println(s != null ? s : "Student not found");
                    break;
                }

                case 4: {
                    Student s = new Student();
                    System.out.print("Enter Student ID: ");
                    s.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("Enter New Email: ");
                    s.setEmail(sc.nextLine());

                    System.out.print("Enter New Branch: ");
                    s.setBranch(sc.nextLine());

                    studentService.updateStudent(s);
                    System.out.println("Student updated");
                    break;
                }

                case 5: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    studentService.deleteStudent(id);
                    System.out.println("Student deleted");
                    break;
                }

                case 6: {
                    Internship i = new Internship();

                    System.out.print("Enter Student ID: ");
                    i.setStudentId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Company: ");
                    i.setCompany(sc.nextLine());

                    System.out.print("Enter Duration: ");
                    i.setDuration(sc.nextLine());

                    internshipDAO.addInternship(i);
                    System.out.println("Internship added");
                    break;
                }

                case 7: {
                    internshipDAO.getAllInternships()
                            .forEach(System.out::println);
                    break;
                }

                case 8: {
                    Placement p = new Placement();

                    System.out.print("Enter Student ID: ");
                    p.setStudentId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Company: ");
                    p.setCompany(sc.nextLine());

                    System.out.print("Enter Package: ");
                    p.setPackageAmount(sc.nextDouble());

                    placementDAO.addPlacement(p);
                    System.out.println("Placement added");
                    break;
                }

                case 9: {
                    placementDAO.getAllPlacements()
                            .forEach(System.out::println);
                    break;
                }

                case 0:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
