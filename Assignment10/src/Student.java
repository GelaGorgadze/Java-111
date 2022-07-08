public class Student {

    private String name;
    private String lastname;
    private int personalNumber;
    private int age;
    private String email;
    private int phoneNumber;
    private String dateOfEnrollment;
    private int classNumber;


    Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getLastname() {
        return lastname;
    }

    public int getPersonalNumber() {
        return personalNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge){

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String newEmail) {
        this.email = email;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getdateOfEnrollment() {
        return dateOfEnrollment;
    }

    public int getClassNumber() {
        return classNumber;
    }

    public School getSchoolClass(School Class) {
        return Class;
    }

    public void changeClass(SchoolClass newClass) {
        this.classNumber = classNumber;
    }

}
