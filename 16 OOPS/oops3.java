class Student{
    String name;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);

    }
    Student(Student s2){  //copy constructor
        this.name = s2.name;
        this.age = s2.age;
    }
}


public class oops3 {
    public static void main(String[] args) {
        Student s1= new Student();
        s1 name = "aditi";
        s1 age = 20;

        Student s2 = new Student(s1);
        s2.printInfo();
    }
    
}//
