package stringpainter;

import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class StringPainter {
	
	public static void paintString( Graphics2D g , String text , Color textColor , int x , int y , int horizAlign , int vertAlign , double rotation ){
		
		Rectangle bounds = getStringBounds( g , text , x , y );
		
		int newx = x;
		int newy = y;
		
		String vertString = "";
		vertString += "BOTTOM = " + SwingConstants.BOTTOM + "   ";
		vertString += "CENTER = " + SwingConstants.CENTER + "   ";
		vertString += "TOP = "    + SwingConstants.TOP;
		String horizString = "";
		horizString += "LEFT = " + SwingConstants.LEFT + "   ";
		horizString += "CENTER = " + SwingConstants.CENTER + "   ";
		horizString += "RIGHT = "    + SwingConstants.RIGHT;
		
		switch( vertAlign )
		{
			case SwingConstants.BOTTOM: newy = y;break;
			case SwingConstants.CENTER: newy = y + bounds.height/2;break;
			case SwingConstants.TOP:	newy = y + bounds.height;break;
			default: throw new IllegalArgumentException( "illegal vert align: " + vertAlign + "   " + vertString );
		}
		switch( horizAlign )
		{
			case SwingConstants.LEFT: newx = x;break;
			case SwingConstants.CENTER: newx = x - bounds.width/2;break;
			case SwingConstants.RIGHT:	newx = x - bounds.width;break;
			default: throw new IllegalArgumentException( "illegal vert align: " + vertAlign + "   " + horizString );
		}
		bounds.x = newx;
		bounds.y = newy-bounds.height;
		
		
		g.rotate( rotation , x , y );
		
//		g.setColor( Color.white );
//		g.draw( bounds );
		
		g.setColor( textColor );
		g.drawString( text , newx , newy );
		
		g.rotate( -rotation , x , y );
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	public static void paintString( Graphics2D g , String text , Font font , Color outlineColor , Color fillColor , Stroke stroke , int x , int y , int horizAlign , int vertAlign ){
		
		
		
		//Rectangle bounds = getStringBounds( g , text , x , y );
		FontRenderContext frc = g.getFontRenderContext();
		TextLayout textLayout = new TextLayout( text , font , frc );
		Shape outline = textLayout.getOutline( null );
		
		Rectangle bounds = outline.getBounds();
		
		
		
		
		int newx = x;
		int newy = y;
		
		String vertString = "";
		vertString += "BOTTOM = " + SwingConstants.BOTTOM + "   ";
		vertString += "CENTER = " + SwingConstants.CENTER + "   ";
		vertString += "TOP = "    + SwingConstants.TOP;
		String horizString = "";
		horizString += "LEFT = " + SwingConstants.LEFT + "   ";
		horizString += "CENTER = " + SwingConstants.CENTER + "   ";
		horizString += "RIGHT = "    + SwingConstants.RIGHT;
		
		switch( vertAlign )
		{
			case SwingConstants.BOTTOM: newy = y;break;
			case SwingConstants.CENTER: newy = y + bounds.height/2;break;
			case SwingConstants.TOP:	newy = y + bounds.height;break;
			default: throw new IllegalArgumentException( "illegal vert align: " + vertAlign + "   " + vertString );
		}
		switch( horizAlign )
		{
			case SwingConstants.LEFT: newx = x;break;
			case SwingConstants.CENTER: newx = x - bounds.width/2;break;
			case SwingConstants.RIGHT:	newx = x - bounds.width;break;
			default: throw new IllegalArgumentException( "illegal vert align: " + vertAlign + "   " + horizString );
		}
		bounds.x = newx;
		bounds.y = newy-bounds.height;
		
		
		
		AffineTransform origTransform = g.getTransform();
		
		AffineTransform transform = new AffineTransform();
		transform.translate( newx , newy );
		g.setTransform( transform );
		
		
		if( fillColor != null )
		{
			g.setColor( fillColor );
			g.fill( outline );
		}
		
		
		//outline
		if( outlineColor != null )
		{
			g.setStroke( stroke );
			g.setColor( outlineColor );
			g.draw( outline );
		}
		
		
		
		
		
		
		g.setTransform( origTransform );
		
		
		//g.setColor( Color.red );
		//g.draw( bounds );
		
		
		
		
		
		
		
		
		
		
	}
	
	
	public static Rectangle getStringBounds( Graphics2D g , String text , int x , int y ){
		
		FontMetrics fm = g.getFontMetrics( g.getFont() );
		
		
		//int width = fm.stringWidth(someString);
		
		int A = fm.getAscent();
		//int L = fm.getLeading();
		int D = fm.getDescent();
		
		
		
		Rectangle2D rect = fm.getStringBounds( text , g );
		int h = A-D;
		int w = (int) rect.getWidth();
		
		return new Rectangle( x , y-h , w , h );
		
		
		
		
		
		
	}
	public static int getStringWidth( Graphics2D g , String text ){
		
		if( text == null )
		{
			return 0;
		}
		
		FontMetrics fm = g.getFontMetrics( g.getFont() );
		
		//int A = fm.getAscent();
		//int L = fm.getLeading();
		//int D = fm.getDescent();
		
		
		
		Rectangle2D rect = fm.getStringBounds( text , g );
		if( rect != null )
		{
			int w = (int) rect.getWidth();
			//int h = A-D;
			
			return w;
		}
		else
		{
			return 0;
		}
		
		
	}
	public static int getStringHeight( Graphics2D g ){
		
		FontMetrics fm = g.getFontMetrics( g.getFont() );
		
		int A = fm.getAscent();
		//int L = fm.getLeading();
		int D = fm.getDescent();
		
		int h = A-D;
		
		return h;
		
	}
	
	
}
