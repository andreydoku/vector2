package demos;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.InputCanvas;

import javax.swing.*;
import java.awt.*;

import static basic.Vector2.v;

public class VectorProjectionDemo extends InputCanvas {
	
	private Vector2 u;
	private Vector2 v;
	private Vector2 p;
	
	boolean changingU = false;
	boolean changingV = false;
	
	public VectorProjectionDemo(){
		
		u = v( 150 , 150 );
		v = v( 300 , 0 );
		p = Vector2.vectorProjection( u , v );
	
	}
	
	public void draw( Graphics2D g ) {
		
		g.setColor( new Color(43,43,43) );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		
		DrawingMethods.drawRectGrid( g , this , 100 , 100 , new Color(60,60,60) , new Font( "Arial" , Font.PLAIN , 9 ) );
		//DrawingMethods.drawPolarGrid( g , this , 100 , Color.gray , new Font( "Arial" , Font.PLAIN , 9 ) , PI_OVER_6 );
		DrawingMethods.drawMouseCoordinates( g , this , new Color(60,60,60) );
		
		drawU( g );
		drawV( g );
		drawP( g );
		drawDash( g );
		
		
	}
	
	public static final Color U_COLOR = Color.red;
	public static final Color V_COLOR = Color.blue;
	public static final Color U_PROJ_V_COLOR = new Color(255,0,255);
	
	public void drawU( Graphics2D g ){
		
		g.setStroke( new BasicStroke(2) );
		DrawingMethods.drawLine( g , this , v(0,0) , u , U_COLOR );
		
	}
	public void drawV( Graphics2D g ){
		
		g.setStroke( new BasicStroke(2) );
		DrawingMethods.drawLine( g , this , v(0,0) , v , V_COLOR );
		
	}
	public void drawP( Graphics2D g ){
		
		g.setStroke( new BasicStroke(4) );
		DrawingMethods.drawLine( g , this , v(0,0) , p , U_PROJ_V_COLOR );
		
	}
	public void drawDash( Graphics2D g ){
		
		g.setStroke( new BasicStroke(1) );
		DrawingMethods.drawLine( g , this , u , p , Color.black );
		
	}
	
	public void movedMouse( Vector2 p ){
		
		super.movedMouse( p );
		this.redraw();
		
	}
	public void draggedMouse( Vector2 currentPoint , Vector2 pressedPoint ) {
		
		if( isPressed(1) )
		{
			u = currentPoint;
			p = Vector2.vectorProjection( u , v );
		}
		else if( isPressed(3) )
		{
			v = currentPoint;
			p = Vector2.vectorProjection( u , v );
		}
		
		this.redraw();
		
	}
	public void movedMouseWheel( Vector2 p , int wheelRotation ) {
		super.movedMouseWheel( p , wheelRotation );
		this.redraw();
		
	}
	
	
	
	public static void main(String[] args) {
		
		try{ UIManager.setLookAndFeel( "com.sun.java.swing.plaf.windows.WindowsLookAndFeel"); } catch ( Exception ex ){}
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setVisible( true );
		
		VectorProjectionDemo canvas = new VectorProjectionDemo();
		
		canvas.addToContainer( frame );
		
		//canvas.setCenter( 100 , 100 );
		//canvas.setZoom( 2 );
		canvas.redraw();
		
	}
	
	
}
