package canvas;

import basic.Vector2;
import stringpainter.StringPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.text.DecimalFormat;

import static basic.Vector2.*;

public class DrawingMethods {
	
	
	public static void drawLine( Graphics2D g , CoordinateCanvas board , Vector2 p1 , Vector2 p2 , Color color ){
		
		Point pixel1 = board.getPixel( p1 );
		Point pixel2 = board.getPixel( p2 );
		
		g.setColor( color );
		g.drawLine( pixel1.x , pixel1.y , pixel2.x , pixel2.y );
		
	}
	public static void drawLine( Graphics2D g , CoordinateCanvas board , Vector2 p1 , Vector2 p2 , Color color , int pixelThickness ){
		
		Point pixel1 = board.getPixel( p1 );
		Point pixel2 = board.getPixel( p2 );
		
		Stroke oldStroke = g.getStroke();
		Stroke newStroke = new BasicStroke( pixelThickness );
		
		g.setStroke( newStroke );
		g.setColor( color );
		g.drawLine( pixel1.x , pixel1.y , pixel2.x , pixel2.y );
		
		g.setStroke( oldStroke );
		
	}
	
	public static void drawCircle( Graphics2D g , CoordinateCanvas board , Vector2 center , float r , Color lineColor , Color fillColor ){
		
		// (x,y) = center of the circle
		// lineColor and fillColor can be set to null to avoid drawing it
		
		
		Point pixelC = board.getPixel( center );
		int pixelR = board.getPixelDistance( r );
		
		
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
	public static void drawGradientCircle( Graphics2D g , CoordinateCanvas canvas , Vector2 center , float r , Color centerColor , Color outerColor ){
		
		// (x,y) = center of the circle
		// lineColor and fillColor can be set to null to avoid drawing it
		
		Point pixelC = canvas.getPixel( center );
		int pixelR = canvas.getPixelDistance( r );
		
		if( pixelR == 0 )
		{
			return;
		}
		
		RadialGradientPaint rgp = new RadialGradientPaint( pixelC.x , pixelC.y , pixelR , new float[] { 0.0f, 1.0f },  new Color[] { centerColor , outerColor } );
		
		g.setPaint( rgp );
		g.fillOval( pixelC.x - pixelR , pixelC.y - pixelR , pixelR*2 , pixelR*2 );
		
		
	}
	
	
	
	
	public static void drawArc( Graphics2D g , CoordinateCanvas board , Vector2 center , float r , float startAngle , float arcAngle , Color lineColor , int linePixelThickness , Color fillColor ){
		
		int pixelCenterX = board.getPixelX( center.x );
		int pixelCenterY = board.getPixelY( center.y );
		int pixelR = board.getPixelDistance( r );

		int pixelStartX = pixelCenterX - pixelR;
		int pixelStartY = pixelCenterY - pixelR;
		int pixelD = pixelR*2;
		
		
		
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fillArc( pixelStartX , pixelStartY , pixelD , pixelD , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );
		}

		if( lineColor != null )
		{
			Stroke oldStroke = g.getStroke();
			Stroke newStroke = new BasicStroke( linePixelThickness );

			g.setStroke( newStroke );
			g.setColor( lineColor );
			g.drawArc( pixelStartX , pixelStartY , pixelD , pixelD , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );

			g.setStroke( oldStroke );
		}
		
		
		
		
		
//		int pixelXStart = board.getPixelX( center.x - r );
//		int pixelYStart = board.getPixelY( center.y + r );
//		int pixelDiameter = board.getPixelDistance( r*2 );
//
//
//
//		if( fillColor != null )
//		{
//			g.setColor( fillColor );
//			g.fillArc( pixelXStart , pixelYStart , pixelDiameter , pixelDiameter , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );
//		}
//
//		if( lineColor != null )
//		{
//			Stroke oldStroke = g.getStroke();
//			Stroke newStroke = new BasicStroke( linePixelThickness );
//
//			g.setStroke( newStroke );
//			g.setColor( lineColor );
//			g.drawArc( pixelXStart , pixelYStart , pixelDiameter , pixelDiameter , (int)Math.rint( Math.toDegrees( startAngle ) ) , (int)Math.rint( Math.toDegrees( arcAngle ) ) );
//
//			g.setStroke( oldStroke );
//		}
		
		
		
		

//		Arc2D.Float arc = new Arc2D.Float( pixelX - pixelR , pixelY - pixelR , pixelR*2 , pixelR*2 , (float)Math.toDegrees( startAngle ) , (float)Math.toDegrees( arcAngle ) , Arc2D.OPEN );
//		if( fillColor != null )
//		{
//			g.setColor( fillColor );
//			g.fill( arc );
//		}
//		if( lineColor != null )
//		{
//			Stroke oldStroke = g.getStroke();
//			Stroke newStroke = new BasicStroke( linePixelThickness );
//
//			g.setStroke( newStroke );
//			g.setColor( lineColor );
//			g.draw( arc );
//
//			g.setStroke( oldStroke );
//		}
	
	
	
	
	
	
	}
	
	
	
	
	
	
	public static void drawString( Graphics2D g , CoordinateCanvas board , String text , Color textColor , Vector2 position , int horizAlign , int vertAlign , float rotation ){
		
		
		Point pixel = board.getPixel( position );
		StringPainter.paintString( g , text , textColor , pixel.x , pixel.y , horizAlign , vertAlign , rotation );
		
	}
	
	
	public static void drawRectGrid( Graphics2D g , CoordinateCanvas board , float xInterval , float yInterval , Color gridColor , Font labelFont ){
		
		
		float xMin = board.getMinX();
		float xMax = board.getMaxX();
		float xStart = xMin - (xMin % xInterval) ;
		
		for( float x = xStart; x < xMax; x+=xInterval )
		{
			drawVerticalGridline( g , board , x , gridColor , labelFont );
		}
		
		
		
		float yMin = board.getMinY();
		float yMax = board.getMaxY();
		float yStart = yMin - (yMin % yInterval) ;
		
		for( float y = yStart; y < yMax; y+=yInterval )
		{
			drawHorizontalGridline( g , board , y , gridColor , labelFont );
		}
		
		
	}
	private static void drawVerticalGridline( Graphics2D g , CoordinateCanvas board , float x , Color lineColor, Font labelFont ){
		
		float yMin = board.getMinY();
		float yMax = board.getMaxY();
		
		Vector2 p1 = v( x , yMin );
		Vector2 p2 = v( x , yMax );
		drawLine( g , board , p1 , p2 , lineColor );
		
		
		
		String text = new DecimalFormat("#,##0").format(Math.rint(x));
		
		int pixelX = board.getPixelX( x ) + 2;
		int pixelY = 2;
		float rotation = (float) (Math.PI / 2);
		
		
		g.setFont( labelFont );
		StringPainter.paintString( g , text , lineColor , pixelX , pixelY , SwingConstants.LEFT , SwingConstants.BOTTOM , rotation );
		
		
	}
	private static void drawHorizontalGridline( Graphics2D g , CoordinateCanvas board , float y , Color lineColor, Font labelFont ){
		
		float xMin = board.getMinX();
		float xMax = board.getMaxX();
		
		Vector2 p1 = v( xMin , y );
		Vector2 p2 = v( xMax , y );
		
		drawLine( g , board , p1 , p2 , lineColor );
		
		
		
		String text = new DecimalFormat("#,##0").format(Math.rint(y));
		
		int pixelX = 2;
		int pixelY = board.getPixelY( y ) - 2;
		float rotation = 0;
		
		g.setFont( labelFont );
		StringPainter.paintString( g , text , lineColor , pixelX , pixelY , SwingConstants.LEFT , SwingConstants.BOTTOM , rotation );
		
		
	}
	
