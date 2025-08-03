//Multiple funtions with same name but diff parameters
public class Methodoverloading {
    public static void main(String args[]){
        Calucator calc=new Calucator();
        System.out.println(calc.sum(1,2));
        System.out.println(calc.sum((float)3.5,(float)1.5));
    }
}
class Calucator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }

}
