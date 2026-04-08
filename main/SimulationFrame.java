package main;

import javax.swing.JFrame;

public class SimulationFrame extends JFrame{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	SimulationPanel simPanel;
	
	SimulationFrame(){
		simPanel = new SimulationPanel();
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.add(simPanel);
		this.pack();
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

}
