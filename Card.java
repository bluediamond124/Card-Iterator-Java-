//DO NOT REMOVE PACKAGE LINE
//Without this line authograder will not run correctly
//You can comment it while you work on the problem
//When everything works - uncomment and submit!
package com.gradescope.hw4;
public class Card {
    //add fields
    //suit (♠, ♦, ♥, or ♣), you can assume suit is valid
    private String rank;
    private String suit;

    public Card(String rank, String suit){
        //put your code here
        this.rank = rank;
        this.suit = suit;
    }
	//add code for getters, toString and equals methods.
    public String getRank() {
        return rank;
    } // standard getters method
    public String getSuit() {
        return suit;
    }

    public String toString() {
        return rank + suit;
    }

    public boolean equals(Object card){
        if(this==card) return true;
        if(card==null|| getClass()!=card.getClass()) return false;
        Card other=(Card)card;
        return rank.equals(other.rank) && suit.equals(other.suit);
    }
}
