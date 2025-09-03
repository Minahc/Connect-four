package com.lenehc.connectfour;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Handler implements MouseListener, KeyListener {
	
	public Game game;
	int i = 0;
	
	public Handler(Game game) {
		this.game = game;
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		
		if (Render.menu == null) {
			if(Game.GAME_MODE == gameMode.MULTIPLAYER) {
				if (i++%2 == 0) {
					game.setPlayer(e.getX());
				} else {
					game.setEnemy(e.getX());
				}
			} else if (Game.GAME_MODE == gameMode.SINGLE_PLAYER) {
				game.setPlayer(e.getX());
			}
		} else {
			Render.menu.click(e.getX(), e.getY());
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_R) game.reset();
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}
