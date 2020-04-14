package canvas;

import basic.Vector2;
import stringpainter.StringPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import java.text.DecimalFormat;
import java.util.List;

import static basic.Vector2.*;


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
	
	
	
	@Override
	public void draw(){
		
		g.setColor( new Color(43,43,43) );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		
		drawRectGrid( 100 , 100 , new Color(60,60,60) , new Font( "Arial" , Font.PLAIN , 9 ) );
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
	public float getSpanY(){
		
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
	
	
	
	
	
	
	
	
	
	
	
	public void drawLine( Vector2 p1 , Vector2 p2 , Color color ){
		
		Point pixel1 = getPixel( p1 );
		Point pixel2 = getPixel( p2 );
		
		g.setColor( color );
		g.drawLine( pixel1.x , pixel1.y , pixel2.x , pixel2.y );
		
	}
	public void drawLine( Vector2 p1 , Vector2 p2 , Color color , int pixelThickness ){
		
		Point pixel1 = getPixel( p1 );
		Point pixel2 = getPixel( p2 );
		
		Stroke oldStroke = g.getStroke();
		Stroke newStroke = new BasicStroke( pixelThickness );
		
		g.setStroke( newStroke );
		g.setColor( color );
		g.drawLine( pixel1.x , pixel1.y , pixel2.x , pixel2.y );
		
		g.setStroke( oldStroke );
		
	}
	
	public void drawLine( Vector2 p1 , float length , float direction , Color color ){
		
		Vector2 p2 = p1.addPolar( length , direction );
		drawLine( p1 , p2 , color );
		
	}
	public void drawLine( Vector2 p1 , float length , float direction , Color color , int pixelThickness  ){
		
		Vector2 p2 = p1.addPolar( length , direction );
		drawLine( p1 , p2 , color , pixelThickness );
		
	}
	
	public void drawCircle( Vector2 center , float r , Color lineColor , Color fillColor ){
		
		// (x,y) = center of the circle
		// lineColor and fillColor can be set to null to avoid drawing it
		
		
		Point pixelC = getPixel( center );
		int pixelR = getPixelDistance( r );
		
		
		//Ellipse2D.Float oval = new Ellipse2D.Float( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fillOval( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		}
		
		if( lineColor != null )
		{
			g.setColor( lineColor );
			g.drawOval( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		}
		
		
		
		
	}
	public void drawCircle( Vector2 center , float r , Color lineColor , float lineThickness , Color fillColor ){
		
		// (x,y) = center of the circle
		// lineColor and fillColor can be set to null to avoid drawing it
		
		Stroke oldStroke = g.getStroke();
		
		int pixelThickness = getPixelDistance( lineThickness );
		Stroke newStroke = new BasicStroke( pixelThickness );
		
		
		
		
		
		
		
		
		
		Point pixelC = getPixel( center );
		int pixelR = getPixelDistance( r );
		
		
		//Ellipse2D.Float oval = new Ellipse2D.Float( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fillOval( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		}
		
		if( lineColor != null )
		{
			g.setStroke( newStroke );
			g.setColor( lineColor );
			g.drawOval( pixelC.x - pixelR + pixelThickness/2 , pixelC.y - pixelR + pixelThickness/2 , pixelR*2 - pixelThickness , pixelR*2 - pixelThickness );
		}
		
		
		g.setStroke( oldStroke );
		
	}
	
	
	
	public void drawGradientCircle( Vector2 center , float r , Color centerColor , Color outerColor ){
		
		// (x,y) = center of the circle
		// lineColor and fillColor can be set to null to avoid drawing it
		
		Point pixelC = getPixel( center );
		int pixelR = getPixelDistance( r );
		
		if( pixelR == 0 )
		{
			return;
		}
		
		RadialGradientPaint rgp = new RadialGradientPaint( pixelC.x , pixelC.y , pixelR , new float[] { 0.0f, 1.0f },  new Color[] { centerColor , outerColor } );
		
		g.setPaint( rgp );
		g.fillOval( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		
		
	}
	
	public void drawPolygon( List<Vector2> vertices , Color lineColor , Color fillColor ){
		
		int vertexCount = vertices.size();
		
		int[] xPixelPoints = new int[ vertexCount ];
		int[] yPixelPoints = new int[ vertexCount ];
		
		for( int i=0; i<vertexCount; i++ )
		{
			Vector2 vertex = vertices.get( i );
			xPixelPoints[i] = getPixelX( vertex.x );
			yPixelPoints[i] = getPixelY( vertex.y );
		}
		
		
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fillPolygon( xPixelPoints , yPixelPoints , vertexCount );
		}
		
		if( lineColor != null )
		{
			g.setColor( lineColor );
			g.drawPolygon( xPixelPoints , yPixelPoints , vertexCount );
		}
		
		
	}
	public void drawPath( List<Vector2> vertices , Color lineColor ){
		
		g.setColor( lineColor );
		
		Path2D.Float path = new Path2D.Float();
		for( int i=0; i<vertices.size(); i++ )
		{
			Vector2 p = vertices.get( i );
			Point pixel = getPixel( p );
			
			if( i==0 )
			{
				path.moveTo( pixel.x , pixel.y );
			}
			else
			{
				path.lineTo( pixel.x , pixel.y );
			}
			
		}
		
		g.draw( path );
		
		
		
		
		
	}
	
	
	public void drawArc( Vector2 center , float r , float startAngle , float arcAngle , Color lineColor , int linePixelThickness , Color fillColor ){
		
		int pixelCenterX = getPixelX( center.x );
		int pixelCenterY = getPixelY( center.y );
		int pixelR = getPixelDistance( r );
		
		int pixelStartX = pixelCenterX - pixelR;
		int pixelStartY = pixelCenterY - pixelR;
		int pixelD = pixelR*2;
		
		
		
//		if( fillColor != null )
//		{
//			g.setColor( fillColor );
//			g.fillArc( pixelStartX , pixelStartY , pixelD , pixelD , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );
//		}
//
//		if( lineColor != null )
//		{
//			Stroke oldStroke = g.getStroke();
//			Stroke newStroke = new BasicStroke( linePixelThickness );
//
//			g.setStroke( newStroke );
//			g.setColor( lineColor );
//			g.drawArc( pixelStartX , pixelStartY , pixelD , pixelD , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );
//
//			g.setStroke( oldStroke );
//		}

		

		Arc2D.Float arc = new Arc2D.Float( pixelStartX , pixelStartY , pixelD , pixelD , (float)Math.toDegrees( startAngle ) , (float)Math.toDegrees( arcAngle ) , Arc2D.PIE );
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fill( arc );
		}
		if( lineColor != null )
		{
			Stroke oldStroke = g.getStroke();
			Stroke newStroke = new BasicStroke( linePixelThickness );

			g.setStroke( newStroke );
			g.setColor( lineColor );
			g.draw( arc );

			g.setStroke( oldStroke );
		}
		
		
		
		
		
		
	}
	
	public void drawSlicedCircle( Vector2 center , float r , float angle , int n , Color lineColor , Color fillColor , Color arcColor ){
		
		drawCircle( center , r , lineColor , fillColor );
		
		float arcInterval = 2* PI/n;
		for( float arcAngle = 0; arcAngle < 2*PI; arcAngle += arcInterval )
		{
			drawArc( center , r , (angle + arcAngle-arcInterval/4) , arcInterval/2 , null , 0 , arcColor );
		}
		
		
	}
	
	
	
	
	public void drawString( String text , Color textColor , Vector2 position , int horizAlign , int vertAlign , float rotation ){
		
		
		Point pixel = getPixel( position );
		StringPainter.paintString( g , text , textColor , pixel.x , pixel.y , horizAlign , vertAlign , rotation );
		
	}
	
	
	public void drawRectGrid( float xInterval , float yInterval , Color gridColor , Font labelFont ){
		
		
		float xMin = getMinX();
		float xMax = getMaxX();
		float xStart = xMin - (xMin % xInterval) ;
		
		for( float x = xStart; x < xMax; x+=xInterval )
		{
			drawVerticalGridline( x , gridColor , labelFont );
		}
		
		
		
		float yMin = getMinY();
		float yMax = getMaxY();
		float yStart = yMin - (yMin % yInterval) ;
		
		for( float y = yStart; y < yMax; y+=yInterval )
		{
			drawHorizontalGridline( y , gridColor , labelFont );
		}
		
		
	}
	private void drawVerticalGridline( float x , Color lineColor, Font labelFont ){
		
		float yMin = getMinY();
		float yMax = getMaxY();
		
		Vector2 p1 = v( x , yMin );
		Vector2 p2 = v( x , yMax );
		drawLine( p1 , p2 , lineColor );
		
		
		
		String text = new DecimalFormat("#,##0").format(Math.rint(x));
		
		int pixelX = getPixelX( x ) + 2;
		int pixelY = 2;
		float rotation = (float) (Math.PI / 2);
		
		
		g.setFont( labelFont );
		StringPainter.paintString( g , text , lineColor , pixelX , pixelY , SwingConstants.LEFT , SwingConstants.BOTTOM , rotation );
		
		
	}
	private void drawHorizontalGridline( float y , Color lineColor, Font labelFont ){
		
		float xMin = getMinX();
		float xMax = getMaxX();
		
		Vector2 p1 = v( xMin , y );
		Vector2 p2 = v( xMax , y );
		
		drawLine( p1 , p2 , lineColor );
		
		
		
		String text = new DecimalFormat("#,##0").format(Math.rint(y));
		
		int pixelX = 2;
		int pixelY = getPixelY( y ) - 2;
		float rotation = 0;
		
		g.setFont( labelFont );
		StringPainter.paintString( g , text , lineColor , pixelX , pixelY , SwingConstants.LEFT , SwingConstants.BOTTOM , rotation );
		
		
	}
	
	public void drawPolarGrid( float rInterval , float angleInterval , Color gridColor , Font labelFont ){
		
		
		for( float r=0; r<1000; r+=rInterval )
		{
			drawRadialGridline( r , gridColor , labelFont );
		}
		
		for( float a=0; a<2*Math.PI; a+=angleInterval )
		{
			drawAngleGridline( a , gridColor , labelFont );
		}
		
	}
	private void drawRadialGridline( float r , Color lineColor , Font labelFont ){
		
		drawCircle( v(0,0) , r , lineColor , null );
		
		String text = new DecimalFormat("#,##0").format(Math.rint(r));;
		g.setFont( labelFont );
		drawString( text , lineColor , v(r,0) , SwingConstants.CENTER , SwingConstants.CENTER , 0 );
		
	}
	private void drawAngleGridline( float angle , Color lineColor , Font labelFont ){
		
		drawLine( v(0,0) , fromPolar(1000,angle) , lineColor );
		
	}
	
	
	
	
	
	
	
	
	
}
