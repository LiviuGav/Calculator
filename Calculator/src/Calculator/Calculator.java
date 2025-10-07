package Calculator;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Toolkit;

public class Calculator extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField display;
	double nr_1;
	double nr_2;
	double rezultat = 0;
	String operator;

	Calculator_Calcule calcule = new Calculator_Calcule();

	/** * Launch the application. */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculator frame = new Calculator();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/** * Create the frame. */
	public Calculator() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("../Calculator/src/Resources/apple-calculator.png"));
		setTitle("Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 150, 400, 525);
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(75, 49, 145));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		display = new JTextField();
		display.setBackground(new Color(255, 255, 255));
		display.setForeground(Color.BLACK);
		display.setEditable(false);
		display.setFont(new Font("Tahoma", Font.BOLD, 24));
		display.setHorizontalAlignment(SwingConstants.RIGHT);
		display.setBounds(10, 70, 366, 72);
		contentPane.add(display);
		display.setColumns(10);
		JButton btn_inapoi = new JButton("\uF0E7");
		btn_inapoi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String rest = null;
				if (display.getText().length() > 0) {
					StringBuilder st = new StringBuilder(display.getText());
					st.deleteCharAt(display.getText().length() - 1);
					rest = st.toString();
					display.setText(rest);
				}
			}
		});
		btn_inapoi.setFont(new Font("Wingdings", Font.BOLD, 24));
		btn_inapoi.setBounds(10, 157, 84, 54);
		contentPane.add(btn_inapoi);
		JButton btn_ce = new JButton("CE");
		btn_ce.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display.setText("");
				nr_2 = 0;
			}
		});
		btn_ce.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_ce.setBounds(104, 157, 84, 54);
		contentPane.add(btn_ce);
		JButton btn_c = new JButton("C");
		btn_c.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display.setText("");
			}
		});
		btn_c.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_c.setBounds(198, 157, 84, 54);
		contentPane.add(btn_c);
		JButton btn_semn = new JButton("+/-");
		btn_semn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double pm = Double.parseDouble(display.getText());
				pm = (-1) * pm;
				display.setText(String.valueOf(pm));
			}
		});
		btn_semn.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_semn.setBounds(292, 157, 84, 54);
		contentPane.add(btn_semn);
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("7");
				} else {
					display.setText(text + "7");
				}
			}
		});
		btn7.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn7.setBounds(10, 221, 84, 54);
		contentPane.add(btn7);
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("8");
				} else {
					display.setText(text + "8");
				}
			}
		});
		btn8.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn8.setBounds(104, 221, 84, 54);
		contentPane.add(btn8);
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("9");
				} else {
					display.setText(text + "9");
				}
			}
		});
		btn9.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn9.setBounds(198, 221, 84, 54);
		contentPane.add(btn9);
		JButton btn_plus = new JButton("+");
		btn_plus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nr_1 = Double.parseDouble(display.getText());
				calcule.setNr1(nr_1);
				calcule.setOperator("+");
				display.setText("");
			}
		});
		btn_plus.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_plus.setBounds(292, 221, 84, 54);
		contentPane.add(btn_plus);
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("1");
				} else {
					display.setText(text + "1");
				}
			}
		});
		btn1.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn1.setBounds(10, 349, 84, 54);
		contentPane.add(btn1);
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("2");
				} else {
					display.setText(text + "2");
				}
			}
		});
		btn2.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn2.setBounds(104, 349, 84, 54);
		contentPane.add(btn2);
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("3");
				} else {
					display.setText(text + "3");
				}
			}
		});
		btn3.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn3.setBounds(198, 349, 84, 54);
		contentPane.add(btn3);
		JButton btn_inmultit = new JButton("*");
		btn_inmultit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nr_1 = Double.parseDouble(display.getText());
				calcule.setNr1(nr_1);
				calcule.setOperator("*");
				display.setText("");
			}
		});
		btn_inmultit.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_inmultit.setBounds(292, 349, 84, 54);
		contentPane.add(btn_inmultit);
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("4");
				} else {
					display.setText(text + "4");
				}
			}
		});
		btn4.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn4.setBounds(10, 285, 84, 54);
		contentPane.add(btn4);
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("5");
				} else {
					display.setText(text + "5");
				}
			}
		});
		btn5.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn5.setBounds(104, 285, 84, 54);
		contentPane.add(btn5);
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("6");
				} else {
					display.setText(text + "6");
				}
			}
		});
		btn6.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn6.setBounds(198, 285, 84, 54);
		contentPane.add(btn6);
		JButton btn_minus = new JButton("-");
		btn_minus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nr_1 = Double.parseDouble(display.getText());
				calcule.setNr1(nr_1);
				calcule.setOperator("-");
				display.setText("");
			}
		});
		btn_minus.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_minus.setBounds(292, 285, 84, 54);
		contentPane.add(btn_minus);
		JButton btn0 = new JButton("0");
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text = display.getText();
				if (text.contains(".")) {
					int index = text.indexOf(".");
					String zecimale = text.substring(index + 1);
					if (zecimale.length() >= 2)
						return;
				}
				if (text.equals("0")) {
					display.setText("0");
				} else {
					display.setText(text + "0");
				}

			}
		});
		btn0.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn0.setBounds(10, 413, 84, 54);
		contentPane.add(btn0);
		JButton btn_punct = new JButton(".");
		btn_punct.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!display.getText().contains("."))
					display.setText(display.getText() + btn_punct.getText());
			}
		});
		btn_punct.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_punct.setBounds(104, 413, 84, 54);
		contentPane.add(btn_punct);
		JButton btn_egal = new JButton("=");
		btn_egal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					calcule.setNr2(Double.parseDouble(display.getText()));
					double rezultat = calcule.calculeaza();
					display.setText(String.valueOf(rezultat));
				} catch (ArithmeticException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
					display.setText("");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Eroare: " + ex.getMessage());
					display.setText("");
				}
			}
		});
		btn_egal.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_egal.setBounds(198, 413, 84, 54);
		contentPane.add(btn_egal);
		JButton btn_impartit = new JButton("/");
		btn_impartit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nr_1 = Double.parseDouble(display.getText());
				calcule.setNr1(nr_1);
				calcule.setOperator("/");
				display.setText("");
			}
		});
		btn_impartit.setFont(new Font("Tahoma", Font.BOLD, 24));
		btn_impartit.setBounds(292, 413, 84, 54);
		contentPane.add(btn_impartit);

		JLabel lblNewLabel = new JLabel("CALCULATOR");
		lblNewLabel.setForeground(new Color(249, 241, 98));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblNewLabel.setBounds(241, 23, 145, 18);
		contentPane.add(lblNewLabel);
	}
}