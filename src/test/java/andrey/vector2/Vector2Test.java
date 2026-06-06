package andrey.vector2;

import org.junit.jupiter.api.Test;

import static andrey.vector2.Vector2.v;
import static org.junit.jupiter.api.Assertions.*;

class Vector2Test {
	
	public static double DOUBLE_DELTA = 1e-9;
	
	@Test
	void length_ofZeroVector_isZero() {
		assertEquals(0.0, v(0, 0).length());
	}

	@Test
	void length_of3_4_is_5() {
		Vector2 v = v(3, 4);
		double actual = v.length();
		double expected = 5.0;
		
		System.out.println(v);
		System.out.println("length: " + actual);
		
		assertEquals(actual, expected, DOUBLE_DELTA);
	}

	@Test
	void length_ofUnitVector_is1() {
		assertEquals(1.0, v(1, 0).length(), DOUBLE_DELTA);
	}

}
