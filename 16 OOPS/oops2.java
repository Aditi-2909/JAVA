class Student {
String name;
int age;

public void printInfo(){
    System.out.println(this.name);
    System.out.println(this.age);
}
Student(String name ,int age){  //constructor
    this.name = name;
    this.age=age;
}
    
}

public class oops2 {
    public static void main(String[] args) {
        Student s1=new Student("aditi",20);
        s1.printInfo();
    }
    
}
