package calculator;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class calculator implements ActionListener {
	
	JLabel displaylaybel;
	JLabel text;
	JButton oneButton;
	JButton twoButton;
	JButton threeButton;
	JButton fourButton;
	JButton fiveButton;
	JButton sixButton;
	JButton sevenButton;
	JButton eightButton;
	JButton nineButton;
	JButton zeroButton;
	JButton dotButton;
	JButton equalButton;
	JButton addButton;
	JButton subButton;
	JButton mulButton;
	JButton divButton;
	JButton persantage;
	JButton clearButton;
	JButton deleteButton;
	JButton doublezero;
	
	boolean isOperatorClick=false;
	String oldValue,newValue;
	float result;
	char operator ;
	
	
	public calculator() {
		// TODO Auto-generated constructor stub
		JFrame jf=new JFrame("calculator");
		jf.setLayout(null);
		jf.setSize(400,600);
		jf.setLocation(300,200);
		jf.setVisible(true);
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		text = new JLabel("CALCULATOR");
		text.setBounds(170, 20, 320, 40);
		text.setBackground(Color.blue);
		jf.add(text);
		
		displaylaybel = new JLabel("");
		displaylaybel.setBounds(30, 50,320, 40);
		displaylaybel.setBackground(Color.PINK);
		displaylaybel.setOpaque(true);
		displaylaybel.setHorizontalAlignment(SwingConstants.RIGHT);
		displaylaybel.setForeground(Color.white);
		jf.add(displaylaybel);
		
		sevenButton = new JButton("7");
		sevenButton.setBounds(30, 180, 80, 80);
		sevenButton.addActionListener(this);
		jf.add(sevenButton);
		
		eightButton = new JButton("8");
		eightButton.setBounds(110, 180,80, 80);
		eightButton.addActionListener(this);
		jf.add(eightButton);
		
		nineButton = new JButton("9");
		nineButton.setBounds(190, 180, 80, 80);
		nineButton.addActionListener(this);
		jf.add(nineButton);
		
		fourButton = new JButton("4");
		fourButton.setBounds(30, 260, 80, 80);
		fourButton.addActionListener(this);
		jf.add(fourButton);
		
		fiveButton = new JButton("5");
		fiveButton.setBounds(110, 260, 80, 80);
		fiveButton.addActionListener(this);
		jf.add(fiveButton);
		
		sixButton = new JButton("6");
		sixButton.setBounds(190, 260, 80, 80);
		sixButton.addActionListener(this);
		jf.add(sixButton);
		
		oneButton = new JButton("1");
		oneButton.setBounds(30, 340, 80, 80);
		oneButton.addActionListener(this);
		jf.add(oneButton);
		
		twoButton = new JButton("2");
		twoButton.setBounds(110, 340, 80, 80);
		twoButton.addActionListener(this);
		jf.add(twoButton);
		
		threeButton = new JButton("3");
		threeButton.setBounds(190, 340, 80, 80);
		threeButton.addActionListener(this);
		jf.add(threeButton);
		
		dotButton = new JButton(".");
		dotButton.setBounds(30, 420, 80, 80);
		dotButton.addActionListener(this);
		jf.add(dotButton);
		
		zeroButton = new JButton("0");
		zeroButton.setBounds(110, 420, 80, 80);
		zeroButton.addActionListener(this);
		jf.add(zeroButton);
		
		equalButton = new JButton("=");
		equalButton.setBounds(270, 420, 80, 80);
		equalButton.addActionListener(this);
		jf.add(equalButton);
		
		divButton = new JButton("/");
		divButton.setBounds(270, 100, 80, 80);
		divButton.addActionListener(this);
		jf.add(divButton);
		
		mulButton = new JButton("X");
		mulButton.setBounds(270, 180, 80, 80);
		mulButton.addActionListener(this);
		jf.add(mulButton);
		
		subButton = new JButton("-");
		subButton.setBounds(270, 260, 80, 80);
		subButton.addActionListener(this);
		jf.add(subButton);
		
		addButton = new JButton("+");
		addButton.setBounds(270, 340, 80, 80);
		addButton.addActionListener(this);
		jf.add(addButton);
		
		clearButton = new JButton("Clear");
		clearButton.setBounds(30, 100, 80, 80);
		clearButton.addActionListener(this);
		jf.add(clearButton);
		
		deleteButton = new JButton("Delete");
		deleteButton.setBounds(110, 100, 80, 80);
		deleteButton.addActionListener(this);
		jf.add(deleteButton);
		
		doublezero = new JButton("00");
		doublezero.setBounds(190, 420, 80, 80);
		doublezero.addActionListener(this);
		jf.add(doublezero);
		
		persantage = new JButton("%");
		persantage.setBounds(190, 100, 80, 80);
		persantage.addActionListener(this);
		jf.add(persantage);
	}
	

	public static void main(String[] args) {
		 new calculator();
		}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		
		if (e.getSource()==sevenButton) {
			if(isOperatorClick) {
				displaylaybel.setText("7");
				isOperatorClick=false;
			}
		else {
		displaylaybel.setText(displaylaybel.getText()+"7");
			}
		}
		else if (e.getSource()==eightButton) {
			if (isOperatorClick) {
				displaylaybel.setText("8");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"8");
			}
		}
		else if (e.getSource()==nineButton) {
			if(isOperatorClick) {
				displaylaybel.setText("9");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"9");
			}
		}
		else if (e.getSource()==fourButton) {
			if (isOperatorClick) {
				displaylaybel.setText("4");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"4");
			}
		}
		else if (e.getSource()==fiveButton) {
			if(isOperatorClick) {
				displaylaybel.setText("5");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"5");
			}
		}
		else if (e.getSource()==sixButton) {
			if(isOperatorClick) {
				displaylaybel.setText("6");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"6");
			}
		}
		else if (e.getSource()==oneButton) {
			if(isOperatorClick) {
				displaylaybel.setText("1");
				isOperatorClick=false;
			}else {
				displaylaybel.setText(displaylaybel.getText()+"1");
			}
		}
		else if (e.getSource()==twoButton) {
			if(isOperatorClick) {
				displaylaybel.setText("2");
				isOperatorClick=false;
			}else {
				displaylaybel.setText(displaylaybel.getText()+"2");
			}
		}
		else if (e.getSource()==threeButton) {
			if(isOperatorClick) {
				displaylaybel.setText("3");
				isOperatorClick=false;
			}else {
				displaylaybel.setText(displaylaybel.getText()+"3");
			}
		}
		else if (e.getSource()==zeroButton) {
			if(isOperatorClick) {
				displaylaybel.setText("0");
				isOperatorClick=false;
			}else {
		displaylaybel.setText(displaylaybel.getText()+"0");
			}
		}
		else if (e.getSource()==doublezero) {
			if(isOperatorClick) {
				displaylaybel.setText("00");
				isOperatorClick=false;
			}else {
				displaylaybel.setText(displaylaybel.getText()+"00");
			}
		}
		else if (e.getSource()==dotButton) {
			displaylaybel.setText(displaylaybel.getText()+".");
			}
		else if (e.getSource()==persantage) {
			float value = Float.parseFloat(displaylaybel.getText());
			value = value / 100;
			displaylaybel.setText(value+"");
		}
		else if (e.getSource()==equalButton) {
			newValue=displaylaybel.getText();
			float oldValuef=Float.parseFloat(oldValue);
			float newValuef=Float.parseFloat(newValue);
			
			switch(operator) {
			case '+':result=oldValuef+newValuef;break;
			case '-':result=oldValuef-newValuef;break;
			case 'X':result=oldValuef*newValuef;break;
			case '/':
				if(newValuef !=0) {
					result=oldValuef/newValuef;
				}else {
					displaylaybel.setText("Error div by 0");
					return;
				}	
				break;
				default:
					return;
				}
				displaylaybel.setText(result+"");
				isOperatorClick=true;
		}
		else if (e.getSource()==divButton) {
			isOperatorClick=true;
			oldValue=displaylaybel.getText();
			operator='/';
		}
		else if (e.getSource()==mulButton) {
			isOperatorClick=true;
			oldValue=displaylaybel.getText();
			operator='X';
		}
		else if (e.getSource()==subButton) {
			isOperatorClick=true;
			oldValue=displaylaybel.getText();
			operator='-';
		}
		else if (e.getSource()==addButton) {
			isOperatorClick=true;
			oldValue=displaylaybel.getText();
			operator='+';
		}
		else if (e.getSource()==clearButton) {
			displaylaybel.setText(" ");
			oldValue="";
			newValue="";
			isOperatorClick=false;
		}else if(e.getSource()==deleteButton) {
			String text=displaylaybel.getText();
			if(text.length()>0) {
				displaylaybel.setText(text.substring(0,text.length()-1));
			}
		}
		
	}

}

