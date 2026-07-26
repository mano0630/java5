class Student {

    private int rollNo;
    private String name;
    private String department;
    private double cgpa;

    // Setter Methods
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0 && cgpa <= 10) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA! CGPA should be between 0 and 10.");
        }
    }

    // Getter Methods
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getCgpa() {
        return cgpa;
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        Student s = new Student();

        // Setting values
        s.setRollNo(101);
        s.setName("Mano");
        s.setDepartment("CSE");
        s.setCgpa(8.9);

        // Displaying values
        System.out.println("Student Details");
        System.out.println("Roll No : " + s.getRollNo());
        System.out.println("Name : " + s.getName());
        System.out.println("Department : " + s.getDepartment());
        System.out.println("CGPA : " + s.getCgpa());
    }
}