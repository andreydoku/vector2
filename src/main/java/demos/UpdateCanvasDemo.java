package demos;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.UpdateCanvas;

import javax.swing.*;

import java.awt.*;
import java.util.ArrayList;

import static basic.Vector2.*;


public class UpdateCanvasDemo extends UpdateCanvas {
	
	private Vector2 position = v(-300,-300);
	private Vector2 velocity = fromPolar( 1 , toRadians(30) );
	
	
	
	@Override
	public void update( float deltaT ) {
		
		updatePosition( deltaT );
		
	}
	
	public void updatePosition( float deltaT ){
		
		position = position.add( velocity );
		
	}
	
	public void draw( Graphics2D g ) {
		
		super.draw( g );
		DrawingMethods.drawCircle( g , this , position , 10 , Color.BLACK , Color.blue );
		
	}
	
	public void pressedKey( String text ){
		
		switch( text )
		{
			case "P": togglePaused();
		}
		
	}
	
	
	
	public static void main(String[] args) {
		
		try{ UIManager.setLookAndFeel( "com.sun.java.swing.plaf.windows.WindowsLookAndFeel"); } catch ( Exception ex ){}
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setVisible( true );
		
		UpdateCanvasDemo canvas = new UpdateCanvasDemo();
		canvas.addToContainer( frame );
		
		//canvas.setCenter( 100 , 100 );
		//canvas.setZoom( 2 );
		//canvas.redraw();
		
	}
	
	
	
	
}
