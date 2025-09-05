package com.mesentllc.games.sheepshead.validators;


import com.mesentllc.games.sheepshead.exceptions.GameException;
import com.mesentllc.games.sheepshead.exceptions.InvalidCardException;
import com.mesentllc.games.sheepshead.exceptions.InvalidHandException;
import com.mesentllc.games.sheepshead.exceptions.TableNotFoundException;
import com.mesentllc.games.sheepshead.exceptions.TableNotFullyOccupiedException;
import com.mesentllc.games.sheepshead.models.Card;
import com.mesentllc.games.sheepshead.models.Player;
import com.mesentllc.games.sheepshead.models.Table;

public class HandValidator {
	private static boolean noValue(Card[] hand) throws GameException {
		boolean valueFound = false;
		
		if (hand == null) {
			throw new InvalidHandException();
		}
		for (Card card : hand) {
			if (card == null) {
				throw new InvalidCardException();
			}
			if (card.getValue() > 0) {
				valueFound = true;
				break;
			}
		}
		return !valueFound;
	}

	private static boolean noTrump(Card[] hand) throws GameException {
		boolean foundTrump = false;
		
		if (hand == null) {
			throw new InvalidHandException();
		}
		for (Card card : hand) {
			if (card == null) {
				throw new InvalidCardException();
			}
			if (card.isTrump()) {
				foundTrump = true;
				break;
			}
		}
		return !foundTrump;
	}
	
	// Since the rules state No Ace, Face, Trump or Schmear, I can reduce the
	// validation rule down to where if any card in the hand has a point value
	// or a trump card, the hand is valid - therefore it handles Queens (trump 
	// and 3 points,) Jacks (trump and 2 points,) Ace (ace and 11 points,)
	// 10s (schmear and 10 points,) Kings (face and 4 points,) Diamonds (trump.)
	public static boolean invalidHandFound(Table table) throws GameException {
		boolean invalid = false;
		Card[] hand;
		
		if (table == null) {
			throw new TableNotFoundException();
		}
		for (Player player : table.getPlayers()) {
			if (player == null) {
				throw new TableNotFullyOccupiedException();
			}
			hand = player.getHand();
			if (noValue(hand) && noTrump(hand)) {
				invalid = true;
				break;
			}
		}
		return invalid;
	}
}
