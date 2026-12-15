public class Student {
    private int rollNumber;
    private String name;
    private char gender;

    public Student() {
    }

    public Student(int rollNumber, String name, char gender) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.gender = gender;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String toFileString() {
        return rollNumber + "," + name + "," + gender;
    }

    @Override
    public String toString() {
        return "Roll Number: " + rollNumber + " | Name: " + name + " | Gender: " + gender;
    }
}