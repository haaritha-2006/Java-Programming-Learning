/*
abstract class cannot create object 
abstract method cannot be declared but is initialized
 */

/*
Java naming convention:

Class → PascalCase (Rectangle)
Method → camelCase (drawShape())

Interviewers notice this.
 */

abstract class Shape{
    abstract void draw();

//abstract class can have normal method-we can call it with obj
    void color() {
        System.out.println("Black");
    }

}
class Rectangle extends Shape{
    @Override
    void draw(){
        System.out.println("drawing rectangle");
    }
}
class Square extends Shape{
    @Override
    void draw(){
        System.out.println("drawing square");
    }
}
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("drawing circle");
    }
}
public class AbstractDemo{
    public static void main(String[] args) {
        Rectangle rec=new Rectangle();
        rec.draw();
        rec.color();

        Circle c=new Circle();
        c.draw();
        c.color();

        Square sq=new Square();
        sq.draw();
        sq.color();

/* ALSO WE CAN 
CREATE REFEENCE VARIABLE TO SHAPE CLASS=runtime polymorphism

Shape s;
s=new rectangle();
s=new Square();
s=new Circle(); 

*/
    }
}