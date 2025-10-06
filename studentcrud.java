import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

class Student{
    private int id;
    private String name;
    private int age;

    public Student(int id, String name,int age){
    this.id = id;
    this.name=name;
    this.age=age;
    }

    //getters and setters
    public int getId(){return id;}
    public String getName(){return name;}
    public int getAge(){return age;}

    public void setName(String name){this.name=name;}
    public void setAge(int age){this.age = age;}

    @Override
    public String toString(){
        return "ID: " + id + " | Name: " + name + " | Age: " + age;
    }
}


public class studentcrud{
        private static ArrayList<Student> students = new ArrayList<>();
        private static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args){
            boolean running = true;
            
            while(running){
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch(choice){
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Bye bye.....");
                        break;
                    default:
                        System.out.println("Invalid choice my man");
                }

            }
        }

        private static void addStudent(){
            System.out.println("Enter student id");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter age: ");
            int age = scanner.nextInt();

            students.add(new Student(id, name, age));
            System.out.println("Ninja added successfully");

            saveToCSV();
        }
        private static void viewStudents(){
            if(students.isEmpty()){
                System.out.println("No students found here....");
            }
            else{
                System.out.println("\n--- Student List ---");
                for(Student s: students){
                    System.out.println(s);
                }
            }

            System.out.println("\nPress Enter to return to the menu...");
            scanner.nextLine();

        }
        private static void updateStudent(){
            System.out.println("Enter the id you want to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            for (Student s : students){
                if(s.getId() == id){
                    System.out.print("Enter new name");
                    String newName= scanner.nextLine();
                    System.out.println("Enter new age");
                    int newAge = scanner.nextInt();

                    s.setName(newName);
                    s.setAge(newAge);
                    System.out.println("Updated successfully");
                    return;
                }
            }
            System.out.println(id + " Not found");
        }
        private static void deleteStudent(){
            System.out.print("Enter id you wanna delete: ");
            int id = scanner.nextInt();

            for(int i=0;i<students.size();i++){
                if(students.get(i).getId() == id){
                    students.remove(i);
                    System.out.println("Deleted successfully!..");
                    
                }
            }
            System.out.println(id + "Does not exist!");
        }


        private static void saveToCSV(){
            try(PrintWriter writer = new PrintWriter(new FileWriter("students.csv"))){
                writer.println("ID,Name,Age");

                for(Student s: students){

                    writer.println(s.getId() + "," + s.getName() + "," + s.getAge());
                }
                System.out.println("Saved to csv");
            }catch (IOException e){
                System.out.println("Error saving....");
            }
        }

    }
