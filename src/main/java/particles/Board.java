package particles;

import basic.Vector2;
import canvas.DrawingMethods;
import canvas.enclosed.RoundCanvas;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static basic.Vector2.fromPolar;
import static basic.Vector2.v;

public class Board extends RoundCanvas {
	
	public static final float PARTICLE_RADIUS = 4;
	public static final Color POSITIVE_COLOR = Color.GREEN.darker().darker();
	public static final Color NEGATIVE_COLOR = Color.RED.darker().darker();
	
	public static final float COULOMBS_CONSTANT = 10000;
	float maxMagnitude = 5000f;
	
	private ArrayList<ChargedParticle> particles = new ArrayList<ChargedParticle>();
	
	public Board( float r ){
		
		super( r );
		
//		addRandomLocation( 1 );
//		addRandomLocation( 1 );
//
//		addRandomLocation( -1 );
//		addRandomLocation( -1 );



//		add( +1 , v(-100,0) );
//		add( +1 , v(+100,0) );
//
//		add( -1 , v(0,-100) );
//		add( -1 , v(0,+100) );
		
		addMultipleRandom( 20 , +10 );
		addMultipleRandom( 40 , -1 );
		
		
	}
	public void add( int charge , Vector2 pos ){
		
		particles.add( new ChargedParticle( charge , pos ) );
		
	}
	public void addRandom( int charge ){
		
		Vector2 randomLocation = this.getRandomPosition( PARTICLE_RADIUS );
		this.particles.add( new ChargedParticle( charge , randomLocation ) );
		
	}
	public void addMultipleRandom( int count , int charge ){
		
		for( int i=0; i<count; i++ )
		{
			addRandom( charge );
		}
		
	}
	
	@Override
	public void drawStuff( Graphics2D g ) {
		
		DrawingMethods.drawPolarGrid( g , this , 100 , Vector2.PI_OVER_6 , new Color(60,60,60) , new Font( "Arial" , Font.PLAIN , 9 ) );
		
		particles.forEach( particle -> drawParticle( g , particle ) );
		
	}
	public void drawParticle( Graphics2D g , ChargedParticle cp ){
		
		Color particleColor = cp.isPositive() ? POSITIVE_COLOR : NEGATIVE_COLOR;
		DrawingMethods.drawCircle( g , this , cp.getPosition() , PARTICLE_RADIUS , Color.white , particleColor );
		
	}
	
	@Override
	public void update( float deltaT ) {
		
		applyCoulombsLaw();
		particles.forEach( particle -> checkBoundaryCollision( particle ) );
		particles.forEach( particle -> particle.updatePosition( deltaT ) );
		
	}
	private void applyCoulombsLaw(){
		
		for( int i=0; i<particles.size(); i++ )
		{
			ChargedParticle p1 = particles.get( i );
			p1.setAcceleration( v( 0,0 ) );
		}
		
		for( int i=0; i<particles.size()-1; i++ )
		{
			for( int j=1; j<particles.size(); j++ )
			{
				if( i == j )
				{
					continue;
				}
				
				ChargedParticle p1 = particles.get( i );
				ChargedParticle p2 = particles.get( j );
				
				
				applyCoulombsLaw( p1 , p2 );
				
			}
		}
		
		
		
	}
	private void applyCoulombsLaw( ChargedParticle p1 , ChargedParticle p2 ){
	
		Vector2 forceAppliedTo1 = CoulombsLaw.coulombsLaw( COULOMBS_CONSTANT , p1.getPosition() , p1.getCharge() , p2.getPosition() , p2.getCharge() );
		
		
		if( forceAppliedTo1.length() > maxMagnitude ){
			forceAppliedTo1 = forceAppliedTo1.normal().mul( maxMagnitude );
		}
		
		float mass1 = Math.abs( p1.getCharge() );
		float mass2 = Math.abs( p2.getCharge() );
		
		p1.changeAcceleration( forceAppliedTo1.div( mass1 ) );
		p2.changeAcceleration( forceAppliedTo1.div( mass2 ).negate() );
		
//		p1.changeAcceleration( forceAppliedTo1.div( mass1 ) );
//		p2.changeAcceleration( forceAppliedTo1.div( mass2 ).negate() );
		
	}
	
	private void checkBoundaryCollision( Particle p ){
		
		if( !isInBounds( p.getPosition() , PARTICLE_RADIUS ) )
		{
			//this.pause();
			
//			System.out.println( "boundary collision occured!" );
//			System.out.println( "speed: " + p.getVelocity().length() + "   " + "angle: " + p.getVelocity().degreesString() );
//			System.out.println( "direction if facing the boundary directly: " + p.getPosition().degreesString() );
			
			//velocity vector
			Vector2 vel = p.getVelocity();
			
			//vector: from center to wall, which is perpendicular to the wall, facing it
			Vector2 toWall = p.getPosition();
			
			
			Vector2 velCompomentPerpendicularToWall = vel.projectOnto( toWall );
			Vector2 velCompomentParallelToWall = vel.sub( velCompomentPerpendicularToWall );
			
			float bounce = 0.5f;
			Vector2 resultVelocity = velCompomentParallelToWall.sub( velCompomentPerpendicularToWall.mul( bounce ) );
			p.setVelocity( resultVelocity );
			
			
			//adjust position so it's not out of bounds
			p.setPosition( fromPolar( this.getR()-PARTICLE_RADIUS-0.1f , p.getPosition().angle() ) );
			
		}
		
	}
	
	public static void main( String[] args ) {
		
		JFrame frame = new JFrame();
		frame.setSize( 816,839 );
		frame.setLocationRelativeTo( null );
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		frame.setVisible( true );
		
		Board board = new Board( 500 );
		board.addToContainer( frame );
		
		//canvas.setCenter( 100 , 100 );
		board.setZoom( 1 );
		board.redraw();
		
		board.resume();
		
	}
	
	
}
