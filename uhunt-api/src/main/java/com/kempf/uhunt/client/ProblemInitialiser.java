package com.kempf.uhunt.client;

import java.util.List;

import com.kempf.uhunt.Problem;

/**
  * @since Feb 11, 2018
  * @author anacharis
  */

public class ProblemInitialiser {
	private static final int PROBLEM_ID = 0;
	private static final int PROBLEM_NUM = 1;
	private static final int PROBLEM_TITLE = 2;
	private static final int DACU = 3;
	private static final int AC = 18;
	private static final int PE = 17;
	private static final int WA = 16;
	private static final int TL = 14;
	private static final int RE = 12;
	private static final int CE = 10;

	public static Problem initialize( List<String> raw ) {
		Problem prob = new Problem();

		prob.setProblemId( Integer.parseInt( raw.get( PROBLEM_ID ) ) );
		prob.setProblemNum( Integer.parseInt( raw.get( PROBLEM_NUM ) ) );
		prob.setTitle( raw.get( PROBLEM_TITLE ) );

		prob.setDacu( Integer.parseInt( raw.get( DACU ) ) );
		prob.setAc( Integer.parseInt( raw.get( AC ) ) );
		prob.setPe( Integer.parseInt( raw.get( PE ) ) );
		prob.setWa( Integer.parseInt( raw.get( WA ) ) );
		
		prob.setTl( Integer.parseInt( raw.get( TL ) ) );
		prob.setRe( Integer.parseInt( raw.get( RE ) ) );
		prob.setCe( Integer.parseInt( raw.get( CE ) ) );
		
		prob.calc();
		return prob;
	}
}
