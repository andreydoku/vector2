package math;

import basic.Vector2;

import static basic.Vector2.fromPolar;
import static java.lang.Math.PI;

public class Random {

	public static double randomDoubleMinMax( double min , double max ){

		double r = new java.util.Random().nextDouble();

		return (max-min)*r + min;

	}
	public static double randomDoubleCenterDelta( double center , double delta ){

		return randomDoubleMinMax( center-delta , center+delta );

	}

	public static int randomInt( int min , int max ){

		return new java.util.Random().nextInt( max-min+1 ) + min;

	}
	
	public static double randomAngle(){
		
		return randomDoubleMinMax( 0 , 2*PI );
		
	}
	public static Vector2 randomAngleVector( double r ){
		
		return fromPolar( r , randomAngle() );
		
	}
	
	public static boolean randomChance( double chance ){
		
		double random = new java.util.Random().nextDouble();
		return ( random < chance );
		
	}

}
