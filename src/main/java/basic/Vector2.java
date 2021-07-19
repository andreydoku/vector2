package basic;

import java.awt.*;
import java.text.DecimalFormat;

public class Vector2 {
	
	public static final float PI = (float) Math.PI;
	public static final float PI_OVER_2 = (float) Math.PI / 2;
	public static final float PI_OVER_3 = (float) Math.PI / 3;
	public static final float PI_OVER_4 = (float) Math.PI / 4;
	public static final float PI_OVER_6 = (float) Math.PI / 6;
	public static final float TWO_PI = (float) Math.PI * 2;
	
	public static Vector2 ZERO = v( 0,0 );
	public static Vector2 ORIGIN = v( 0,0 );
	
	public float x;
	public float y;
	
	private Vector2(){
		this.x=0;
		this.y=0;
	}
	private Vector2( float x , float y ){
		this.x = x;
		this.y = y;
	}
	
	
	public Vector2 add( float x , float y ){
		
		return v( this.x + x , this.y + y );
		
	}
	public Vector2 add( Vector2 v ){
		
		return add( v.x , v.y );
		
	}
	public Vector2 addPolar( float r , float angle ){
		
		return this.add( fromPolar( r,angle ) );
		
	}
	
	public Vector2 sub( float x , float y ){
		
		return v( this.x - x , this.y - y );
		
	}
	public Vector2 sub( Vector2 v ){
		
		return sub( v.x , v.y );
		
	}
	
	public Vector2 mul( float a ){
		
		return v( x*a , y*a );
		
	}
	public Vector2 div( float a ){
		
		return v( x/a , y/a );
		
	}
	
	
	public float length(){
		
		return (float) Math.sqrt( x*x + y*y );
		
	}
	public float lengthSquared(){
		
		return x*x + y*y;
		
	}
	
	public float mag(){
		
		return this.length();
		
	}
	public float magSquared(){
		
		return this.lengthSquared();
		
	}
	
	public float angle(){
		
		float angle = (float) Math.atan2( y,x );
		return wrapToZeroTo2Pi( angle );//[ 0 , TWO_PI ]
	
	}
	public float degrees(){
		
		float radians = this.angle();
		return toDegrees( radians );
		
	}
	public String degreesString(){
		
		float angle = this.angle();
		float degrees = toDegrees( angle );
		
		
		
		//return new DecimalFormat( "0°" ).format( degrees );
		
		char degreeSymbol = 176;
		return new DecimalFormat( "0" ).format( degrees ) + degreeSymbol;
		
	}
	
	public Vector2 negate(){
		
		return v( -x , -y );
		
	}
	
	public Vector2 normal(){
		
		return this.mul( 1.0f/length() );
	
	}
	public Vector2 unit(){
		
		return this.mul( 1.0f/length() );
		
	}
	
	public Vector2 setLength( float length ){
		
		float angle = this.angle();
		return fromPolar( length , angle );
		
	}
	public Vector2 setAngle( float angle ){
		
		float length = this.length();
		return fromPolar( length , angle );
		
	}
	
	public Vector2 addAngle( float deltaAngle ){
		
		float length = this.length();
		float angle = this.angle();
		
		return fromPolar( length , angle+deltaAngle );
		
	}
	public Vector2 rotate( float deltaAngle ){
		
		return addAngle( deltaAngle );
		
	}
	
	public Vector2 addDegrees( float deltaDegrees ){
		
		return addAngle( toRadians( deltaDegrees ) );
		
	}
	public Vector2 rotateDegrees( float deltaDegrees ){
		
		return rotate( toRadians( deltaDegrees ) );
		
	}
	
	public Vector2 vectorTo( Vector2 p2 ){
	
		return p2.sub( this );
	
	}
	public float distanceTo( Vector2 p2 ){
	
		return vectorTo( p2 ).length();
	
	}
	public float angleTo( Vector2 p2 ){
		
		return vectorTo( p2 ).angle();
		
	}
	public Vector2 midpoint( Vector2 p2 ){
		
		return vectorTo(p2).mul( 0.5f ).add( this );
		
	}
	
	
	public float dot( Vector2 v ){
		
		return ( this.x * v.x )   +  ( this.y * v.y );
		
	}
	
