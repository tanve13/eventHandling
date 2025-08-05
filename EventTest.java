import java.awt.event.*;
public class EventTest extends Frame implements ActionListener{
	ButtonExample be=new ButtonExample();
	Button b=new Button("hello");
	
	 TextField tf= new TextField();
	EventTest()
	 { 
		 b.setBounds(50,100,80,30);
		 tf.setBounds(50,200,100,100);
		 add(b);add(tf);
		 setSize(400,400);
		 setLayout(null);
		 setVisible(true);
		 b.addActionListener(this);//registration
		 }
	 public void actionPerformed(ActionEvent e)
	 {
		 String str= e.getActionCommand();
		 tf.setText(str);
	 }
public static void main(String[] args) {
 EventTest e= new EventTest();
}

}