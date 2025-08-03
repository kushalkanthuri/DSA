public class Inheritance {
    public static void main(String[] args) {
        Fish shark=new Fish();
        shark.eat();
        shark.breath();
    }
}
// parent class/base class
class Animal{
    //properties
    String color;

    //functions
    void eat(){
        System.out.println("Eats");
    }
    void breath(){
        System.out.println("Breathes");
    }

    
}

//child class/derived class
class Fish extends Animal{
        int fings;
        void swims(){
            System.out.println("Swims in water");
        }
}
