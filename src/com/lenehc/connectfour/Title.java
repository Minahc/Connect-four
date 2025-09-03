package com.lenehc.connectfour;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class Title extends Menu {
	
	Button start;
	Button options;
	public void render(Graphics g) {
		g.setColor(Color.WHITE); 
		g.fillRect(0, 0, Main.WIDTH, Main.HEIGHT);
		g.setColor(Color.BLACK);
		g.setFont(new Font(g.getFont().getFontName(), Font.PLAIN, 30));
		if (start == null) start = new Button(Render.boardWidth/2-g.getFontMetrics().stringWidth("Start")/2, Render.boardHeight/3-g.getFontMetrics().getHeight(), g.getFontMetrics().stringWidth("Start"), g.getFontMetrics().getHeight());
		g.drawString("Start", Render.boardWidth/2-g.getFontMetrics().stringWidth("Start")/2, Render.boardHeight/3);
		
		if (options == null) options = new Button(Render.boardWidth/2-g.getFontMetrics().stringWidth("Options")/2, Render.boardHeight/2-g.getFontMetrics().getHeight(), g.getFontMetrics().stringWidth("Options"), g.getFontMetrics().getHeight());
		g.drawString("Options", Render.boardWidth/2-g.getFontMetrics().stringWidth("Options")/2, Render.boardHeight/2);
	}

	@Override
	public void click(int x, int y) {
		if (start.isClicked(x, y)) {
			Render.menu = new PlayerMenu();
			System.out.println("Hello");
		} else if (options.isClicked(x, y)) {
			//TODO: Add and show options menu
		}
	}
}
