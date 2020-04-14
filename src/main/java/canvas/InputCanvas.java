package canvas;

import basic.Vector2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static basic.Vector2.v;

public class InputCanvas extends CoordinateCanvas {
	
	public static final int LEFT_MOUSE_BUTTON = 1;
	public static final int MIDDLE_MOUSE_BUTTON = 2;
	public static final int RIGHT_MOUSE_BUTTON = 3;
	
	private MyInputListener mil = new MyInputListener();
	
	
	public InputCanvas(){
		
		this.addMouseListener( mil );
		this.addMouseMotionListener( mil );
		this.addMouseWheelListener( mil );
		this.addKeyListener( mil );
		
	}
	
	@Override
	public void draw(){
		
		super.draw();
		drawMouseCoordinates( new Color(60,60,60) );
		drawKeysPressed(  );
		
	}
	private void drawKeysPressed(){
		
		String text = "keys pressed: " + String.join( ", " , getKeysHeld() );
		g.setFont( new Font("Arial",Font.BOLD,16) );
		drawString( text , Color.white , v(0,0) , SwingConstants.CENTER , SwingConstants.CENTER , 0 );
		
	}
	
	
	
	//mouse stuff
	public void movedMouse( Vector2 p ){}
	public void draggedMouse( Vector2 currentPoint , Vector2 pressedPoint ){
		
		if( isMousePressed(MIDDLE_MOUSE_BUTTON) )//middle mouse click&drag
		{
			Point currentPixelPoint = getPixel( currentPoint );
			movePointToPixel( pressedPoint , currentPixelPoint );
		}
		
		
		
		
		
	}
	public void pressedMouse( Vector2 p , int mouseBtn ){}
	public void pressedLeftMouseBtn( Vector2 p ){}
	public void pressedMiddleMouseBtn( Vector2 p ){}
	public void pressedRightMouseBtn( Vector2 p ){}
	
	
	public void releasedMouse( Vector2 p , int mouseBtn ){}
	public void releasedLeftMouseBtn( Vector2 p ){}
	public void releasedMiddleMouseBtn( Vector2 p ){}
	public void releasedRightMouseBtn( Vector2 p ){}
	
	
	
	
	
	
	public void movedMouseWheel( Vector2 p , int wheelRotation ){
		
		//wheelRotation =  1   => scrolled down
		//wheelRotation = -1   => scrolled up
		
		//float zoomAmount = 1.2f;
		float zoomAmount = 1.15f;
		
		
		if( wheelRotation == -1 )//scrolled up - zoom in
		{
			zoomToPoint( zoomAmount , p );
		}
		else if( wheelRotation == 1 )//scrolled down
		{
			zoomToPoint( 1.0f/zoomAmount , p  );
		}
		
		
		
	}
	
	
	
	public Vector2 getMouseLocation(){
		
		return mil.getMouseLocation();
		
	}
	public boolean isMousePressed( int mouseBtn ){
		
		return mil.isPressed( mouseBtn );
		
	}
	
	
	
	//keyboard
	public void pressedKey( String text ){}
	public void releasedKey( String text ){}
	
	public boolean isKeyHeld( String keyText ){
		
		return mil.isPressed( keyText );
		
	}
	public HashSet<String> getKeysHeld(){
		
		return mil.keysHeld;
		
	}
	
	
	public void drawMouseCoordinates( Color color ){
		
		Vector2 mouse = getMouseLocation();
		if( mouse == null )
		{
			return;
		}
		
		DecimalFormat f = new DecimalFormat( "#,##0" );
		String xString = f.format(  Math.rint( mouse.x )  );
		String yString = f.format(  Math.rint( mouse.y )  );
		
		String text = "(" + xString + "," + yString + ")";
		Vector2 textPosition = mouse.add( 0,getDistance( 7 ) );
		drawString( text , color , textPosition , SwingConstants.CENTER , SwingConstants.BOTTOM , 0 );
		
	}
	
	
	
