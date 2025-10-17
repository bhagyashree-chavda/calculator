import java.io.*;

import java.util.*;

public class StudentDatabase {
    private  final String filePath;
    private List<Student> students;
    private  final Scanner scanner;

    public StudentDatabase(String filePath)
    {
        this.filePath = filePath ;
        this.students = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        loadStudents();
    }

     public void run()
     {
         System.out.println("Welcome to the Student Database");
         System.out.println("..............");
         boolean running = true ;
         while(running)
         {
             System.out.println("1. Add  Student ");
             System.out.println("2. view student ");
             System.out.println("3. Exit");
             System.out.println("Choose an Option : ");

             String choice  = scanner.nextLine();

             switch (choice)
             {
                 case  "1" -> addStudent();
                 case  "2" -> viewStudents();
                 case  "3" ->
                 {
                     System.out.println("Goodbye ");
                     running = false ;
                 }
                 default -> System.out.println(" Invalid Option please try again.");
             }

         }
         scanner.close();
     }

     private void addStudent()
     {
         System.out.println("Enter Name " );
         String name = scanner.nextLine();
         System.out.println(" Enter Student grade ");
         double grade ;
         try {
              grade = Double.parseDouble(scanner.nextLine());
             Student student = new Student(name, grade);
             students.add(student);
             saveStudents();
         }
         catch (NumberFormatException e )
         {
             System.out.println("Invalid grade .Please enter a numeric value");
             return;
         }


     }

     private void viewStudents()
     {
         if(students.isEmpty())
         {
             System.out.println("no students ");
             return;
         }
         System.out.println("Students list :");
         for(Student student : students)
         {
             System.out.println(student);
         }

     }

     private  void saveStudents()
     {
         try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath , true)))
         {
             out.writeObject((students));
             System.out.println("Students saved successfully " + filePath);


         }
         catch (IOException e)
         {
             System.out.println("Error while saving the students " +e.getMessage());
         }
     }
    @SuppressWarnings("unchecked")
     private void  loadStudents()
     {
         File file = new File(filePath);
         if(!file.exists())
         {
             System.out.println("No saved students found:");
             return;
         }

         try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath )))
         {
           students =  (List<Student>)in.readObject();

         }
         catch (IOException | ClassNotFoundException e)
         {
             System.out.println("Error loading students " +e.getMessage());
         }

     }



}
