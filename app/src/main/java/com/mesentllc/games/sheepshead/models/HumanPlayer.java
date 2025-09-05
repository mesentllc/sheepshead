package com.mesentllc.games.sheepshead.models;

public class HumanPlayer extends Player {

	public HumanPlayer() {
		super();
		computer = false;
	}
	
	public HumanPlayer(String name) {
		super(name);
		computer = false;
	}

	@Override
	public boolean wantsToPick() {
		// TODO Auto-generated method stub
		return false;
	}
	
}
