package com.lenehc.connectfour;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class Render {
	public static int boardWidth = Main.WIDTH-20;
	public static int boardHeight = Main.HEIGHT-20;
	
	public int boardPosX = (Main.WIDTH-boardWidth)/2;
	public int boardPosY = (Main.HEIGHT-boardHeight)/2;
	
	public static int circleSize = 50;
	
	public static int winningPlayer = -1;
	
	public Game game;
	public static Menu menu = new Title();
	
	public Render(Game game) {
		this.game = game;
	}

	public void render(Graphics g) {
		if (menu != null) {
			menu.render(g);
			return;
		}
		g.setColor(Color.CYAN);
		g.fillRect(boardPosX, boardPosY, boardWidth, boardHeight);
		
		for (int y = 0; y < 6; y++) {
			for (int x = 0; x < 7; x++) {
				switch (game.chips[x+y*7].state) {
				case -1:
					g.setColor(Color.WHITE);
					break;
					
				case 0:
					g.setColor(Color.BLUE);
					break;
					
				case 1:
					g.setColor(Color.RED);
					break;
				}
				
				if (game.getChip(x, y).isWinningChip()) g.setColor(new Color(0xD4AF37));
				
				g.fillOval(boardPosX+(int) ((boardWidth/7)*(x+0.5))-circleSize/2, boardPosY+(int) ((boardHeight/6)*(y+0.5))-circleSize/2, circleSize, circleSize);
			}
		}
		
		if (winningPlayer == 0) {
			g.setColor(Color.BLACK);
			g.setFont(new Font(g.getFont().getFontName(), Font.PLAIN, 100));
			g.drawString("Player 1 wins", boardWidth/2-g.getFontMetrics().stringWidth("Player 1 wins")/2, boardHeight/2);
		} else if (winningPlayer == 1) {
			g.setColor(Color.BLACK);
			g.setFont(new Font(g.getFont().getFontName(), Font.PLAIN, 100));
			g.drawString("Player 2 wins", boardWidth/2-g.getFontMetrics().stringWidth("Player 2 wins")/2, boardHeight/2);
		} 
		
	}
}
