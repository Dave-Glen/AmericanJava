package swing;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TwingExample {

	public static void main(String[] args) {
		
		JFrame frame = new JFrame("My First GUI");
		frame.setSize(280, 300);
		
		JLabel label = new JLabel("Hello");
		JTextField textField  = new JTextField("New text");
		
		JButton button1 = JButton("1.Button");
		JButton button2 = JButton("2.Button");
		JButton button3 = JButton("3.Button");
		
		JPanel panel = new JPanel();
		
		panel.add(button1);
		panel.add(button2);
		panel.add(button3);
		panel.add(label);
		panel.add(textField);
		
		//adding panel to frame
		frame.add(panel);
		
		frame.show();
		
	}

	private static JButton JButton(String string) {
		
		return null;
	}

}
