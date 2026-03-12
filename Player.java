public class Player {
    private String name;
    private int score;
    private Card card;

    Player(String name) {
        this.name = name;
        score = 0;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Card getCard() {
        return card;
    }

   public void drawCard(Card card) {
        this.card = card;
    }
   public Card getDrawnCard() {
        return card;
    }

   public String getName(){
        return name;
    }


    public void addScore(int score) {
        this.score += score;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore(){
       score++;
}

    public String toString() {
        return name + "'s score: " + score;
    }
}