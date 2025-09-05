package com.mesentllc.games.sheepshead.enums;

public enum Suit {
	CLUBS, SPADES, HEARTS, DIAMONDS;

	public String toString() {
		String s = super.toString();
		return s.substring(0,1) + s.substring(1).toLowerCase();
	}
}
