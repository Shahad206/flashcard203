package flashcard;
public class Card {

    private String question;
    private boolean correctLastRound;

    public Card(String question) {
        this.question = question;
        this.correctLastRound = true;
    }

    public String getQuestion() {
        return question;
    }

    public boolean wasCorrectInLastRound() {
        return correctLastRound;
    }

    public void setCorrectLastRound(boolean correct) {
        this.correctLastRound = correct;
    }
}