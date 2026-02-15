//DO NOT REMOVE PACKAGE LINE
//Without this line authograder will not run correctly
//You can comment it while you work on the problem
//When everything works - uncomment and submit!
package com.gradescope.hw4;

import java.util.Iterator;


public class BackwardsIterator implements Iterator<Card> {
    //Add instance variable/fields  as needed (suggested a list and node)
    DoubleNode<Card> current;

    public BackwardsIterator(Deck d){
        //put your code here
        current=d.getLast(); // sets current to the last element of the deck
    }

    @Override
    public boolean hasNext() {
       //put your code here
        return current!=null; // returns true if there is another element in the deck
    }

    @Override
    public Card next() {
        //put your code here
        Card temp=current.data; // sets element equal to the data of current
        current=current.prev; // moves backwards through the deck
        return temp; // returns the data
    }
}

