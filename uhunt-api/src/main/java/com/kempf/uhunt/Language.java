package com.kempf.uhunt;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public enum Language {
	ANSIC( 1 ), Java( 2 ), CPP( 3 ), Pascal( 4 ), CPP11( 5 ), Python( 6 ), Unknown( 10 );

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

	private int langId;

	private Language( int langId ) {
		this.langId = langId;
	}

}
