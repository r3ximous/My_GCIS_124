package main.java.side;

public class Person {

    private String name;

    public Person() {
        this.name = "No name yet";
    }

    public Person(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void writeOutput() {
        System.out.println("Name: " + name);
    }
}
