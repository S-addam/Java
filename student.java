class StudentDetails {

    // Private attributes (Encapsulation)
    private int rollNumber;
    private String name;
    private String gender;
    private String dateOfBirth;
    private String academicYear;
    private String faculty;
    private String studentClass;

    // Constructor
    public StudentDetails(int rollNumber, String name, String gender,
                   String dateOfBirth, String academicYear,
                   String faculty, String studentClass) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.academicYear = academicYear;
        this.faculty = faculty;
        this.studentClass = studentClass;
    }

    // Getters
    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getStudentClass() {
        return studentClass;
    }

    // Display student information
    public void displayStudent() {

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Academic Year: " + academicYear);
        System.out.println("Faculty: " + faculty);
        System.out.println("Class: " + studentClass);
    }
}