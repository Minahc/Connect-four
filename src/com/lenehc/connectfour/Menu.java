package com.lenehc.connectfour;

import java.awt.Graphics;

public abstract class Menu {
	public abstract void render(Graphics g);
	
	public abstract void click(int x, int y);
}
