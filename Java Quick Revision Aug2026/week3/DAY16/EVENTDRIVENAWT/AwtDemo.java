package EVENTDRIVENAWT;
import java.awt.*;
class Simple extends Frame {
    Simple(){
        Button btn=new Button("click");
        Button btn2=new Button("click again");

        add(btn); //add button to frame
        add(btn2);
        
        setLayout(new FlowLayout());
        setVisible(true);
        setSize(200,200);
    }
    public static void main(String[] args) {
        new Simple();
    }

    
    
}
