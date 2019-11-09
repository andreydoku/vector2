package demos;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.InputCanvas;

import javax.swing.*;
import java.awt.*;

import static basic.Vector2.v;

public class PointOnLineClosestToPointDemo extends InputCanvas {
	
	private Vector2 lineStart = v( 300-400,200-400 );
	private Vector2 lineEnd = v( 400-400,500-400 );
	
	private Vector2 closestPoint = null;
	
	
	
	
	public void draw( Graphics2D g )
	{
		
		g.setColor( Color.lightGray.brighter() );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		
		
		DrawingMethods.drawLine( g , this , lineStart , lineEnd , Color.BLACK , 2 );
		//DrawingMethods.drawCircle( g , this , lineStart , 5 , Color.black , Color.blue.brighter() );
		//DrawingMethods.drawCircle( g , this , lineEnd , 5 , Color.black , Color.blue.brighter() );
		
		
		
		
		Vector2 mouseLocation = this.getMouseLocation();
		if( mouseLocation != null )
		{
			DrawingMethods.drawCircle( g , this , mouseLocation , 5 , Color.black , Color.red.brighter() );
			//DrawingMethods.drawString( g , this , mouseLocation.x + "," + mouseLocation.y , mouseLocation );
		}
		
		
		if( mouseLocation == null )
		{
			closestPoint = null;
		}
		else
		{
			closestPoint = Vector2.getClosestPointOnLine( mouseLocation , lineStart , lineEnd , true );
			DrawingMethods.drawCircle( g , this , closestPoint , 5 , Color.black , Color.green.brighter() );
			
			float dash1[] = {3.0f};
			BasicStroke dashed = new BasicStroke( 1.0f , BasicStroke.CAP_BUTT , BasicStroke.JOIN_MITER , 1.0f , dash1 , 0.0f );
			g.setStroke( dashed );
			DrawingMethods.drawLine( g , this , mouseLocation , closestPoint , Color.BLACK );
			
		}
		
		
		
		
		
		
		
	}
	
	public void movedMouse( Vector2 p ){
		
		super.movedMouse( p );
		this.redraw();
		
	}
	
	public void draggedMouse( Vector2 currentPoint , Vector2 pressedPoint )
	{
//		if( isPressed(2) )//middle mouse click&drag
//		{
//			Vector2 currentPixelPoint = getPixelPoint( currentPoint );
//			movePointToPixel( pressedPoint , currentPixelPoint );
//			this.repaint();
//		}
//		else if( isPressed(1) )//left mouse click&drag
//		{
//
//		}
		
		super.draggedMouse( currentPoint , pressedPoint );
		this.redraw();
		
	}
	public void movedMouseWheel( Vector2 p , int wheelRotation )
	{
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
		
		InputCanvas canvas = new PointOnLineClosestToPointDemo();
		
		canvas.addToContainer( frame );
		
		//canvas.setCenter( 100 , 100 );
		//canvas.setZoom( 2 );
		canvas.redraw();
		
	}
	
	
	
}
