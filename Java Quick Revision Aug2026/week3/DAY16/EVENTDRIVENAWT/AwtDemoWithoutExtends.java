package EVENTDRIVENAWT;

import java.awt.*;

class Simple {
    Simple(){
        Frame f=new Frame();

        Button btn=new Button("click");
        Button btn2=new Button("click2");

        f.add(btn);
        f.add(btn2);

        f.setLayout(new FlowLayout());
        f.setSize(300,300);
        f.setVisible(true);

    }
    public static void main(String[] args) {
        new Simple();
    }
}
