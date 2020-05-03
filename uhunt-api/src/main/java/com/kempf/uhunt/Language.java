package com.kempf.uhunt;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public enum Language {
	ANSIC( 1, "C" ), Java( 2, "Java" ), CPP( 3, "C++" ), Pascal( 4, "PASCAL" ), CPP11( 5, "C++ 11" ), Python( 6, "Python" ), Unknown( 10, "Unknown" );

	public static Language fromCode( int code ) {
		switch ( code ) {
			case 1 :
				return ANSIC;
			case 2 :
				return Java;
			case 3 :
				return CPP;
			case 4 :
				return Pascal;
			case 5 :
				return CPP11;
			case 6 :
				return Python;
			default:
				return Language.Unknown;
		}
	}

	public int getLangId() {
		return langId;
	}

	public String getDesc() {
		return desc;
	}

	private int langId;
	private String desc;

	private Language( int langId, String desc ) {
		this.langId = langId;
		this.desc = desc;
	}

}
