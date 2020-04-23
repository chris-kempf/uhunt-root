package com.kempf.uhunt;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uhunt.Problem;

/**
  * @since Feb 11, 2018
  * @author anacharis
  */

public class TestProblem {

	@Test
	public void testPromblem101() {
		Problem problem = new Problem();

		problem.setDacu( 14134 );
		problem.setAc( 22393 );
		problem.setPe( 6475 );
		problem.setWa( 23840 );
		problem.setTl( 9889 );
		problem.setRe( 21607 );
		problem.setCe( 13712 );

		problem.calc();

		assertEquals( 97916, problem.getTotal() );
		assertEquals( 89657, problem.getTotalACAdjusted() );
		assertEquals( 1, problem.getUhuntLevel() );
	}

}
