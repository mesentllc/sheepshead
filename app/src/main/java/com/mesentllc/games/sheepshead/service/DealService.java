package com.mesentllc.games.sheepshead.service;


import com.mesentllc.games.sheepshead.exceptions.GameException;
import com.mesentllc.games.sheepshead.exceptions.TableNotFoundException;
import com.mesentllc.games.sheepshead.exceptions.TableNotFullyOccupiedException;
import com.mesentllc.games.sheepshead.factories.DeckFactory;
import com.mesentllc.games.sheepshead.models.Card;
import com.mesentllc.games.sheepshead.models.Player;
import com.mesentllc.games.sheepshead.models.Table;
import com.mesentllc.games.sheepshead.validators.HandValidator;

public class DealService {
	private int cardPointer;
	
	private void deal3ToPlayers(Table table, Card[] deck) throws GameException {
		int dealingTo = table.getLeadPosition();
		Player player;

		for (int pos=0; pos < 5; pos++) {
			dealingTo = (++dealingTo % 5);
			player = table.getPlayer(dealingTo);
			if (player == null) {
				throw new TableNotFullyOccupiedException();
			}
			for (int counter=0; counter < 3; counter++) {
				player.addCardToHand(deck[cardPointer++]);
			}
		}
	}
	
	private void deal2ToBlind(Table table, Card[] deck) throws GameException {
		for (int counter=0; counter < 2; counter++) {
			table.addCardToBlind(deck[cardPointer++]);
		}
	}

	public void deal(Table table) throws GameException {
		Card[] deck;
		int dealer;
		boolean dealTheCards = true;
		
		if (table == null) {
			throw new TableNotFoundException();
		}
		while (dealTheCards) {
			deck = DeckFactory.getDeck();
			cardPointer = 0;
			dealer = table.getDealersPosition();
			table.setLeadPosition((dealer + 1) % 5);
			deal3ToPlayers(table, deck);
			deal2ToBlind(table, deck);
			deal3ToPlayers(table, deck);
			dealTheCards = HandValidator.invalidHandFound(table);
		}
	}
}
