package com.kempf.uhunt;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public enum Verdict {
	InQ( 0, "- In Queue -" ),
	SE( 10, "Submission error" ),
	CantJudge( 15, "Can't judge" ),
	InQueue( 20, "- In Queue -" ),
	CE( 30, "Compile error" ),
	RestrictedFunction( 35, "Restricted function" ),
	RE( 40, "Runtime error" ),
	OutputLimit( 45, "Output limit" ),
	TL( 50, "Time limit" ),
	MemoryLimit( 60, "Memory limit" ),
	WA( 70, "Wrong answer" ),
	PE( 80, "Presentation error" ),
	AC( 90, "Accepted" ),
	Unknown( 500, "Unknown" );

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

	public String getDesc() {
		return desc;
	}

	private int verdict;
	private String desc;

	private Verdict( int verdict, String desc ) {
		this.verdict = verdict;
		this.desc = desc;
	}

}
