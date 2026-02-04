// StringCodeTest
// Some test code is provided for the early HW1 problems,
// and much is left for you to add.

import junit.framework.TestCase;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class StringCodeTest extends TestCase {
	//
	// blowup
	//
	public void testBlowup1() {
		// basic cases
		assertEquals("xxaaaabb", StringCode.blowup("xx3abb"));
		assertEquals("xxxZZZZ", StringCode.blowup("2x3Z"));
	}
	
	public void testBlowup2() {
		// things with digits
		
		// digit at end
		assertEquals("axxx", StringCode.blowup("a2x3"));
		
		// digits next to each other
		assertEquals("a33111", StringCode.blowup("a231"));
		
		// try a 0
		assertEquals("aabb", StringCode.blowup("aa0bb"));
	}
	
	public void testBlowup3() {
		// weird chars, empty string
		assertEquals("AB&&,- ab", StringCode.blowup("AB&&,- ab"));
		assertEquals("", StringCode.blowup(""));
		
		// string with only digits
		assertEquals("", StringCode.blowup("2"));
		assertEquals("33", StringCode.blowup("23"));
	}

	public void testBlowup4() {
		assertEquals("", StringCode.blowup("5"));
		assertEquals("233", StringCode.blowup("123"));
		assertEquals("abcd", StringCode.blowup("abcd"));
	}

	//
	// maxRun
	//
	public void testRun1() {
		assertEquals(2, StringCode.maxRun("hoopla"));
		assertEquals(3, StringCode.maxRun("hoopllla"));
	}
	
	public void testRun2() {
		assertEquals(3, StringCode.maxRun("abbcccddbbbxx"));
		assertEquals(0, StringCode.maxRun(""));
		assertEquals(3, StringCode.maxRun("hhhooppoo"));
	}
	
	public void testRun3() {
		// "evolve" technique -- make a series of test cases
		// where each is change from the one above.
		assertEquals(1, StringCode.maxRun("123"));
		assertEquals(2, StringCode.maxRun("1223"));
		assertEquals(2, StringCode.maxRun("112233"));
		assertEquals(3, StringCode.maxRun("1112233"));
	}
	public void testRun4() {
		assertEquals(0, StringCode.maxRun(""));
		assertEquals(0, StringCode.maxRun(null));
	}

	// Need test cases for stringIntersect

	public void testIntersect1() {
        assertFalse(StringCode.stringIntersect("", "", 2));
        assertFalse(StringCode.stringIntersect("", "abs", 1));
        assertFalse(StringCode.stringIntersect("zxc", "abs", 4));
	}

	public void testIntersect2() {
        assertTrue(StringCode.stringIntersect("abcde", "abdr", 2));
        assertTrue(StringCode.stringIntersect("abcde", "vuyibyuab", 2));
        assertTrue(StringCode.stringIntersect("687790bhbvoidhciwvcmk_+)_+2025b incdl", "biuo2025inivboinobiu025  vrv", 4));
		assertTrue(StringCode.stringIntersect("abcabcabcabc", "86*&^abc", 3));



	}public void testIntersect3() {
		assertTrue( StringCode.stringIntersect(  "","",0  ));
		assertTrue( StringCode.stringIntersect(  "abc","",0  ));
		assertFalse( StringCode.stringIntersect(  "","abc",1  ));
	}


	public void testIntersect4() {
		assertThrows( IllegalArgumentException.class , () -> StringCode.stringIntersect("abcabc", "abcabc", -3)) ;
	}
	@Test(expected = IllegalArgumentException.class)
	public void testIntersect5() {
		assertThrows( IllegalArgumentException.class , () -> StringCode.stringIntersect(null, "abcabc", 3));
	}
	@Test(expected = IllegalArgumentException.class)
	public void testIntersect6() {
		assertThrows( IllegalArgumentException.class , () -> StringCode.stringIntersect( "abcabc",null, 3));
	}
}
