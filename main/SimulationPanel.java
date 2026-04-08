package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JPanel;
import javax.swing.Timer;

public class SimulationPanel extends JPanel implements ActionListener{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8814698634764389831L;

	
	final int originalTileSize = 16;
	final int scale = 3;
	
	final int tileSize = originalTileSize * scale;
	final int maxScreenColumn = 16;
	final int maxScreenRow = 12;
	final int screenWidth = tileSize * maxScreenColumn;//768 px
	final int screenHeight = tileSize * maxScreenRow;//576 px
	
	//int fps = 60;
	
	Timer simTime;
	
	//particle position
	int xPosition = 0;
	int yPosition = 0;
	int xVelocity = 1;
	int yVelocity = 1;
	
	//private int newParticleY;
	
	SimulationPanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.BLACK);
		this.setDoubleBuffered(true);//improves rendering performance
		this.setFocusable(true);
		simTime = new Timer (10, this);
		simTime.start();
	}
	
	public void run() {
		
	}
	
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		g2.setColor(Color.white);
		
		g2.fillRect(xPosition, yPosition, tileSize, tileSize);
		
		g2.dispose();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(xPosition >= screenWidth - tileSize || xPosition < 0) {
			xVelocity = xVelocity * -1;
		}
		xPosition = xPosition + xVelocity;
		repaint();
	}

}
