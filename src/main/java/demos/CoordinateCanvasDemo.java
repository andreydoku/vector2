package demos;

import basic.Vector2;
import canvas.Canvas;
import canvas.CoordinateCanvas;
import canvas.InputCanvas;

import javax.swing.*;

public class CoordinateCanvasDemo {
	
	public static void main(String[] args) {
		
		JFrame frame = new JFrame();
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setVisible( true );
		
		InputCanvas canvas = new InputCanvas(){
			
			public void pressedLeftMouseBtn( Vector2 p ){
				
				System.out.println();
				
//				System.out.println( "getPixelWidth() = " + getPixelWidth() );
//				System.out.println( "getPixelCenterX() = " + getPixelCenterX() );
//				System.out.println( "getX( 600 ) = " + getX(600) );
//				System.out.println( "getPixelX( 0 ) = " + getPixelX(0) );
//				System.out.println( "getMinX() = " + getMinX() );
//				System.out.println( "getMaxX() = " + getMaxX() );
//				System.out.println( "getSpanX() = " + getSpanX() );
//				System.out.println( "getPixelDistance( 200 ) = " + getPixelDistance( 200 ) );
				
				System.out.println( "getPixelHeight() = " + getPixelHeight() );
				System.out.println( "getPixelCenterY() = " + getPixelCenterY() );
				
				System.out.println( "getY( 0 ) = " + getY(  0) );
				System.out.println( "getY(200) = " + getY(200) );
				System.out.println( "getY(400) = " + getY(400) );
				System.out.println( "getY(600) = " + getY(600) );
				System.out.println( "getY(800) = " + getY(800) );
				System.out.println();
				
				System.out.println( "getPixelY(  400 ) = " + getPixelY( 400 ) );
				System.out.println( "getPixelY(  300 ) = " + getPixelY( 300 ) );
				System.out.println( "getPixelY(  200 ) = " + getPixelY( 200 ) );
				System.out.println( "getPixelY(  100 ) = " + getPixelY( 100 ) );
				System.out.println( "getPixelY(    0 ) = " + getPixelY(   0 ) );
				System.out.println( "getPixelY( -100 ) = " + getPixelY(-100 ) );
				System.out.println( "getPixelY( -200 ) = " + getPixelY(-200 ) );
				System.out.println();
				
				System.out.println( "getMinY() = " + getMinY() );
				System.out.println( "getMaxY() = " + getMaxY() );
				System.out.println( "getSpanY() = " + getSpanX() );
				
			}
			
		};
		canvas.addToContainer( frame );
		
		canvas.setCenter( 100 , 100 );
		canvas.setZoom( 2 );
		canvas.redraw();
		
		
		
	}
	
	
}
