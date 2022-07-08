import java.util.ArrayList;

public class Subject {

    private String name;
    private String description;

    Subject() {
        System.out.println("New subject data is being created!");
    }


    Subject(String name) {
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public void changeDescription(String newDescription){
        this.description = description;
    }

}
