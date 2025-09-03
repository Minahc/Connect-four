package com.lenehc.connectfour;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class PlayerMenu extends Menu {

	Button twoPlayer;
	Button singlePlayer;
	@Override
	public void render(Graphics g) {
		g.setColor(Color.WHITE); 
		g.fillRect(0, 0, Main.WIDTH, Main.HEIGHT);
		g.setColor(Color.BLACK);
		g.setFont(new Font(g.getFont().getFontName(), Font.PLAIN, 30));
		if (twoPlayer == null) twoPlayer = new Button(Render.boardWidth/2-g.getFontMetrics().stringWidth("twoPlayer")/2, Render.boardHeight/3-g.getFontMetrics().getHeight(), g.getFontMetrics().stringWidth("twoPlayer"), g.getFontMetrics().getHeight());
		g.drawString("twoPlayer", Render.boardWidth/2-g.getFontMetrics().stringWidth("twoPlayer")/2, Render.boardHeight/3);
		
		if (singlePlayer == null) singlePlayer = new Button(Render.boardWidth/2-g.getFontMetrics().stringWidth("singlePlayer")/2, Render.boardHeight/2-g.getFontMetrics().getHeight(), g.getFontMetrics().stringWidth("singlePlayer"), g.getFontMetrics().getHeight());
		g.drawString("singlePlayer", Render.boardWidth/2-g.getFontMetrics().stringWidth("singlePlayer")/2, Render.boardHeight/2);
	}

	@Override
	public void click(int x, int y) {
		if (singlePlayer.isClicked(x, y)) {
			//TODO: Start single player game
			Render.menu = null;
			Game.GAME_MODE = gameMode.SINGLE_PLAYER;
		} else if (twoPlayer.isClicked(x, y)) {
			//TODO: Start two player game
			Render.menu = null;
			Game.GAME_MODE = gameMode.MULTIPLAYER;
		}
		
	}

}
