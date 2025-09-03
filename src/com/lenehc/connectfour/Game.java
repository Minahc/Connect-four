package com.lenehc.connectfour;

public class Game {
	public Chip[] chips = new Chip[7*6];
	public static gameMode GAME_MODE;
	public boolean playerTurn = true;
	public EnemyAI enemy;
	
	public Game() {
		for (int i = 0; i < chips.length; i++) {
			chips[i] = new Chip();
		}
		
		enemy = new EnemyAI(this);
	}
	
	public void setPlayer(int x) {
		if (!playerTurn || Render.winningPlayer != -1) return;
		
		int chipX = x/(Render.boardWidth/7);
		for (int y = 5; y >= 0; y--) {
			if (getChip(chipX, y).state == -1) {
				getChip(chipX, y).makePlayer();
				playerTurn = false;
				if (GAME_MODE == gameMode.SINGLE_PLAYER) enemy.startAI();
				win();
				break;
			}
		}
	}
	
	public void setEnemy(int x) {
		if (playerTurn || Render.winningPlayer != -1) return;
		
		for (int y = 5; y >= 0; y--) {
			if (getChip(x, y).state == -1) {
				getChip(x, y).makeEnemy();
				playerTurn = true;
				win();
				break;
			}
		}
	}
	
	public void win() {
		for (int x = 0; x < 7; x++) {
			for (int y = 0; y < 6; y++) {
				if (getChip(x, y).state == -1) continue;
				
				if (getChip(x+1, y) != null && getChip(x+2, y) != null && getChip(x+3, y) != null && getChip(x, y).state == getChip(x+1, y).state && getChip(x, y).state == getChip(x+2, y).state && getChip(x, y).state == getChip(x+3, y).state) {
					getChip(x, y).winningChip = true;
					getChip(x+1, y).winningChip = true;
					getChip(x+2, y).winningChip = true;
					getChip(x+3, y).winningChip = true;
					Render.winningPlayer = getChip(x, y).state;
					
				}

				if (getChip(x+1, y+1) != null && getChip(x+2, y+2) != null && getChip(x+3, y+3) != null && getChip(x, y).state == getChip(x+1, y+1).state && getChip(x, y).state == getChip(x+2, y+2).state && getChip(x, y).state == getChip(x+3, y+3).state) {
					getChip(x, y).winningChip = true;
					getChip(x+1, y+1).winningChip = true;
					getChip(x+2, y+2).winningChip = true;
					getChip(x+3, y+3).winningChip = true;
					Render.winningPlayer = getChip(x, y).state;
				}

				if (getChip(x, y+1) != null && getChip(x, y+2) != null && getChip(x, y+3) != null && getChip(x, y).state == getChip(x, y+1).state && getChip(x, y).state == getChip(x, y+2).state && getChip(x, y).state == getChip(x, y+3).state) {
					getChip(x, y).winningChip = true;
					getChip(x, y+1).winningChip = true;
					getChip(x, y+2).winningChip = true;
					getChip(x, y+3).winningChip = true;
					Render.winningPlayer = getChip(x, y).state;
				}

				if (getChip(x-1, y+1) != null && getChip(x-2, y+2) != null && getChip(x-3, y+3) != null && getChip(x, y).state == getChip(x-1, y+1).state && getChip(x, y).state == getChip(x-2, y+2).state && getChip(x, y).state == getChip(x-3, y+3).state) {
					getChip(x, y).winningChip = true;
					getChip(x-1, y+1).winningChip = true;
					getChip(x-2, y+2).winningChip = true;
					getChip(x-3, y+3).winningChip = true;
					Render.winningPlayer = getChip(x, y).state;
				}
			}
		}
	}
	
	public Chip getChip(int x, int y) {
		if (x >= 7 || x < 0 || y >= 6 || y < 0) return null;
		
		return chips[x+y*7];
	}
	
	public void reset() {
		Render.winningPlayer = -1;
		
		for (int i = 0; i < chips.length; i++) {
			chips[i].reset();
		}
	}
}

enum gameMode {
	SINGLE_PLAYER,
	MULTIPLAYER,
	
}
