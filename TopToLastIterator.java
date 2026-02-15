//DO NOT REMOVE PACKAGE LINE
//Without this line authograder will not run correctly
//You can comment it while you work on the problem
//When everything works - uncomment and submit!
package com.gradescope.hw4;
import java.util.Iterator;

public class TopToLastIterator implements Iterator<Card> {
    //Add instance variable/fields  as needed (suggested a list and node)
    private DoubleNode<Card> current; // initializes variable

    public TopToLastIterator(Deck d){
       current=d.getTop(); // sets the current element to the top of the deck

    }

    @Override
    public boolean hasNext() {
        return current!=null; // returns true if there is another element
    }

    @Override
    public Card next() {
        Card temp=current.data; // sets the temp to current data
        current=current.next; // moves through the deck of cards
        return temp; // returns the value
    }
}
