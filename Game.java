public class Game{ 
   private Deck deck;
   private Player player[];
     

/* Game(int numberofPlayers){
        player = new Player[numberofPlayers];
        player[0] = new Player("Shahid");
}
     
      public String toString(){
          StringBuilder playersDetails = new StringBuilder();
     for(int i=0;i<player.length;i++)
       playersDetails.append(player[i]+"\n");
    return playersDetails.toString();
  }
}
  class Player{
     String name;
     int  score;
     Card[] hand;
     Player(String name){
        this.name=name;
}
    public String toString(){
       return String.format("%s %d %s",name,score,hand);
  }*/
     
    Game (String names[]){
         player = new Player[names.length];
         for(int i=0;i<names.length;i++)
         player[i]=new Player(names[i]);
   deck = new Deck();
   deck.shuffle();
}


    public void playGame() {
      
        int rounds = 5;
        for (int r = 1; r <= rounds; r++) {
            System.out.println("\nRound " + r);
            int highest = -1;
            for (int i = 0; i < player.length; i++) {
                Card card = deck.drawCard();
                player[i].drawCard(card);
                System.out.println(player[i].getName() + " drew " + card);
                if (card.getValue() > highest) {
                    highest = card.getValue();
                }
            }

            
            for (int i = 0; i < player.length; i++) {
                if (player[i].getDrawnCard().getValue() == highest) {
                    player[i].incrementScore();
                }
            }
        }

    }

    public void showWinner() {
        int highestScore = -1;
        Player winner = null;
        for (int i = 0; i < player.length; i++) {
            if (player[i].getScore() > highestScore) {
                highestScore = player[i].getScore();
                winner = player[i];
            }
        }
        System.out.println("\nThe winner is: " + winner.getName() + " with score " + winner.getScore());
    }
}



