package particles;

import basic.Vector2;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChargedParticle extends Particle {
	
	private int charge;
	
	public ChargedParticle( int charge , Vector2 position ){
		
		this.setCharge( charge );
		this.setPosition( position );
		
	}
	
	public boolean isPositive(){
		
		return this.charge > 0;
		
	}
	
}
