package demos;

import basic.Vector2;
import canvas.Canvas;
import canvas.InputCanvas;

import javax.swing.*;
import java.awt.*;

public class InputCanvasDemo {
	
	public static void main(String[] args) {
		
		JFrame frame = new JFrame();
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setVisible( true );
		
		InputCanvas canvas = new InputCanvas(){
			
			
			
			public void movedMouse( Vector2 p ){
				redraw();
			}
			public void draggedMouse( Vector2 currentPoint , Vector2 pressedPoint ){
				super.draggedMouse( currentPoint , pressedPoint ) ;
				redraw();
			}
			public void movedMouseWheel( Vector2 p , int wheelRotation ){
				super.movedMouseWheel( p , wheelRotation );
				redraw();
			}
			
			public void pressedKey( String text ){
				System.out.println( "pressed key: " + text );
				redraw();
			}
			public void releasedKey( String text ){
				System.out.println( "released key: " + text );
				redraw();
			}
			
		};
		canvas.addToContainer( frame );
		
		canvas.setCenter( 100 , 100 );
		canvas.setZoom( 2 );
		canvas.redraw();
		
		
		
	}
	
	
}
