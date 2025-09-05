package com.mesentllc.games.sheepshead.service;

import com.mesentllc.games.j2ee.sheepshead.models.Card;

public class PickingService {
	public static int getTrumpCount(Card[] hand) {
		int trumpCount = 0;
		
		for (Card card : hand) {
			if (card.isTrump()) {
				trumpCount++;
			}
		}
		return trumpCount;
	}
	
	public static int getFailPointCount(Card[] hand) {
		int pointCount = 0;
		
		for (Card card : hand) {
			if (!card.isTrump()) {
				pointCount += card.getValue();
			}
		}
		return pointCount;
	}
	
	public static int getFreeFailCount(Card[] hand) {
		int freeFailCount = 0;
		boolean[] failAce = new boolean[3];
		
		failAce[0] = failAce[1] = failAce[2] = false;
		for (Card card : hand) {
			if ("Ace".equals(card.getName())) {
				switch (card.getSuit()) {
					case CLUBS:
						failAce[0] = true;
						break;
					case SPADES:
						failAce[1] = true;
						break;
					case HEARTS:
						failAce[2] = true;
						break;
				}
			}
		}
		for (Card card : hand) {
			if ((!card.isTrump()) && (!"Ace".equals(card.getName()))) {
				switch (card.getSuit()) {
					case CLUBS:
						if (!failAce[0]) {
							freeFailCount++;
						}
						break;
					case SPADES:
						if (!failAce[1]) {
							freeFailCount++;
						}
						break;
					case HEARTS:
						if (!failAce[2]) {
							freeFailCount++;
						}
						break;
				}
			}
		}
		return freeFailCount;
	}
	
	public static int getTrumpPriority(Card[] hand) {
		int trumpPriority = 0;
		
		for (Card card : hand) {
			if (card.isTrump()) {
				trumpPriority += card.getPriority();
			}
		}
		return trumpPriority;
	}
	
	public static int getTrumpCount(boolean[] queens) {
		int queenCount = 0;
		
		for (boolean queen : queens) {
			if (queen) {
				queenCount += 1;
			}
		}
		return queenCount;
	}
	
	public static boolean[] getTrump(Card[] hand, String lookFor) {
		boolean[] trump = new boolean[4];
		
		trump[0] = trump[1] = trump[2] = trump[3] = false;
		if (lookFor != null) {
			for (Card card : hand) {
				if (lookFor.equals(card.getName())) {
					switch (card.getSuit()) {
						case CLUBS:
							trump[0] = true;
							break;
						case SPADES:
							trump[1] = true;
							break;
						case HEARTS:
							trump[2] = true;
							break;
						case DIAMONDS:
							trump[3] = true;
							break;
					}
				}
			}
		}
		return trump;
	}
	
	public static int guaranteedTricks(boolean[] trump) {
		int pointer = 0;
		
		while ((pointer < 4) && (trump[pointer])) {
			pointer++;
		}
		return pointer;
	}
	
	public static int trickRun(boolean[] queens, boolean[] jacks) {
		int pointer = 0;
		int runCount = 0;
		
		if (getTrumpCount(queens) > 0) {
			// First let's locate where the first queen is found.
			while ((pointer < 4) && (!queens[pointer])) {
				pointer++;
			}
			// Now iterate until we find a break in the queens.
			while ((pointer < 4) && (queens[pointer])) {
				pointer++;
				runCount++;
			}
			if ((pointer == 4) && (getTrumpCount(jacks) > 0)) {
				// Let's continue down the jacks, until a break is found.
				pointer = 0;
				while ((pointer < 4) && (jacks[pointer])) {
					pointer++;
					runCount++;
				}
			}
		}
		// If there are no queens - even if the hand has all four jacks, they could be all eaten up by the
		// outstanding queens - though chances are there is one sitting in the blind.  I am going to comment
		// out this block for now.
//		if (getTrumpCount(jacks) > 0) {
//			// First let's locate where the first jack is found.
//			while ((pointer < 4) && (!jacks[pointer])) {
//				pointer++;
//			}
//			// Now iterate until we find a break in the jacks.
//			while ((pointer < 4) && (jacks[pointer])) {
//				pointer++;
//				runCount++;
//			}
//		}
		return runCount;
	}
}
