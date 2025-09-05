package com.mesentllc.games.sheepshead.factories;

import com.mesentllc.games.sheepshead.enums.Suit;
import com.mesentllc.games.sheepshead.models.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeckFactory {
    private static final String cardNames[] = {"Queen","Jack","Ace","Ten","King","Nine","Eight","Seven"};
    private static final int cardValues[] = {3,2,11,10,4,0,0,0};
    private static final int cardPriorities[] = {25,6,5,4,3,2,1,0};
    
    public static Card[] getDeck() {
    	return getDeck(true);
    }

    public static Card[] getDeck(boolean shuffle) {
        List<Card> cards = new ArrayList<Card>(32);
        Card[] deck = new Card[32];
        int index;
		int multiplier = 4;
		int pointer = 0;
		
        for (Suit suit : Suit.values()) {
            index = 0;
            for (String name : cardNames) {
				if (("Queen".equals(name)) || ("Jack".equals(name))) {
					cards.add(new Card(name, suit, cardValues[index], cardPriorities[index] * multiplier));
				}
				else {
					cards.add(new Card(name, suit, cardValues[index], cardPriorities[index]));
				}
				index++;
            }
			multiplier--;
        }
		if (shuffle) {
			Collections.shuffle(cards);
		}
		for (Card card : cards) {
			deck[pointer++] = card;
		}
        return deck;
    }
}
