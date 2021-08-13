package math;

import java.util.List;
import java.util.stream.DoubleStream;

import static java.lang.Math.PI;
import static java.lang.Math.sqrt;

public class MyMath {

	//circle area and radius
	public static double calculateArea( double r ){

		//A = πr^2, r = (A/π)^(0.5)

		return PI*r*r;

	}
	public static double calculateRadius( double area ){

		//A = πr^2, r = (A/π)^(0.5)
		return sqrt( area/PI );

	}

	public static double sum( List<Double> values ){

		double sum = 0;
		for ( double value : values )
		{
			sum += value;
		}
		return sum;

	}
	public static double sum( double... values ){

		double sum = 0;
		for ( double value : values )
		{
			sum += value;
		}
		return sum;
	}

	public static double avg( List<Double> values ){

		if( values.isEmpty() )
		{
			throw new IllegalArgumentException( "cannot compute average on an empty list" );
		}

		return sum(values) / values.size();

	}
	public static double avg( double... values ){

		if( values.length == 0 )
		{
			throw new IllegalArgumentException( "cannot compute average on an empty list" );
		}

		return sum(values) / values.length;
	}
	
	public static double map( double in , double minIn , double maxIn , double minOut , double maxOut ){
		
		return (in - minIn) * (maxOut - minOut) / (maxIn - minIn) + minOut;
		
	}
}
