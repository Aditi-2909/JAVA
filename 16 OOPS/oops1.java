class Pen{
    String color;
    String type;

    public void write() {
        System.out.println("write something");  
    }

    public void printColor(){
        System.out.println(this.color);
    }
    
    public void printType(){
        System.out.println(this.type);
    }
}

public class oops1 {
    public static void main(String[] args) {
        Pen p1 =new Pen();
        p1.color="blue";
        p1.type = "ball pen";

        p1.write();
        
        System.out.println("the pen 1 is: ");
        p1.printColor();
        p1.printType();


        Pen p2 = new Pen();
        p2.color = "green";
        p2.type= "gell";
        
        System.out.println("the pen 2 is: ");
        p2.printColor();
        p2.printType();
    }
    
}