	private class MyInputListener implements MouseListener, MouseMotionListener, MouseWheelListener, KeyListener {
		
		private boolean[] pressed = { false , false , false , false , false };//state of all 5 mouse buttons
		
		private Vector2 pressedLocation = null;
		private Vector2 mouseLocation = null;
		
		private HashSet<String> keysHeld = new HashSet<String>();
		
		
		public Vector2 getMouseLocation(){
			
			return mouseLocation;
			
		}
		public boolean isPressed( int mouseBtn ){
			
			return pressed[ mouseBtn-1 ];
			
		}
		
		
		
		public void mouseClicked( MouseEvent e ) {}
		public void mousePressed( MouseEvent e ) {
			
			int mouseBtn = e.getButton();
			
			Point pixelPoint = e.getPoint();
			Vector2 point = InputCanvas.this.getPoint( pixelPoint );
			
			
			
			pressed[ mouseBtn-1 ] = true;
			
			
			//store for reference when dragging
			pressedLocation = point;
			
			
			
			pressedMouse( point , mouseBtn );
			if     ( mouseBtn == LEFT_MOUSE_BUTTON   )	pressedLeftMouseBtn( point );
			else if( mouseBtn == MIDDLE_MOUSE_BUTTON )	pressedMiddleMouseBtn( point );
			else if( mouseBtn == RIGHT_MOUSE_BUTTON  )	pressedRightMouseBtn( point );
			
			
			
		}
		public void mouseReleased( MouseEvent e ) {
			
			int mouseBtn = e.getButton();
			
			Point pixelPoint = e.getPoint();
			Vector2 point = InputCanvas.this.getPoint( pixelPoint );
			
			
			
			pressed[ mouseBtn-1 ] = false;
			
			releasedMouse( point , mouseBtn );
			if     ( mouseBtn == LEFT_MOUSE_BUTTON   )	releasedLeftMouseBtn( point );
			else if( mouseBtn == MIDDLE_MOUSE_BUTTON )	releasedMiddleMouseBtn( point );
			else if( mouseBtn == RIGHT_MOUSE_BUTTON  )	releasedRightMouseBtn( point );
			
		}
		
		public void mouseEntered( MouseEvent e ) {}
		public void mouseExited( MouseEvent e ) {}
		
		
		public void mouseDragged( MouseEvent e ) {
			
			Point currentPixelPoint = e.getPoint();
			Vector2 currentPoint = InputCanvas.this.getPoint( currentPixelPoint );
			
			this.mouseLocation = currentPoint;
			
			draggedMouse( currentPoint , pressedLocation );
			
		}
		public void mouseMoved( MouseEvent e ){
			
			
			Point pixelPoint = e.getPoint();
			Vector2 point = InputCanvas.this.getPoint( pixelPoint );
			
			
			this.mouseLocation = point;
			
			
			movedMouse( point );
			
			
			
		}
		
		
		public void mouseWheelMoved( MouseWheelEvent e ) {
			
			
			int wheelRotation = e.getWheelRotation();
			
			Point pixelPoint = e.getPoint();
			Vector2 point = InputCanvas.this.getPoint( pixelPoint );
			
			
			movedMouseWheel( point , wheelRotation );
			
			
			
			
		}
		
		
		public void keyPressed( KeyEvent e ){
			
			String keyText = KeyEvent.getKeyText( e.getKeyCode() );
			this.keysHeld.add( keyText );
			
			pressedKey( keyText );
			
		}
		public void keyReleased( KeyEvent e ){
			
			String keyText = KeyEvent.getKeyText( e.getKeyCode() );
			this.keysHeld.remove( keyText );
			
			releasedKey( keyText );
			
		}
		
		public void keyTyped( KeyEvent e ){}
		
		public boolean isPressed( String keyText ){
			
			return this.keysHeld.contains( keyText );
			
		}
		
		
		
	}
	
	
	
	
}
