import java.util.Random;

public class Deck{
 
 Card cards[];

 private String suits[]={"Spades","Clubs","Hearts","Diamonds"};
 private String ranks[]={"Ace","2","3","4","5","6","7","8","9","10","Jack","Queen","King"};
 private int values[]={1,2,3,4,5,6,7,8,9,10,11,12,13};
 private int topCardIndex;
 
 Deck(){
   cards = new Card[52];
   int counter = 0;
   for(int i=0;i<suits.length;i++)
      for(int j=0; j<ranks.length;j++)
        cards[counter++]=new Card(suits[i],ranks[j],values[j]);
   topCardIndex = 0;
}

   public Card drawCard(){
    if(topCardIndex<cards.length){
        return cards[topCardIndex++];
}else{
        return null;
}
 } 

      public void shuffle(){
     Random random = new Random();
       for (int i=cards.length-1;i>0;i--){
         int index = random.nextInt(i+1);
         Card temp = cards[index];
         cards[index] = cards[i];
         cards[i] = temp;
  }
    topCardIndex=0;
   }
}