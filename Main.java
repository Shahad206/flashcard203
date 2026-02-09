package flashcard;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Card> cards = new ArrayList<>();

        Card c1 = new Card("Q1");
        Card c2 = new Card("Q2");
        Card c3 = new Card("Q3");
        Card c4 = new Card("Q4");

        c2.setCorrectLastRound(false);
        c4.setCorrectLastRound(false);

        cards.add(c1);
        cards.add(c2);
        cards.add(c3);
        cards.add(c4);

        CardOrganizer sorter = new RecentMistakesFirstSorter();
        List<Card> sorted = sorter.organize(cards);

        System.out.println("Sorted order:");
        for (Card c : sorted) {
            System.out.println(c.getQuestion() + " | last correct: " + c.wasCorrectInLastRound());
        }
    }
}