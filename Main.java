import java.awt.*;

public class Main 
{
    public static void main(String[] args)  {  
    // Create a World object for your turtle to live in:
    World world = new World();
    
    //Jahsyi & Jordy
    
    // Create a Turtle object to draw in the world:
    Turtle t = new Turtle(world);
    
    
    // PART ONE
    // Draw a square below:
    t.setPenWidth(3);
    t.penUp();
    t.moveTo(50, 50);
    t.setHeading(90);
    t.penDown();
    
    
    // PART TWO
    // Draw a triangle below:
    t.penUp();
    t.moveTo(200, 50);
    t.penDown();
    
    // PART THREE
    // Draw a house below:
    t.penUp();
    t.moveTo(100, 250);
    t.setHeading(0);
    t.penDown();
    
    // House Base (square)
    t.setColor(Color.BLACK);
    for (int i = 0; i < 4; i++) {
    t.forward(100);
    t.turnRight();
    
    }
    
    // Roof (triangle)
    t.setColor(Color. RED);
    t.forward(100);
    t.turn(45);
    t.forward(70);
    t.turn(90);
    t.forward(70);
    
    // Door
    t.penUp();
    t.moveTo(170, 250);
    t.setHeading(0);
    t.penDown();
    
    t.setColor(Color.BLUE);
    t.forward(40);
    t.turnLeft();
    t.forward(30);
    t.turnLeft();
    t.forward(40);
    
    // Window
    t.penUp();
    t.moveTo(170, 200);
    t.setHeading(0);
    t.penDown();
    
    t.setColor(Color.GREEN);
    for (int i = 0; i < 4; i++) {
    t.forward(20);
    t.turnRight();
    }
    
    }
}