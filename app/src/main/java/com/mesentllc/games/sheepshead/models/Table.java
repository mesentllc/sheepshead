package com.mesentllc.games.sheepshead.models;

import com.mesentllc.games.j2ee.sheepshead.enums.GameType;
import com.mesentllc.games.j2ee.sheepshead.enums.Suit;
import com.mesentllc.games.j2ee.sheepshead.exceptions.BlindOverflowException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.GameException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.InvalidCardException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.InvalidPlayerException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.InvalidPositionException;
import com.mesentllc.games.j2ee.sheepshead.exceptions.TableFullException;

public class Table {
	private Player[] players;
	private Card[] blind;
	private Card calledCard;
	private Suit suitLead;
	private int dealersPosition;
	private int pickersPosition;
	private int partnersPosition;
	private int leadPosition;
	private GameType gameType;
	
	private void populateTable() {
		// Create a table full of computer players - we'll have the user
		// select where they want to sit, before we start play.  We may want 
		// to name the players at some later time.
		for (int pointer = 0; pointer < 5; pointer++) {
			players[pointer] = new ComputerPlayer();
		}
	}
	
	public Table() {
		dealersPosition = 0;
		pickersPosition = -1;
		partnersPosition = -1;
		leadPosition = 1;
		gameType = GameType.STANDARD;
		players = new Player[5];
		blind = new Card[2];
		populateTable();
	}
	
	public Player getPlayer(int playerPosition) throws InvalidPositionException {
		if ((playerPosition > -1) && (playerPosition < 5)) {
			return players[playerPosition];
		}
		else {
			throw new InvalidPositionException();
		}
	}
	
	public Player[] getPlayers() {
		return players;
	}
	
	public void setPlayer(Player player) throws GameException {
		int pointer = 0;
		boolean playerAdded = false;
		
		if (player == null) {
			throw new InvalidPlayerException();
		}
		while ((!playerAdded) && (pointer < 5)) {
			if ((players[pointer] == null) ||
				((players[pointer].isComputer()) && (!player.isComputer()))) {
				players[pointer] = player;
				playerAdded = true;
			}
			pointer++;
		}
		if (!playerAdded) {
			throw new TableFullException();
		}
	}

	public void setPlayer(Player player, int pointer) throws GameException {
		boolean playerAdded = false;
		
		if (player == null) {
			throw new InvalidPlayerException();
		}
		if ((pointer > -1) && (pointer < 5) && 
			((players[pointer] == null) || (players[pointer].isComputer()))) {
			players[pointer] = player;
			playerAdded = true;
		}
		if (!playerAdded) {
			throw new InvalidPositionException();
		}
	}

	public void removePlayer(int pointer) throws InvalidPositionException {
		Player player;
		
		player = getPlayer(pointer);
		if (!player.isComputer()) { 
			players[pointer] = new ComputerPlayer();
		}
		else {
			throw new InvalidPositionException();
		}
	}
	
	public Card[] getBlind() {
		return blind;
	}

	public void addCardToBlind(Card card) throws GameException {
		int pointer = 0;
		boolean cardAdded = false;
		
		if (card == null) {
			throw new InvalidCardException();
		}
		while ((!cardAdded) && (pointer < 2)) {
			if (blind[pointer] == null) {
				blind[pointer] = card;
				cardAdded = true;
			}
			pointer++;
		}
		if (!cardAdded) {
			throw new BlindOverflowException();
		}
	}

	public Card getCalledCard() {
		return calledCard;
	}

	public void setCalledCard(Card calledCard) {
		this.calledCard = calledCard;
	}

	public Suit getSuitLead() {
		return suitLead;
	}

	public void setSuitLead(Suit suitLead) {
		this.suitLead = suitLead;
	}

	public int getDealersPosition() {
		return dealersPosition;
	}

	public void setDealersPosition(int dealersPosition) {
		this.dealersPosition = dealersPosition;
	}

	public int getPickersPosition() {
		return pickersPosition;
	}

	public void setPickersPosition(int pickersPosition) {
		this.pickersPosition = pickersPosition;
	}

	public int getPartnersPosition() {
		return partnersPosition;
	}

	public void setPartnersPosition(int partnersPosition) {
		this.partnersPosition = partnersPosition;
	}

	public int getLeadPosition() {
		return leadPosition;
	}

	public void setLeadPosition(int leadPosition) {
		this.leadPosition = leadPosition;
	}

	public GameType getGameType() {
		return gameType;
	}

	public void setGameType(GameType gameType) {
		this.gameType = gameType;
	}
}
