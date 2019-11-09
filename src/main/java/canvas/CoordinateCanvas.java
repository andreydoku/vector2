package canvas;

import basic.Vector2;

import java.awt.*;

import static basic.Vector2.PI_OVER_6;
import static basic.Vector2.v;


public class CoordinateCanvas extends Canvas{
	
	//world coordinate at center of panel (pixelCenter)
	private Vector2 center;
	
	//zoom = 2    => zoomed in,  each world unit takes up 2 pixels
	//zoom = 1/2  => zoomed out, each world unit takes up 1/2 a pixel
	private float zoom;
	
	
	//constructor
	public CoordinateCanvas() {
		
		center = v(0,0);
		zoom = 1;
		
	}
	
	
	
	
	public void draw( Graphics2D g ){
		
		g.setColor( new Color(43,43,43) );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		
		DrawingMethods.drawRectGrid( g , this , 100 , 100 , new Color(60,60,60) , new Font( "Arial" , Font.PLAIN , 9 ) );
		//DrawingMethods.drawPolarGrid( g , this , 100 , Color.gray , new Font( "Arial" , Font.PLAIN , 9 ) , PI_OVER_6 );
		
	}
	
	//get
	public Vector2 getCenter(){
		
		return this.center;
		
	}
	public float getZoom(){
		
		return this.zoom;
		
	}
	
	
	
	//set
	public void setCenter( float centerX , float centerY ){
		
		this.center.x = centerX;
		this.center.y = centerY;
		
	}
	public void setCenter( Vector2 center ){
		
		this.center.x = center.x;
		this.center.y = center.y;
		
	}
	public void setZoom( float zoom ){
		
		this.zoom = zoom;
		
	}
	
	
	public Point getPixelCenter(){
		
		return new Point( getPixelCenterX() , getPixelCenterY() );
		
	}
	public int getPixelCenterX(){
		
		return this.getPixelWidth()/2;
		
	}
	public int getPixelCenterY(){
		
		return this.getPixelHeight()/2;
		
	}
	
	
	//conversion
	public Vector2 getPoint( Point pixelPoint ){
		
		float x = getX( pixelPoint.x );
		float y = getY( pixelPoint.y );
		
		return v( x,y );
		
	}
	public float getX( int pixelx ){
		
		return center.x + ( pixelx - getPixelCenterX() ) / zoom;
		
	}
	public float getY( int pixely ){
		
		return center.y - ( pixely - getPixelCenterY() ) / zoom;
		
	}
	
	public Point getPixel( Vector2 p ){
		
		int pixelX = getPixelX( p.x );
		int pixelY = getPixelY( p.y );
		
		return new Point( pixelX , pixelY );
		
	}
	public int getPixelX( float x ) {
		
		return (int)(zoom*(x-center.x)) + getPixelCenterX();
		//return (int)Math.rint(zoom*(x-center.x)) + getPixelCenterX();
		
	}
	public int getPixelY( float y ) {
		
		return (int)(-zoom*(y-center.y)) + getPixelCenterY();
		//return (int)Math.rint(-zoom*(y-center.y)) + getPixelCenterY();
		
	}
	
	
	
	//calculations
	public float getMinX(){
		
		return getX( 0 );
		
	}
	public float getMaxX(){
		
		return getX( getPixelWidth() );
		
	}
	
	public float getMinY(){
		
		return getY( getPixelWidth() );
		
	}
	public float getMaxY(){
		
		return getY( 0 );
		
	}
	
	public float getSpanX(){
		
		return getPixelWidth()/zoom;
		
	}
	public float getSpayY(){
		
		return getPixelHeight()/zoom;
		
	}
	
	
	public int getPixelDistance( float distance ){
		
		return (int) (distance * zoom);
		
	}
	public float getDistance( float pixelDistance ){
		
		return ( pixelDistance ) / zoom;
		
	}
	
	
	
	//view changes
	
	public void zoomToPoint( float amount , Vector2 point ) {
		
		Point pixel = this.getPixel( point );
		
		float newZoom = zoom*amount;
		this.setZoom( newZoom );
		this.movePointToPixel( point , pixel );
		
	}
	public void movePointToPixel( Vector2 point , Point pixel ){
		
		float centerX = point.x - ( pixel.x - getPixelCenterX() ) / zoom;
		float centerY = point.y + ( pixel.y - getPixelCenterY() ) / zoom;
		
		this.setCenter( centerX , centerY );
		
	}
	
	
	
	
	
	
	
}
