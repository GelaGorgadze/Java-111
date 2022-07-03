import java.util.ArrayList;

/*
------------------------------ School Class------------------------------
-- getName()
-- მეთოდი, რომელიც დააბრუნებს სკოლის სახელი
-- setName(String newName)
-- მეთოდი, რომელიც შეცვლის სკოლის სახელს
-- getDateOfEstablishment()
-- მეთოდი, რომელიც დააბრუნებს დაარსების თარიღს (თუ
გნებავთ სტრინგად შეინახეთ)
-- getDirectorFullName()
-- მეთოდი, რომელიც დააბრუნებს დირექტორის სახელსა და
გვარს
-- setDirectorFullName(String fullName)
-- მეთოდი, რომელიც შეცვლის დირექტორის სახელსა და
გვარს
-- getEmail()
-- მეთოდი, რომელიც დააბრუნებს მეილს
-- setEmail(String newEmail)
-- მეთოდი, რომელიც შეცვლის მეილს
-- getPhoneNumber()
-- მეთოდი, რომელიც დააბრუნებს ტელეფონის ნომერს
-- setPhoneNumber(String phoneNumber)
-- მეთოდი, რომელიც შეცვლის ტელეფონის ნომერს
-- getAddress()
-- მეთოდი, რომელიც დააბრუნებს მისამართს
-- setAddress()
-- მეთოდი, რომელიც სკოლას გადაიყვანს ახალ მისამართზე
-- addTeacher()
-- ახალი მასწავლებლის დამატება
-- removeTeacher(Teacher teacher)
-- მასწავლებლის განთავისუფლება
-- getTeachersList()
-- მეთოდი, რომელიც დააბრუნებს მასწავლებლების სიას
-- addStudent(Student student, int whichClass)
-- მეთოდი, რომელიც სკოლაში მიიღებს ახალ მოსწავლეს და
ჩასვამს მას შესაბამის კლასში
-- removeStudent(int personalNumber)
-- მეთოდი, რომელსაც გადაეცემა მოსწავლის პირადი ნომერი
და მას გაანთავისუფლებს სკოლიდან
-- removeStudent(Student student)
-- მეთოდი, რომელსაც გადაეცემა სტუდენტი და მას
გაანთავისუფლებს სკოლიდან
-- getStudentsList()
-- მეთოდი, რომელიც დააბრუნებს სტუდენტების სრულ სიას
-- containsStudent()
-- მეთოდი, რომელიც დააბრუნებს პასუხს კითხვაზე არის თუ
არა კონკრეტული სტუდენტი ამ სკოლის მოსწავლე
-- getStudentsCount()
-- მეთოდი, რომელიც დააბრუნებს სტუდენტების რაოდენობას
 */

public class School {

    private String name;
    private String dateOfEstablishment;
    private String directorFullName;
    private String email;
    private int phoneNumber;
    private String adress;
    private ArrayList<Subject> teacherList;;
    private ArrayList<Subject> studentList;


    School() {
        System.out.println("School data is being created!");
    }

    School(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


    public void setTeacherList(ArrayList<Subject> teacherList) {
        this.teacherList = teacherList;
    }

    public ArrayList<Subject> teacherList() {
        return teacherList;
    }

    public void setStudentList(ArrayList<Subject> studentList) {
        this.studentList = studentList;
    }

    public ArrayList<Subject> studentList() {
        return studentList;
    }

}