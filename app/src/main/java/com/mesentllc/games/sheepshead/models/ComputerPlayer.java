package com.mesentllc.games.sheepshead.models;

import com.mesentllc.games.j2ee.sheepshead.enums.ExperienceLevel;
import com.mesentllc.games.j2ee.sheepshead.enums.Traits;
import com.mesentllc.games.j2ee.sheepshead.service.PickingService;

public class ComputerPlayer extends Player {
	private ExperienceLevel experience;
	private Traits trait;

	public ComputerPlayer() {
		super();
		computer = true;
	}
	
	public ComputerPlayer(String name) {
		super(name);
		computer = true;
	}
	
	public boolean wantsToPick() {
		boolean pick = false;
		int trumpCount;
		int failPointCount;
		int freeFailCount;
		int trumpPriority;
		int queenCount;
		int minimumPointsForeseen;
		boolean[] queens;
		boolean[] jacks;
		
		if (trait == Traits.ALWAYSPICKS) {
			return true;
		}
		failPointCount = PickingService.getFailPointCount(hand);
		freeFailCount = PickingService.getFreeFailCount(hand);
		trumpPriority = PickingService.getTrumpPriority(hand);
		// Picking rule 1: If the hand contains at least the two top queens and points, PICK!
		if ((trumpPriority >= 175) & (failPointCount > 0)) {
			pick = true;
		}
		queens = PickingService.getTrump(hand, "Queen");
		jacks = PickingService.getTrump(hand, "Jack");
		queenCount = PickingService.getTrumpCount(queens);
		trumpCount = PickingService.getTrumpCount(hand);
		// Picking rule 2: If the hand contains at least the two queens, another trump and points, PICK!
		if ((queenCount > 1) & (trumpCount > 2) & (failPointCount > 0)) {
			pick = true;
		}
		// Picking rule 3: If the hand contains at least a queen, three other trump and points, PICK!
		if ((queenCount > 0) & (trumpCount > 3) & (failPointCount > 0)) {
			pick = true;
		}
		// Picking rule 4: If the hand contains five trump, PICK!
		if (trumpCount > 4) {
			pick = true;
		}
		// Picking rule 5: If the hand has all four queens, PICK!
		if (PickingService.guaranteedTricks(queens) == 4) {
			pick = true;
		}
		// Picking rule 6: If you can foresee schneider (can bury a large amount of points, or have the
		// queens to take sufficient tricks, PICK!
		if (((PickingService.guaranteedTricks(queens)  * 3) + failPointCount) > 21) {
			pick = true;
		} 
		// Picking rule 6: If you can foresee schneider (can bury a large amount of points, or have the
		// queens to take sufficient tricks, PICK!
		if (PickingService.trickRun(queens, jacks) > 4) {
			pick = true;
		} 
		// Don't forget about being on the last position has increase chances that trump are in the blind - 
		// unless that are all maurers! 
		return false;
	}
}
