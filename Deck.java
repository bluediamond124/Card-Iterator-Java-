//DO NOT REMOVE PACKAGE LINE
//Without this line authograder will not run correctly
//You can comment it while you work on the problem
//When everything works - uncomment and submit!
package com.gradescope.hw4;

/*HW 4
Name:Samuel Johnson

AI Use Disclosure:
Tool: ChatGPT
Purpose: Debugging Diagnosis and Brainstorming
Details: [Briefly describe prompts or outputs you relied on, if any]
*/


import java.util.ArrayList;
import java.util.Iterator;

public class Deck implements Iterable<Card> {
    private DoubleNode<Card> top;
    private DoubleNode<Card> last;
    private int size;
    private Card[] deck;


    //Default constructor that generates a full list of card in specific order
    //top [A♥, 2♥,..., K♥, A♦, ..., K♦, A♣, ..., K♣, A♠, ..., K♠] last
    public Deck() {
        //put your code here
        this.top = null; // initializes the variables
        this.last = null;
        this.size = 0;
        deck=new Card[52];
        String[] suits = {"\u2665", "\u2666", "\u2663", "\u2660"}; // initializes the suits and ranks of cards
        String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        for (String suit : suits) {
            for (String rank : ranks) { // loops through the suits and ranks to create new cards
                Card card = new Card(rank, suit);
                DoubleNode<Card> node = new DoubleNode<>(card);
                if (top == null) { // if the top node is empty, it is set equal to node
                    top = node;
                    last = node;
                } else { // otherwise, it adds the card to the end of linked list and increases the size by one
                    last.next = node;
                    node.prev = last;
                    last = node;
                }
                size++; // increases the size of the linked list
            }

        }

    }

    //Constractor requires array of cards
    public Deck(ArrayList<Card> cards) {
        this.top = null;
        this.last = null;
        this.size = 0;
        //put your code here
        if (cards.size() == 0) { // if the Array is empty, it sets the first and last elements to not exist, and size 0
            this.top = null;
            this.last = null;
            this.size = 0;
        }
        for (Card card : cards) { // creates a new deck, for the first card, it adds to the front
            DoubleNode<Card> node = new DoubleNode<>(card);// otherwise, it adds the element to the end of the array
            if (top == null) {
                top = node;
                last = node;
            } else {
                last.next = node;
                node.prev = last;
                last = node;
            }
            size++; // increases size of the array
        }
    }
    public Deck(Card[] cards) { // when the input is a list of cards
        this.top = null;
        this.last = null;
        this.size = 0;
        if (cards.length == 0||cards.equals(null)) {
            return;
        }
        for(Card card : cards){
            DoubleNode<Card> node = new DoubleNode<>(card);// if the list is empty, the first element is the last elemeent
            if (top == null) {
                top = node;
                last = node;
            }else{ // otherwise, it appends to the back, and increases the size by one regardless
                last.next = node;
                node.prev = last;
                last = node;
            }
            size++;
        }
    }
    // various getters for variables from constructor
    public DoubleNode<Card> getTop() {
        return top;
    }

    public DoubleNode<Card> getLast() {
        return last;
    }

    public int getSize() {
        return size;
    }
    public int size() {
        return size;
    }

    //put your code here
    //add toString methods: card in their order starting from top to the last
    //For example, if used Default constructor: [A♥, 2♥,..., K♥, A♦, ..., K♦, A♣, ..., K♣, A♠, ..., K♠]
   public String toString() {
        StringBuilder Str = new StringBuilder("["); // creates new String
        DoubleNode<Card> current = top; // sets the node current to the first node
        while (current != null) { // while the node is not empty, it appends to Str as a str
            Str.append(current.data.toString());
            if(current.next != null) { // checks for if there is a term after, if so, it adds a comma
                Str.append(", ");
            }
            current = current.next; // moves to the next element
        }
        Str.append("]"); // at the end, it closes the brackets and finally returns the String
        return Str.toString();
    }
    public Iterator<Card> iterator() { // default iterator
        return new Iterator<Card>() {
            private DoubleNode<Card> current = top;

            public boolean hasNext() {
                return current != null; // returns a boolean of if there is a next element
            }
            public Card next() {
                Card card = (Card) current.data; // obtains the data of the current card
                current = current.next; // moves to the next element
                return card; // returns the card
            }
        };
    }

}


/*
*/