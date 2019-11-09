package particles;

import basic.Vector2;
import lombok.*;

import static basic.Vector2.v;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Particle {
	
	
	private Vector2 position = v( 0,0 );
	private Vector2 velocity = v( 0,0 );
	private Vector2 acceleration = v( 0,0 );
	
	
	public void changePosition( Vector2 deltaP ){
	
		position = position.add( deltaP );
	
	}
	public void changeVelocity( Vector2 deltaV ){
		
		velocity = velocity.add( deltaV );
		
	}
	public void changeAcceleration( Vector2 deltaA ){
		
		acceleration = acceleration.add( deltaA );
		
	}
	
	public float getSpeed(){
		
		return velocity.length();
		
	}
	
	public void updatePosition( float deltaT ){
		
		//p = 0.5at^2 + vt
		Vector2 deltaP = acceleration.mul( 0.5f*deltaT*deltaT ).add( velocity.mul( deltaT ) );
		changePosition( deltaP );
		
		//v = at
		Vector2 deltaV = acceleration.mul( deltaT );
		changeVelocity( deltaV );
		
	}
	
	
}
