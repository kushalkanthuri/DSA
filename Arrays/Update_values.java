
public class Update_values {
    public static void update(int marks[]){
        //update values by + 
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;//updating marks by +1 marks

        }

    }
    public static void main(String[] args){
        //create a array
        int marks[]={79,89,99};
        update(marks);
        //to print marks
        for(int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }

    }
    
}
