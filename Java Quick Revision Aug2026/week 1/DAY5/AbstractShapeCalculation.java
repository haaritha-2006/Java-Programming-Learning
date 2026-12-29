abstract class Shapee{
    abstract void calc();
    double area;
    void displayArea(){
        System.out.println("Area="+area);

    }
}
class Rectangle1 extends Shapee{
    double l;
    double b;
    public Rectangle1(double l,double b){
        this.l=l;
        this.b=b;
    }
    @Override
    void calc() {
        area=l*b;
        System.out.println("rectangle");
    }
}
class Circle1 extends Shapee{
    double r;
    public Circle1(double r){
        this.r=r;
    }
    @Override
    void calc() {
        area=Math.PI*r*r;
        System.out.println("Circle");
    }
}
class Square1 extends Shapee{
    double side;
    public Square1(double side){
        this.side=side;
    }

    @Override
    void calc() {
        area=side*side;
        System.out.println("Square");
    }
}
public class AbstractShapeCalculation {
    public static void main(String[] args) {

        Shapee s1;

        s1=new Rectangle1(2.0,3.0);
        s1.calc();
        s1.displayArea();

        s1=new Circle1(2.4);
        s1.calc();
        s1.displayArea();

        s1=new Square1(5);
        s1.calc();
        s1.displayArea();
    }
}
