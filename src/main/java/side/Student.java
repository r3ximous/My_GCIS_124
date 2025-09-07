package main.java.side;

public class Student extends Person 
{
    private int StudentNumber;

    public Student(String intialName, int intialStudentNumber) 
    {
        this.name = intialName;
        this.StudentNumber = intialStudentNumber;
    }

    protected String name; // Change access modifier to protected

    public void reset(String newName, int newStudentNumber) 
    {
        this.name = newName;
        this.StudentNumber = newStudentNumber;
    }
    
    public void setStudentNumber(int newStudentNumber) 
    {
        this.StudentNumber = newStudentNumber;
    }

    public int getStudentNumber() 
    {
        return StudentNumber;
    }

    public void writeOutput() 
    {
        System.out.println("Name: " + name);
        System.out.println("Student Number: " + StudentNumber);
    }
}
