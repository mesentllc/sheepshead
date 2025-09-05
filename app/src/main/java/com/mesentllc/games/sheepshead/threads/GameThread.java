package com.mesentllc.games.sheepshead.threads;

import com.mesentllc.games.sheepshead.exceptions.GameException;
import com.mesentllc.games.sheepshead.models.Player;
import com.mesentllc.games.sheepshead.models.Table;
import com.mesentllc.games.sheepshead.service.DealService;

public class GameThread extends Thread {
	private boolean playAgain = true;
	private int gameMultiplier = 1;
	private Table table = null;
	private GameException gameException = null;
	
	private void dealTheCards() throws GameException {
		DealService dealService = new DealService();

		dealService.deal(table);
	}
	
	private void playHands() {
		// TODO Auto-generated method stub
	}
	
	private void playLeaster() {
		// TODO Auto-generated method stub
	}
	
	private void countTricks() {
		// TODO Auto-generated method stub
	}
	
	private void awardPoints(boolean leaster) {
		// TODO Auto-generated method stub
		
		// Reset the multiplier once we have scored the round(s)
		gameMultiplier = 1;
	}
	
	private boolean doublerSelected() {
		// TODO Auto-generated method stub
		return false;
	}
	
	private boolean blindPicked() {
		// TODO Auto-generated method stub
		return false;
	}

	public GameThread(Player player) throws GameException {
		table = new Table();
		table.setPlayer(player);
	}
	
	public GameException getGameException() {
		return gameException;
	}
	
	public void run() {
		while (playAgain) {
			try {
				dealTheCards();
				if (blindPicked()) {
					playHands();
					countTricks();
					awardPoints(false);
				}
				else {
					if (doublerSelected()) {
						gameMultiplier *= 2;
					}
					else {
						playLeaster();
						countTricks();
						awardPoints(true);
					}
				}
			}
			catch (GameException ge) {
				playAgain = false;
				gameException = ge;
				return;
			}
		}
	}
}
