package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.*;

import javax.swing.JPanel;
import javax.swing.Timer;

public class MyPanel extends JPanel implements ActionListener{
	
	private static final long serialVersionUID = 1L;
	
	final int originalTileSize = 16;
	final int scale = 3;
	final int tileSize = originalTileSize * scale;
	
	final int panelWidth = 400;
	final int panelHeight = 400;
	Timer timer;
	
	//for rectangle
	int xVelocity = 10;
	int yVelocity = 1;
	int xPos = 0;
	int yPos = 0;
	//for oval/circle
	int xOvalVelocity = 20;
	int yOvalVelocity = 1;
	int xPosOval = 0;
	int yPosOval = 0;
	
	
	MyPanel(){
		
		this.setPreferredSize(new Dimension(panelWidth, panelHeight));
		this.setBackground(Color.BLACK);
		this.setDoubleBuffered(true);
		timer = new Timer(500, this);
		timer.start();
		
	}
	
	public void paint(Graphics g) {
		
		super.paint(g);
		
		//for the rectangle
		Graphics2D g2D = (Graphics2D) g;
		Graphics2D g2D2 = (Graphics2D)g;
		
		g2D.setColor(Color.red);//colors the rectangle
		
		g2D.fillRect(xPos, yPos, tileSize, tileSize);
		
		//for the oval
		g2D2.setColor(Color.blue);
		
		g2D2.fillOval(xPosOval, yPosOval + 50, tileSize, tileSize);
		
		g2D.dispose();
		g2D2.dispose();
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		//if statement for rectangle
		if(xPos >= panelWidth - tileSize || xPos <0 ) {
			xVelocity = xVelocity * -1;
		}
		xPos = xPos + xVelocity;
		
		if(yPos >= panelWidth - tileSize || yPos < 0) {
			yVelocity = yVelocity *-1;
		}
		yPos = yPos + yVelocity;
		
		//////////////////////////////////////////////////
		//if statements for oval/circle
		if(xPosOval >= panelWidth - tileSize || xPosOval < 0) {
			xOvalVelocity = xOvalVelocity * -1;
		}
		xPosOval = xPosOval + xOvalVelocity;
		
		if(yPosOval >= panelWidth - tileSize || yPosOval < 0) {
			yOvalVelocity = yOvalVelocity *-1;
		}
		yPosOval = yPosOval + yOvalVelocity;
		
		repaint();
		
	}
}