	public static void drawPolarGrid( Graphics2D g , CoordinateCanvas canvas , float rInterval , float angleInterval , Color gridColor , Font labelFont ){
		
		
		for( float r=0; r<1000; r+=rInterval )
		{
			drawRadialGridline( g , canvas , r , gridColor , labelFont );
		}
		
		for( float a=0; a<2*Math.PI; a+=angleInterval )
		{
			drawAngleGridline( g , canvas , a , gridColor , labelFont );
		}
		
	}
	private static void drawRadialGridline( Graphics2D g , CoordinateCanvas canvas , float r , Color lineColor , Font labelFont ){
		
		drawCircle( g , canvas , v(0,0) , r , lineColor , null );
		
		String text = new DecimalFormat("#,##0").format(Math.rint(r));;
		g.setFont( labelFont );
		drawString( g , canvas , text , lineColor , v(r,0) , SwingConstants.CENTER , SwingConstants.CENTER , 0 );
	
	}
	private static void drawAngleGridline( Graphics2D g , CoordinateCanvas canvas , float angle , Color lineColor , Font labelFont ){
		
		drawLine( g , canvas , v(0,0) , fromPolar(1000,angle) , lineColor );
		
	}
	
	
	public static void drawMouseCoordinates( Graphics2D g , InputCanvas canvas , Color color ){
		
		Vector2 mouse = canvas.getMouseLocation();
		if( mouse == null )
		{
			return;
		}
		
		DecimalFormat f = new DecimalFormat( "#,##0" );
		String xString = f.format(  Math.rint( mouse.x )  );
		String yString = f.format(  Math.rint( mouse.y )  );
		
		String text = "(" + xString + "," + yString + ")";
		Vector2 textPosition = mouse.add( 0,canvas.getDistance( 7 ) );
		drawString( g , canvas , text , color , textPosition , SwingConstants.CENTER , SwingConstants.BOTTOM , 0 );
		
	}
	
	
	
	
	
}
