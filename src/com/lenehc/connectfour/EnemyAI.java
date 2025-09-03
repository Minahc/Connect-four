package com.lenehc.connectfour;

public class EnemyAI {
	private Game game;

	public EnemyAI(Game game) {
		this.game = game;
	}
	
	public void startAI() {
		new Thread() {
			public void run() {
				byte[] weights = new byte[7];
		
				for (int x = 0; x < 7; x++) {
					for (int y = 5; y >= 0; y--) {
						if (game.getChip(x, y).state == -1) {
				
							if (closeToEnemy(x, y)) {
								weights[x] += 1; 
							}
							
							if (winSpace(x, y)) {
								weights[x] += 2;
							}
							
							if (loseSpace(x, y)) {
								weights[x] += Byte.MAX_VALUE - 10;
							}
							
							break;
						}
					}
				}
				
				int index = -1;
				byte max = Byte.MIN_VALUE;
				
				for (int i = 0; i < weights.length; i++) {
					if (weights[i] > max) {
						max = weights[i];
						index = i;
					}
				}
				
				game.setEnemy(index);
			}
		}.start();
	}
	
	public boolean closeToEnemy(int x, int y) {
		for (int xx = -1; xx <= 1; xx++) {
			for (int yy = -1; yy <= 1; yy++) {
				if (game.getChip(x+xx, y+yy) != null && game.getChip(x+xx, y+yy).state == 0) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	public boolean winSpace(int x, int y) {
		for (int xx = -1; xx <= 1; xx++) {
			for (int yy = -1; yy <= 1; yy++) {
				if (game.getChip(x+xx, y+yy) != null && game.getChip(x+xx, y+yy).state == 1) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	public boolean loseSpace(int x, int y) {
		
		if (checkEnemy(x, y+3, x, y) && checkEnemy(x, y+2, x, y) && checkEnemy(x, y+1, x, y)) return true;
		
		for (int i = 0; i < 4; i++) {
			if (checkEnemy(x-3+i, y, x, y) && checkEnemy(x-2+i, y, x, y) && checkEnemy(x+i-1, y, x, y) && checkEnemy(x+i, y, x, y)) {
				return true;
			}
			
			if (checkEnemy(x-3+i, y+3-i, x, y) && checkEnemy(x-2+i, y+2-i, x, y) && checkEnemy(x-1+i, y+1-i, x, y) && checkEnemy(x+i, y-i, x, y)) {
				return true;
			}
			
			if (checkEnemy(x+3-i, y+3-i, x, y) && checkEnemy(x+2-i, y+2-i, x, y) && checkEnemy(x+1-i, y+1-i, x, y) && checkEnemy(x-i, y-i, x, y)) {
				return true;
			}
			
		}
		
		return false;
	}
	
	public boolean checkEnemy(int x, int y, int posX, int posY) {
		 return (game.getChip(x, y) != null && game.getChip(x, y).isEnemy()) || (posX == x && posY == y);
		
	}
}
