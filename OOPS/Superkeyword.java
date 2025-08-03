//used to refer immediate parent class object->its properties,functs,constructor
public class Superkeyword {
    public static void main(String[] args) {
        
        Deer d=new Deer();
        System.out.println(d.color);
    
    }
}
class Animal{
    String color;
    void eat(){
        System.out.println("eats anything");
    }
    //by default Parent class is called
    Animal(){
        System.out.println("Animal constructor is called");
    }
}
class Deer extends Animal{
    Deer(){
        super.color="brown";
        super.eat();
        System.out.println("Deer constructor is called");
    }
   
}