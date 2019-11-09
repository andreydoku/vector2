package demos;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.InputCanvas;
import javafx.scene.shape.Ellipse;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.text.DecimalFormat;

import static basic.Vector2.*;

public class PolarDemo extends InputCanvas {
	
	
	private Vector2 v;
	
	
	public void draw( Graphics2D g ) {
		
		
		
		g.setColor( new Color(40,40,40) );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		
		DrawingMethods.drawPolarGrid( g , this , 100 , PI_OVER_6 , new Color(45,45,45) , new Font( "Arial" , Font.PLAIN , 9 ) );
		
		if( v == null )
		{
			return;
		}
		
		drawAngleArc( g );
		drawAngleText( g );
		
		drawVectorLine( g );
		drawLengthText( g );
		
		
		
	}
	
	private void drawAngleText( Graphics2D g ){
		
		String text = v.degreesString();
		Vector2 textPosition = fromPolar( 45 , v.angle()/2 );
		
		g.setFont( new Font("Arial" , Font.BOLD , 9) );
		DrawingMethods.drawString( g , this , text , Color.red , textPosition , SwingConstants.CENTER , SwingConstants.CENTER , 0 );
		
	}
	private void drawVectorLine( Graphics2D g ){
		
		DrawingMethods.drawLine( g , this , v(0,0) , v , Color.white , 3 );
		
	}
	private void drawAngleArc( Graphics2D g ){
		
		DrawingMethods.drawArc( g , this , v(0,0) , 30 , 0 , v.angle() , Color.red , 3 , null );
		
	}
	private void drawLengthText( Graphics2D g ){
		
		String text = new DecimalFormat( "0" ).format( v.length() );
		
		Vector2 position = v.mul( 0.5f );
		
		float orthogAngle = position.angle()+PI_OVER_2;
		Vector2 orthogDisplacement = fromPolar( 10 , orthogAngle );
		if( orthogDisplacement.y < 0 )
		{
			orthogDisplacement = orthogDisplacement.negate();
		}
		
		position = position.add( orthogDisplacement );
		float rotation = 0;
		//DrawingMethods.drawCircle( g , this , position , 2 , Color.black , null );
		
		
		DrawingMethods.drawString( g , this , text , Color.white , position , SwingConstants.CENTER , SwingConstants.CENTER , rotation );
		
	}
	
	public void movedMouse( Vector2 p ){
		
		super.movedMouse( p );
		
		this.v = p;
		this.redraw();
		
	}
	
	public void draggedMouse( Vector2 currentPoint , Vector2 pressedPoint ) {

		super.draggedMouse( currentPoint , pressedPoint );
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
		
		InputCanvas canvas = new PolarDemo();
		
		canvas.addToContainer( frame );
		
		//canvas.setCenter( 100 , 100 );
		//canvas.setZoom( 2 );
		canvas.redraw();
		
	}
	
	
	
}
