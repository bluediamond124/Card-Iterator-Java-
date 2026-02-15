//DO NOT REMOVE PACKAGE LINE
//Without this line authograder will not run correctly
//You can comment it while you work on the problem
//When everything works - uncomment and submit!
package com.gradescope.hw4;
import java.util.Iterator;

public class SuitIterator implements Iterator<Card> {
    //add instance variable/fields  as needed (suggested a list and node and suit)
    private DoubleNode<Card> current;   // initializes variables
    private String suit;
    public SuitIterator(Deck d, String suit){ // constructor, and moves through the deck to get the right one
        this.suit = suit;
        this.current=(DoubleNode<Card>) d.getTop();
        advance(); // moves to first matching card
    }
    private void advance(){ // helper function for moving through the deck
        while(current!=null&& !current.data.getSuit().equals(suit)){
            current=current.next; // if the card is not empty and the suit is not correct, it shifts to next one
        }
    }
    @Override
    public boolean hasNext() {
        return current != null; // returns true if there are other elements within the deck
    }
    @Override
    public Card next() {
       Card card = (Card) current.data; // returns the next available card
        current=current.next; // moves to the next node, and then moves to correct suit
        advance();
        return card;
	}
}

