public abstract class Shape{ //abstract class & also parent class
    private String color; // encapsulation

    public Shape(String color){ //creating constructor
        this.color=color;// assigns cunstructor parameter to instance
    }
    public String getcolor(){ //concrete method which returns color
        return color; //returns the color value
    }

    public abstract double calculateArea(); // declaring abstract method
}

public class Circle extends Shape{ //class Circle inheriting from Class shape
    private double radius;// declaring a variable

    public Circle(String color,double radius){ //constructor to initalize color and radius
        super(color); //calls parent constructor
        this.radius=radius; // assigns cunstructor parameter to instance
    }

    @Override
    public double calculateArea(){ // overrideing the calculateArea method
        return Math.PI * radius * radius; // returns the area of the circle
    }
}
public class Rectangle extends Shape{ // class Rectangle inheriting fromm class Shape
    private double width; // encapsulating and declaring width variable
    private double height; // encapsulating and declaring height variable

    public Rectangle(String color, double width, double height){ // constrcutor to initialize color width and height
        super(color); // calls parent constructor
        this.width=width; // assigns cunstructor parameter to instance
        this.height=height; // assigns cunstructor parameter to instance
    }
    @Override
    public double calculateArea(){ //overriding calculateArea method to calculate the area of rectangle
        return width * height; //returns area of the rectangle
    }
}
public class Practice { //main class
    public static void main(String[] args){//the exicution of java program starts from the main method

    }
}