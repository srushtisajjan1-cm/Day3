package Oops;

public class StudentNC {
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if(marks >= 40) {
            System.out.println(name + " has passed");
        }else{
            System.out.println(name + " has failed");
        }
    }
public static void main(String[] args){
     StudentNC S = new StudentNC();
    S.name = "Srushti";
    S.marks = 80;
    S.evaluateMarks();
    }
}
