package com.gradescope.hw4;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class TestHW4 {

    @Test
    public void testCardConstructorAndGetters() {
        Card c1 = new Card("Q", "\u2660");
        assertEquals("Q", c1.getRank());
        assertEquals("\u2660", c1.getSuit());
        Card c2 = new Card("5", "\u2666");
        assertEquals("5", c2.getRank());
        assertEquals("\u2666", c2.getSuit());
    }

    @Test
    public void testToStringAndEquals() {
        Card c1 = new Card("Q", "\u2666");
        Card c2 = new Card("5", "\u2666");
        assertEquals("Q\u2666", c1.toString());
        assertEquals("5\u2666", c2.toString());
        Card c3 = new Card("5", "\u2666");
        assertFalse(c1.equals(c3));
        assertTrue(c2.equals(c3));
        assertTrue(c1.equals(c1));
    }

    @Test
    public void testDeck1() {
        Card[] deck1 = new Card[52];
        int k = 0;
        for (String suit : new String[]{"\u2665", "\u2666", "\u2663", "\u2660"}) {
            for (String rank : new String[]{"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}) {
                deck1[k] = new Card(rank, suit);
                k++;
            }
        }

        Deck deck = new Deck();
        assertEquals(Arrays.toString(deck1), deck.toString());
        assertEquals(52, deck.getSize());
    }

    @Test
    public void testDeckArrayConstructor() {
        Card[] deck1 = new Card[52];
        int k = 0;
        for (String suit : new String[]{"\u2665", "\u2666", "\u2663", "\u2660"}) {
            for (String rank : new String[]{"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}) {
                deck1[k] = new Card(rank, suit);
                k++;
            }
        }
        Card[] deck2 = new Card[15];
        for (int i = 0; i < 15; i++) {
            deck2[i] = deck1[3 * i + 1];
        }
        Deck deck = new Deck(deck2);
        assertEquals(Arrays.toString(deck2), deck.toString());
        assertEquals(deck2.length, deck.size());
    }

    @Test
    public void testTopToLastIterator1() {
        Card[] deck1 = new Card[52];
        int k = 0;
        for (String suit : new String[]{"\u2665", "\u2666", "\u2663", "\u2660"}) {
            for (String rank : new String[]{"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}) {
                deck1[k] = new Card(rank, suit);
                k++;
            }
        }
        Deck deck = new Deck();
        k = 0;
        for (Card c : deck) {
            assertEquals(deck1[k], c);
            k++;
        }
    }

    @Test
    public void testBackwardsIterator1() {
        Card[] deck1 = new Card[52];
        int k = 0;
        for (String suit : new String[]{"\u2665", "\u2666", "\u2663", "\u2660"}) {
            for (String rank : new String[]{"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}) {
                deck1[k] = new Card(rank, suit);
                k++;
            }
        }
        Deck deck = new Deck();
        k = 51;
        BackwardsIterator itr = new BackwardsIterator(deck);
        while (itr.hasNext()) {
            Card c = itr.next();
            assertEquals(deck1[k], c);
            k--;
        }
    }

    @Test
    public void testSuitIterator1() {
        Card[] deck1 = new Card[13];
        int k = 0;
        for (String rank : new String[]{"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}) {
            deck1[k] = new Card(rank, "\u2665");
            k++;
        }
        Deck deck = new Deck();
        SuitIterator itr = new SuitIterator(deck, "\u2665");
        String s = "[";
        while (itr.hasNext()) {
            Card c = itr.next();
            s = s + c.toString();
            if (itr.hasNext()) {
                s = s + ", ";
            }
        }
        s = s + "]";
        assertEquals(Arrays.toString(deck1), s);
    }
}

