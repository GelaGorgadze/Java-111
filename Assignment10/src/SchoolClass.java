import java.util.ArrayList;

public class SchoolClass {

    private String classNumber;
    private String classID;
    private String tutor;
    private ArrayList<String> subjectListForClass = new ArrayList<>();


    public String getClassNumber(){
        return classNumber;
    }

    public void setClassNumber(String classNumber){
        this.classNumber = classNumber;
    }

    public String getClassID(){
        return classID;
    }

    public void setClassID(String classID){
        this.classID = classID;
    }

    public String getClassName(String className){
        /*დააბრუნებს სტრინგად შემდეგ რამეს (classNumber || classID),
                სადაც || არის მიწებების ანუ მიდგმის ანუ კონკატენაციის სიმბოლო.
        (მაგალითად: "გამარ" || "ჯობა" -> "გამარჯობა")*/
        return className;
    }

    public String getTutor(){
        return tutor;
    }

    public void setTutor(Teacher tutor) {
        this.tutor = String.valueOf(tutor);
    }

    public ArrayList<String> getSubjectList(){
        /* საგნების (Subject) სია, რომელსაც კლასი გადის*/
        ArrayList<String> subjectList = new ArrayList<>();
        return subjectList;
    }

}
