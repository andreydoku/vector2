package canvas;




import stringpainter.StringPainter;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;


public abstract class UpdateCanvas extends InputCanvas{
	
	
	private Timer timer;
	private int intervalInMillis = (int) (1000.0/100);
	
	private float time = 0;
	private boolean isPaused = true;
	
	
	ArrayList<String> timeStamps = new ArrayList<String>();
	
	
	
	public UpdateCanvas(){
		
		timer = new Timer( intervalInMillis , e -> updateAndRedraw() );
		timer.start();
	
	}
	
	private void updateAndRedraw(){
		
		long startTime = System.currentTimeMillis();
		
		if( !isPaused )
		{
			float deltaT = this.getIntervalInSeconds();
			this.time += deltaT;
			
			
			
			update( deltaT );
		}
		
		redraw();
		
		long endTime = System.currentTimeMillis();
		long delta = endTime - startTime;
		
		timeStamps.add( startTime + "\t" + endTime );
		
	}
	public abstract void update( float deltaT );
	
	public void draw( Graphics2D g ) {
		
		super.draw( g );
		
		String timeString = getTimeString();
		StringPainter.paintString( g , timeString , new Color(60,60,60) , 2 , 2 , SwingConstants.LEFT , SwingConstants.TOP , 0 );
		
	}
	
	public float getIntervalInSeconds(){
		
		return ( (float)intervalInMillis ) / 1000;
	
	}
	public String getTimeString(){
		
		return formatTime( this.time );
		
	}
	
	public void setPaused( boolean paused ){
		
		this.isPaused = paused;
		
	}
	public void pause(){
		
		this.isPaused = true;
		
		
		
		
	}
	public void resume(){
		
		this.isPaused = false;
		
	}
	public void togglePaused(){
		
		this.isPaused = !this.isPaused;
		
		System.out.println( "===== timestamps:  worldTime / system time " );
		for( String timeStamp : timeStamps )
		{
			System.out.println( timeStamp );
		}
	
	}
	
	
	
	public static String formatTime( double seconds ){
		
		
		if( seconds == Double.POSITIVE_INFINITY )
		{
			return "∞";
		}
		
		double s = 0;
		double m = 0;
		double h = 0;
		
		
		h = Math.floor( seconds / 3600 );
		m = Math.floor( (seconds-h*3600) / 60 );
		s = seconds - h*3600 - m*60;
		
		DecimalFormat f = new DecimalFormat( "00" );
		
		if( h == 0 )
		{
			return new DecimalFormat( "0" ).format( m ) + ":" + f.format( s );
		}
		else
		{
			return f.format( h ) + ":" + f.format( m ) + ":" + f.format( s );
		}
		
		
		
	}
	
	
}
