//100% abstraction
public class Interfaces {
   public static void main(String[] args) {
    Queen q=new Queen();
    q.moves();
   } 
}
interface Chessplayer{
   void moves();
}
class Queen implements Chessplayer{
   public void moves(){
      System.out.println("All directions");
   }
}
class Kind implements Chessplayer{
   public void moves(){
      System.out.println("up,down,left,right");
   }
}
class Elephant implements Chessplayer{
   public void moves(){
      System.out.println("long(up,down,left,right)");
   }
}