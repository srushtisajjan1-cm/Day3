public class Person {
    String name;
    Person(String name){
        this.name = name;
    }
}
class Student extends Person{
    int rollNo;
    Student(int rollNo,String name){
        super(name);
        this.rollNo = rollNo;
    }

void display(){
    System.out.println(rollNo + " " + name);
}
public static void main(String[] args) {
    Student s = new Student(101, "srujju");
    s.display();
}
}
/*
Points to remember
super.something -> variable or method
super() -> parent class constructor
not to do super. -> dont use for constructor
 */