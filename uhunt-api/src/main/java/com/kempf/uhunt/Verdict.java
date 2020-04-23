package com.kempf.uhunt;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public enum Verdict {
	InQ( 0 ),
	SE( 10 ),
	CantJudge( 15 ),
	InQueue( 20 ),
	CE( 30 ),
	RestrictedFunction( 35 ),
	RE( 40 ),
	OutputLimit( 45 ),
	TL( 50 ),
	MemoryLimit( 60 ),
	WA( 70 ),
	PE( 80 ),
	AC( 90 ),
	Unknown( 500 );

	public static Verdict fromCode( int code ) {
		switch ( code ) {
			case 0 :
				return InQ;
			case 10 :
				return SE;
			case 15 :
				return CantJudge;
			case 20 :
				return InQueue;
			case 30 :
				return CE;
			case 35 :
				return RestrictedFunction;
			case 40 :
				return RE;
			case 45 :
				return OutputLimit;
			case 50 :
				return TL;
			case 60 :
				return MemoryLimit;
			case 70 :
				return WA;
			case 80 :
				return PE;
			case 90 :
				return AC;
			default:
				return Unknown;
		}
	}

	public int getVerdict() {
		return verdict;
	}

	public void setVerdict( int verdict ) {
		this.verdict = verdict;
	}

	private int verdict;

	private Verdict( int verdict ) {
		this.verdict = verdict;
	}

}
