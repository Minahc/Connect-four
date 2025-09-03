package com.lenehc.connectfour;

public class Button {
	public int buttonX;
	public int buttonY;
	public int buttonHeight;
	public int buttonWidth;
	
	public Button(int buttonX, int buttonY, int buttonWidth, int buttonHeight) {
		this.buttonX = buttonX;
		this.buttonY = buttonY;
		this.buttonHeight = buttonHeight;
		this.buttonWidth = buttonWidth;
	}
	
	public boolean isClicked(int x, int y) {
		if (x > buttonX && x < buttonX + buttonWidth && y > buttonY && y < buttonY + buttonHeight) {
			return true;
		}
		
		return false;
	}
}
