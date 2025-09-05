package com.mesentllc.games.sheepshead.models;

import com.mesentllc.games.sheepshead.enums.Suit;

public class Card {
    private String name;
    private Suit suit;
    private int priority;
    private int value;

	public Card(String name, Suit suit, int value, int priority) {
		this.name = name;
		this.suit = suit;
		this.value = value;
		this.priority = priority;
	}
	
	public boolean isTrump() {
		return ("Queen".equals(name) || "Jack".equals(name) || 
				Suit.DIAMONDS.equals(suit));
	}
	
    public String getName() {
        return name;
    }

    public Suit getSuit() {
        return suit;
    }

    public int getPriority() {
        return priority;
    }

    public int getValue() {
        return value;
    }
    
    public String toString() {
    	return "Name: " + name + " of " + suit + "\n" +
    		   "Priority: " + priority + "\n" +
    		   "Value: " + value;
    }
}
