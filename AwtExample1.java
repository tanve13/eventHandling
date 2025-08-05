import java.awt.*;
public class  AwtExample1  extends Frame{
 AwtExample1(){
Button b = new Button("Click");
b.setBounds(50,100,80,30);
add(b);
setTitle("Example");
setSize(400,500);
setLayout(null);
setVisible(true);

}

public static void main(String[] args){
AwtExample1  n = new AwtExample1();
}
}   