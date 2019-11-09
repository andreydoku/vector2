package canvas.enclosed;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.UpdateCanvas;
import lombok.Getter;
import stringpainter.StringPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.util.Random;

import static basic.Vector2.v;

public abstract class RoundCanvas extends UpdateCanvas {
	
	@Getter
	private float r;
	
	public RoundCanvas( float r ){
		
		if( r<= 0 ) throw new IllegalArgumentException( "RoundCanvas(): " + "r has to be positive, r = " + r );
		
		this.r = r;
		
	}
	
	
	
	public boolean isInBounds( Vector2 point , float buffer ){
		
		
		float distToCenterSquared = point.lengthSquared();
		float rMinusBufferSquared = (r-buffer)*(r-buffer);
		return distToCenterSquared <= rMinusBufferSquared;
		
		
	}
	public Vector2 getRandomPosition( float buffer ){
		
		float randomR = getRandomFloat( -r+buffer , r-buffer );
		float randomAngle = getRandomFloat( 0 , 2*Vector2.PI );
		
		return Vector2.fromPolar( randomR , randomAngle );
		
	}
	public static float getRandomFloat( float min , float max ){
		
		float r = new Random().nextFloat();
		return min + r*(max-min);
		
	}
	
	public void draw( Graphics2D g ){
	
		//super.draw( g );
		
		drawInnerBackground( g );
		drawStuff( g );
		drawOuterBackground( g );
		
		String timeString = getTimeString();
		StringPainter.paintString( g , timeString , new Color(60,60,60) , 2 , 2 , SwingConstants.LEFT , SwingConstants.TOP , 0 );
		
	}
	public abstract void drawStuff( Graphics2D g );
	public void drawInnerBackground( Graphics2D g ){
		
//		Color color = new Color( 170,170,175 );
//		Color brighter = new Color( 230,230,230 );
//		DrawingMethods.drawGradientCircle( g , this , v(0,0) , r , brighter , color );
		
		DrawingMethods.drawCircle( g , this , v(0,0) , r , null , new Color(43,43,43) );
	
	}
	public void drawOuterBackground( Graphics2D g ){
		
		int pixelR = getPixelDistance( r );
		
		Rectangle rectangle = new Rectangle( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
		Area recArea = new Area( rectangle );
		
		Ellipse2D ellipse = new Ellipse2D.Double();
		ellipse.setFrame( getPixelX( -r ) , getPixelY( +r ) , pixelR*2 , pixelR*2 );
		Area ellipseArea = new Area( ellipse );
		
		recArea.subtract( ellipseArea );
		
		
		
		g.setColor( Color.lightGray );
		g.fill( recArea );
	
	}
	
	
	
}
