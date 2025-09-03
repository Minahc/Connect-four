package com.lenehc.connectfour;

public class Chip {
	public int state = -1;
	public boolean winningChip;
	
	public void makeEnemy() {
		state = 1;
	}
	
	public void makePlayer() {
		state = 0;
	}
	
	public void reset() {
		state = -1;
		winningChip = false;
	}
	
	
	public boolean isEnemy() {
		return state == 0;
	}
	
	public boolean isWinningChip() {
		return winningChip;
	}
}
