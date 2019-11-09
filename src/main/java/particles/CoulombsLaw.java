package particles;

import basic.Vector2;

public class CoulombsLaw {
	
	
	public static float coulombsLaw( float k , float q1 , float q2 , float distSquared ){
	
		return k*q1*q2 / distSquared;
	
	}
	
	//Force applied on vector 2 (due to charged particle 2)
	public static Vector2 coulombsLaw( float k , Vector2 position1 , float charge1 , Vector2 position2 , float charge2 ){
		
		float distSquared = position1.sub( position2 ).lengthSquared();
		return position1.sub( position2 ).unit().mul( k*charge1*charge2/distSquared );
		
	}
	
}
