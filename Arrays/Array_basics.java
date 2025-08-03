

import java.util.Scanner;

public class Array_basics {
    public static void main(String[] args) {
        //creation of array
        int marks[]=new int[10];//empty integer array with size 10
        //to take input of array 
        Scanner sc=new Scanner(System.in);
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();
        marks[3]=sc.nextInt();
        System.out.println("maths:"+marks[0]+"phy:"+marks[1]+"chem:"+marks[2]+"bio:"+marks[3]);
        sc.close();
    }
    

}
