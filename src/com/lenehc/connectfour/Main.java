package com.lenehc.connectfour;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main extends Canvas implements Runnable {
	public static final int WIDTH = 640;
	public static final int HEIGHT = 480;
	
	public Render render;
	public Game game;
	public Handler handler;
	
	public Main() {
		setSize(WIDTH, HEIGHT);
		game = new Game();
		render = new Render(game);
		handler = new Handler(game);
		
		addMouseListener(handler);
		addKeyListener(handler);
	}
	
	public void update() {
		
	}
	
	public void render() {
		BufferStrategy bs = getBufferStrategy();
		if (bs == null) {
			createBufferStrategy(3);
			return;
		}
		
		
		Graphics g = bs.getDrawGraphics();
		g.setColor(Color.WHITE);
		g.fillRect(0, 0, getWidth(), getHeight());
		
		//Render code goes here
		render.render(g);
		
		g.dispose();
		bs.show();
		
	}
	
	public void start() {
		Thread thread = new Thread(this);
		thread.start();
	}
	
	public static void main(String[] args) {
		Main main = new Main();
		
		JFrame frame = new JFrame("Commect Four");
		JPanel panel = new JPanel(new BorderLayout());
		
		panel.add(main, 0);
		
		frame.setContentPane(panel);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		frame.setSize(frame.getWidth(), frame.getHeight());
		frame.setPreferredSize(frame.getSize());
		
		main.start();
	}

	public void run() {
		while (true) {
			update();
			render();
		}
	}

}
