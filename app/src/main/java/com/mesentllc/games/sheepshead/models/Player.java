package com.mesentllc.games.sheepshead.models;

import com.mesentllc.games.j2ee.sheepshead.exceptions.GameException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.HandOverflowException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.InvalidCardException;

public abstract class Player {
	Card[] hand;
	String name;
	int pointsCollected;
	boolean computer;
	
	public Player() {
		hand = new Card[6];
	}

	public Player(String name) {
		this.name = name;
		hand = new Card[6];
	}

	public abstract boolean wantsToPick();

	public Card[] getHand() {
		return hand;
	}

	public void addCardToHand(Card card) throws GameException {
		int pointer = 0;
		boolean cardAdded = false;
		
		if (card == null) {
			throw new InvalidCardException();
		}
		while ((!cardAdded) && (pointer < 6)) {
			if (hand[pointer] == null) {
				hand[pointer] = card;
				cardAdded = true;
			}
			pointer++;
		}
		if (!cardAdded) {
			throw new HandOverflowException();
		}
	}

	public String getName() {
		return name;
	}

	public boolean isComputer() {
		return computer;
	}

	public int getPointsCollected() {
		return pointsCollected;
	}

	public void setPointsCollected(int pointsCollected) {
		this.pointsCollected = pointsCollected;
	}
}
