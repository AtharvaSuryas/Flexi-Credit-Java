class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    public String getName() { return name; }
    public int getAge()     { return age;  }

    public void displayInfo() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}

class Student extends Person {
    private int rollNumber;
    private double marks;

    public Student(String name, int age, int rollNumber, double marks) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.marks      = marks;
    }

    public int getRollNumber()  { return rollNumber; }
    public double getMarks()    { return marks;      }

    public String getGrade() {
        if      (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else                  return "F";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Roll No : " + rollNumber);
        System.out.printf("Marks   : %.2f%n", marks);
        System.out.println("Grade   : " + getGrade());
    }
}

class GraduateStudent extends Student {
    private String specialization;
    private String thesisTitle;
    private String advisor;

    public GraduateStudent(String name, int age, int rollNumber, double marks,
                           String specialization, String thesisTitle, String advisor) {
        super(name, age, rollNumber, marks);
        this.specialization = specialization;
        this.thesisTitle    = thesisTitle;
        this.advisor        = advisor;
    }

    public String getSpecialization() { return specialization; }
    public String getThesisTitle()    { return thesisTitle;    }
    public String getAdvisor()        { return advisor;        }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization : " + specialization);
        System.out.println("Thesis Title   : " + thesisTitle);
        System.out.println("Advisor        : " + advisor);
    }
}

public class StudentManagementSystem {

    static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  " + title);
        System.out.println("=".repeat(50));
    }

    public static void main(String[] args) {

        printHeader("Person Details");
        Person person = new Person("Dr. Rajesh Kumar", 45);
        person.displayInfo();

        printHeader("Student Details");
        Student student = new Student("Priya Sharma", 20, 1001, 87.5);
        student.displayInfo();

        printHeader("Graduate Student Details");
        GraduateStudent gradStudent = new GraduateStudent(
                "Amit Verma", 25, 2045, 92.0,
                "Artificial Intelligence",
                "Deep Learning for Medical Imaging",
                "Prof. Sunita Rao");
        gradStudent.displayInfo();

        printHeader("Polymorphism Demo (Person[] array)");
        Person[] people = {
            new Person("Kavya Nair", 30),
            new Student("Rohit Mehta", 19, 1055, 74.0),
            new GraduateStudent("Sneha Patil", 23, 3012, 88.5,
                    "Cybersecurity", "Intrusion Detection using ML", "Prof. Vijay Desai")
        };

        for (int i = 0; i < people.length; i++) {
            System.out.println("\n--- Record " + (i + 1)
                    + " [" + people[i].getClass().getSimpleName() + "] ---");
            people[i].displayInfo();
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("  Program Ended Successfully");
        System.out.println("=".repeat(50));
    }
}