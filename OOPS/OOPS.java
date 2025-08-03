public class OOPS {
    public static void main(String args[]){
        Pen p1= new Pen(); //created a pen object called p1 
        //call function and add color
       p1.setcolor("blue");
       //print color
        System.out.println(p1.color);
        p1.color="yellow";
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.Tip);
    }
  
}
class Pen{
    //create properties of a pen
    String color;
    int Tip;
    //create functions for it
    void setcolor(String newcolor){
        color=newcolor;
    }
    void setTip(int newTip){
        Tip=newTip;
    }
}