	public Vector2 projectOnto( Vector2 v ){
		
		//                         [         k         ] * v
		//projection of u onto v = [ (u dot v) / |v|^2 ] * v
		
		float k = this.dot( v ) / v.lengthSquared();
		return v.mul( k );
		
	}
	
	public Point toPoint(){
		
		int intX = (int)Math.rint( this.x );
		int intY = (int)Math.rint( this.y );
		
		return new Point( intX , intY );
		
	}
	
	@Override
	public String toString() {
		return x + " , " + y;
	}
	public String toPolarString(){
		
		return new DecimalFormat( "0.0" ).format( length() ) + "," + getDegreesString2( angle() );
		
	}
	
	
	
	
	
	
	
	
	
	
	
	public static Vector2 v( float x , float y ){
		
		return new Vector2( x,y );
		
	}
	public static Vector2 fromPolar( float r , float angle ){
	
		float x = (float)(r*Math.cos( angle ));
		float y = (float)(r*Math.sin( angle ));
		
		return v(x,y);
		
	}
	
	//give angle in the range [ 0 , TWO_PI ]
	public static float wrapToZeroTo2Pi( float angle ){
		
		float THRESHOLD = 0.0001f;
		if( angle >= -THRESHOLD && angle <= THRESHOLD )
		{
			return 0;
		}
		
		float remainder = angle % TWO_PI;
		if( remainder < 0 )
		{
			remainder += TWO_PI;
		}
		
		
		if( remainder == -0 )
		{
			remainder = 0;
		}
		
		return remainder;
		
	}
	
	public static float toDegrees( float radians ){
		
		//return wrapTo2Pi(radians) * 180/PI;
		return radians * 180/PI;
		
	}
	public static float toRadians( float degrees ){
		
		return  degrees * PI/180 ;
		
	}
	
	public static String getDegreesString( float angle ){
		
		float degrees = toDegrees( angle );
		char degreeSymbol = 176;
		return new DecimalFormat( "0" ).format( degrees ) + degreeSymbol;
		
	}
	public static String getDegreesString2( float angle ){
		
		float degrees = toDegrees( angle );
		return new DecimalFormat( "0°" ).format( degrees );
		
	}
	
	public static float dotProduct( Vector2 v1 , Vector2 v2 ){
		
		return ( v1.x * v2.x )   +  ( v1.y * v2.y );
		
	}
	
	public static Vector2 getVector( Vector2 p1 , Vector2 p2 ){
		
		return p2.sub( p1 );
		
	}
	public static float getDistanceTo( Vector2 p1 , Vector2 p2 ){
		
		return getVector(p1,p2).length();
		
	}
	public static float getAngleTo( Vector2 p1 , Vector2 p2 ){
		
		return getVector(p1,p2).angle();
		
	}
	public static Vector2 midpoint( Vector2 p1 , Vector2 p2 ){
		
		return getVector(p1,p2).mul( 0.5f ).add( p1 );
		
	}
	
	
	public static Vector2 getClosestPointOnLine( Vector2 p , Vector2 a , Vector2 b , boolean enforceEndpoints )	{
		//line defined by a-b
		//point p
		//location on line a-b, which is closest to a
		
		Vector2 ap = p.sub( a );
		Vector2 ab = b.sub( a );
		
		float abMagSquared = ab.magSquared();
		float apDotab = ap.dot( ab );
		
		//t, value from 0-1, represents where on the line it is
		//t=0  =>  at starting point a
		//t=1  =>  at endpoint b
		//if t is outside the range of the endpoints
		float t = apDotab / abMagSquared;
		
		float x = a.x + ab.x*t;
		float y = a.y + ab.y*t;
		
		if( t < 0 )
		{
			return a;
		}
		if( t > 1 )
		{
			return b;
		}
		
		return v( x , y );
		
	}
	
	public static float scalarProjection( Vector2 b , Vector2 a ){
		
		return a.dot( b ) / a.lengthSquared();
		
	}
	public static Vector2 vectorProjection( Vector2 u , Vector2 v ){
		
		//                         [         k         ] * v
		//projection of u onto v = [ (u dot v) / |v|^2 ] * v
		
		float k = u.dot( v ) / v.lengthSquared();
		return v.mul( k );
		
	}
	
	
	
}
