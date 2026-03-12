

public class Demo{
 
     public static void main(String[] args){

        String names[]={"Shahid","Ali","hassan"};
        Game game1=new Game(names);

//      System.out.println(game);

        game1.playGame();
        game1.showWinner();

}
}