import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame{

	
	public Main () {
		super("Rpg Game");
		setSize(Toolkit.getDefaultToolkit().getScreenSize().width, Toolkit.getDefaultToolkit().getScreenSize().height);

		Game play = new Game();
		((Component) play).setFocusable(true);
		
		Color RoyalBlue = new Color(7,0,51);
		
		
		setBackground(RoyalBlue);
		
		
		getContentPane().add(play);
		
		setVisible(true);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e)
			{
				play.createFile();
				play.readFile();
			}
			@Override
			public void windowClosing(WindowEvent e){
				play.writeFile(getName());
				System.exit(0);
			}
		});
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	

	public static void main(String[] args) {
		Main run = new Main();
		

	}


}
