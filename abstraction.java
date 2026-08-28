abstract class shape {
    abstract double area();
    abstract double perimeter();

    void display(){
        System.out.println("this is geometric shape");
    }
}
class circle extends shape{
    double radius;

    circle(double radius){
        this.radius=radius;
    }

    @Override
    double area() {
        return Math.PI*radius*radius;
    }
    @Override
    double perimeter(){
        return 2*Math.PI*radius;
    }

}
public class abstraction{
    public static void main (String[]args){
        circle c= new circle(10);

        c.display();
        System.out.println("area of circle is:"+c.area());
        System.out.println("perimeter of circle is:"+c.perimeter());
    }
}