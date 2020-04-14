package canvas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelListener;

public class Canvas {
	
	
	private JPanel panel;
	protected Graphics2D g;
	
	public Canvas(){
		
		panel = new JPanel(){
			
			protected void paintComponent( Graphics gfx ) {
				
				super.paintComponent( gfx );
				g = (Graphics2D) gfx;
				g.setRenderingHint( RenderingHints.KEY_ANTIALIASING , RenderingHints.VALUE_ANTIALIAS_ON );
				g.setRenderingHint( RenderingHints.KEY_TEXT_ANTIALIASING , RenderingHints.VALUE_TEXT_ANTIALIAS_ON );
				g.setRenderingHint( RenderingHints.KEY_COLOR_RENDERING , RenderingHints.VALUE_COLOR_RENDER_QUALITY );
				
				draw();
				
			}
			
		};
		
		
		
	}
	
	public void addToContainer( Container container ){
		
		container.add( panel );
		
	}
	
	protected void addMouseListener( MouseListener ml ){
		
		panel.addMouseListener( ml );
		
	}
	protected void addMouseMotionListener( MouseMotionListener mml ){
		
		panel.addMouseMotionListener( mml );
		
	}
	protected void addMouseWheelListener( MouseWheelListener mwl ){
		
		panel.addMouseWheelListener( mwl );
		
	}
	protected void addKeyListener( KeyListener keyListener ){
		
		panel.addKeyListener( keyListener );
		panel.setFocusable( true );
		
	}
	
	
	public int getPixelWidth(){
		
		return panel.getWidth();
		
	}
	public int getPixelHeight(){
		
		return panel.getHeight();
		
	}
	
	
	
	public void draw(){
		
		g.setColor( new Color(43,43,43) );
		g.fillRect( 0 , 0 , this.getPixelWidth() , this.getPixelHeight() );
	
	}
	public void redraw(){
		
		panel.repaint();
		
	}
	
	
	public static void demo( Canvas canvas ){
		
		JFrame frame = new JFrame();
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setVisible( true );
		
		canvas.addToContainer( frame );
		canvas.redraw();
		
	}
	
	
	
}
