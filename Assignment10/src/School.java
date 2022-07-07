import java.util.ArrayList;
import java.util.Stack;

public class School {

    private String name;
    private String dateOfEstablishment;
    private String directorFullName;
    private String email;
    private String phoneNumber;
    private String adress;
    private ArrayList<Subject> teacherList;;
    private ArrayList<Subject> studentList;


    School() {
        System.out.println("New school data is being created!");
    }

    School(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void getDateOfEstablishment(String dateOfEstablishment) {
        this.dateOfEstablishment = dateOfEstablishment;
    }

    public String getDirectorFullName(String directorFullName) {
        return directorFullName;
    }

    public String getEmail(String email) {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber(String phoneNumber) {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAdress(String adress) {
        return adress;
    }

    public void setAdress(String adress) {
        this.phoneNumber = adress;
    }

    public void addTeacher(){
        ArrayList<Subject> teacherList = new ArrayList<>();
    }

    public void removeTeacher(){
        Stack<Subject> teacherList = new Stack<>();
    }

    public ArrayList<Subject> getTeacherList() {
        return teacherList;
    }

    public void addStudent(Student student, int whichClass){

    }

    public void removeStudent(int personalNumber){
        Stack<Subject> teacherList = new Stack<>();
    }

    public void removeStudent(Student student){
        Stack<Subject> teacherList = new Stack<>();
    }

    public void setStudentList(ArrayList<Subject> studentList) {
        this.studentList = studentList;
    }

    public void containsStudent(){

    }

    public void getStudentsCount(){

    }

}