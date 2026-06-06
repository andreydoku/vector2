package andrey.vector2;

import java.awt.Point;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class Vector2 {
	
	public static final double PI        = Math.PI;
	public static final double PI_OVER_2 = Math.PI / 2;
	public static final double PI_OVER_3 = Math.PI / 3;
	public static final double PI_OVER_4 = Math.PI / 4;
	public static final double PI_OVER_6 = Math.PI / 6;
	public static final double TWO_PI    = Math.PI * 2;
	
	public static Vector2 ZERO = v( 0,0 );
	public static Vector2 ORIGIN = v( 0,0 );
	
	
	public double x;
	public double y;
	
	
	private Vector2(){
		this.x=0;
		this.y=0;
	}
	private Vector2( double x , double y ){
		this.x = x;
		this.y = y;
	}
	
	
	public Vector2 add( double x , double y ){
		
		return v( this.x + x , this.y + y );
		
	}
	public Vector2 add( Vector2 v ){
		
		return add( v.x , v.y );
		
	}
	public Vector2 addPolar( double r , double angle ){
		
		return this.add( fromPolar( r,angle ) );
		
	}
	public Vector2 addX( double x ){
		
		return v( this.x + x , this.y );
		
	}
	public Vector2 addY( double y ){
		
		return v( this.x , this.y + y );
		
	}
	
	public Vector2 sub( double x , double y ){
		
		return v( this.x - x , this.y - y );
		
	}
	public Vector2 sub( Vector2 v ){
		
		return sub( v.x , v.y );
		
	}
	
	public Vector2 mul( double a ){
		
		return v( x*a , y*a );
		
	}
	public Vector2 div( double a ){
		
		return v( x/a , y/a );
		
	}
	
	
	public double length(){
		
		return Math.sqrt( x*x + y*y );
		
	}
	public double lengthSquared(){
		
		return x*x + y*y;
		
	}
	
	public double mag(){
		
		return this.length();
		
	}
	public double magSquared(){
		
		return this.lengthSquared();
		
	}
	
	public double angle(){
		
		double angle = Math.atan2( y,x );
		return wrapToZeroTo2Pi( angle );//[ 0 , TWO_PI ]
		
	}
	public double degrees(){
		
		double radians = this.angle();
		return toDegrees( radians );
		
	}
	public String degreesString(){
		
		double angle = this.angle();
		double degrees = toDegrees( angle );
		
		
		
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
	
	public Vector2 tangent(){
		
		return v( -y , x );
		
	}
	
	
	public Vector2 setLength( double length ){
		
		double angle = this.angle();
		return fromPolar( length , angle );
		
	}
	public Vector2 setAngle( double angle ){
		
		double length = this.length();
		return fromPolar( length , angle );
		
	}
	
	public Vector2 addAngle( double deltaAngle ){
		
		double length = this.length();
		double angle = this.angle();
		
		return fromPolar( length , angle+deltaAngle );
		
	}
	public Vector2 rotate( double deltaAngle ){
		
		return addAngle( deltaAngle );
		
	}
	
	public Vector2 addDegrees( double deltaDegrees ){
		
		return addAngle( toRadians( deltaDegrees ) );
		
	}
	public Vector2 rotateDegrees( double deltaDegrees ){
		
		return rotate( toRadians( deltaDegrees ) );
		
	}
	
	public Vector2 vectorTo( Vector2 p2 ){
		
		return p2.sub( this );
		
	}
	public double distanceTo( Vector2 p2 ){
		
		return vectorTo( p2 ).length();
		
	}
	public double distanceSquaredTo( Vector2 p2 ){
		
		return vectorTo( p2 ).lengthSquared();
		
	}
	public double angleTo( Vector2 p2 ){
		
		return vectorTo( p2 ).angle();
		
	}
	public Vector2 midpoint( Vector2 p2 ){
		
		return vectorTo(p2).mul( 0.5f ).add( this );
		
	}
	
	
	public double dot( Vector2 v ){
		
		return ( this.x * v.x )   +  ( this.y * v.y );
		
	}
	
	public Vector2 projectOnto( Vector2 v ){
		
		//                         [         k         ] * v
		//projection of u onto v = [ (u dot v) / |v|^2 ] * v
		
		double k = this.dot( v ) / v.lengthSquared();
		return v.mul( k );
		
	}
	
	public Point toPoint(){
		
		int intX = (int)Math.rint( this.x );
		int intY = (int)Math.rint( this.y );
		
		return new Point( intX , intY );
		
	}
	
	@Override
	public String toString() {
	
//		return "< " + x + " , " + y + " >";
		return "< " + formatToThreeDecimals(x) + " , " + formatToThreeDecimals(y) + " >";
		
	}
	public static String formatToThreeDecimals( double value ){
		
		if( value % 1 == 0 )
		{
			return new DecimalFormat( "#,###,##0" ).format( value );
		}
		
		return new DecimalFormat( "#,###,##0.###" ).format( value );
		
	}
	public static String formatToZeroDecimals( double value ){
		
		return new DecimalFormat( "#,###,##0" ).format( value );
		
	}
	public String toPolarString(){
		
		return new DecimalFormat( "0.0" ).format( length() ) + "," + getDegreesString2( angle() );
		
	}
	
	//------------------------------------------------------------------------------------------------------------------
	
	public static Vector2 v( double x , double y ){
		
		return new Vector2( x,y );
		
	}
	public static Vector2 fromPolar( double r , double angle ){
		
		double x = r*Math.cos( angle );
		double y = r*Math.sin( angle );
		
		return v(x,y);
		
	}
	
	//give angle in the range [ 0 , TWO_PI ]
	public static double wrapToZeroTo2Pi( double angle ){
		
		double THRESHOLD = 0.0001f;
		if( angle >= -THRESHOLD && angle <= THRESHOLD )
		{
			return 0;
		}
		
		double remainder = angle % TWO_PI;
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
	
	public static double toDegrees( double radians ){
		
		//return wrapTo2Pi(radians) * 180/PI;
		return radians * 180/PI;
		
	}
	public static double toRadians( double degrees ){
		
		return  degrees * PI/180 ;
		
	}
	
	public static String getDegreesStringFromRadians( double angle ){
		
		double degrees = toDegrees( angle );
		char degreeSymbol = 176;
		return new DecimalFormat( "0" ).format( degrees ) + degreeSymbol;
		
	}
	public static String getDegreesStringFromDegrees( double degrees ){
		
		char degreeSymbol = 176;
		return new DecimalFormat( "0" ).format( degrees ) + degreeSymbol;
		
	}
	public static String getDegreesString2( double angle ){
		
		double degrees = toDegrees( angle );
		return new DecimalFormat( "0°" ).format( degrees );
		
	}
	
	public static double dotProduct( Vector2 v1 , Vector2 v2 ){
		
		return ( v1.x * v2.x )   +  ( v1.y * v2.y );
		
	}
	
	public static Vector2 getVector( Vector2 p1 , Vector2 p2 ){
		
		return p2.sub( p1 );
		
	}
	public static double getDistanceTo( Vector2 p1 , Vector2 p2 ){
		
		return getVector(p1,p2).length();
		
	}
	public static double getAngleTo( Vector2 p1 , Vector2 p2 ){
		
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
		
		double abMagSquared = ab.magSquared();
		double apDotab = ap.dot( ab );
		
		//t, value from 0-1, represents where on the line it is
		//t=0  =>  at starting point a
		//t=1  =>  at endpoint b
		//if t is outside the range of the endpoints
		double t = apDotab / abMagSquared;
		
		double x = a.x + ab.x*t;
		double y = a.y + ab.y*t;
		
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
	
	public static double scalarProjection( Vector2 b , Vector2 a ){
		
		return a.dot( b ) / a.lengthSquared();
		
	}
	public static Vector2 vectorProjection( Vector2 u , Vector2 v ){
		
		//                         [         k         ] * v
		//projection of u onto v = [ (u dot v) / |v|^2 ] * v
		
		double k = u.dot( v ) / v.lengthSquared();
		return v.mul( k );
		
	}
	
	
	public static List<Vector2> getRegularPolygonVertices( Vector2 center , double r , int n ){
		
		List<Vector2> vertices = new ArrayList<>();
		
		double deltaAngle = TWO_PI/n;
		for( int i=0; i<n; i++ )
		{
			Vector2 vertex = center.addPolar( r , i * deltaAngle );
			vertices.add( vertex );
		}
		
		return vertices;
	
	}
	
	
	
}
