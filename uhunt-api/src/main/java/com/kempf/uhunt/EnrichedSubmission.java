package com.kempf.uhunt;

/**
  * @since Feb 16, 2018
  * @author anacharis
  */

public class EnrichedSubmission extends Submission {
	private int uhuntId;
	private String uname;
	private String uvaName;

	public int getUhuntId() {
		return uhuntId;
	}

	public void setUhuntId( int uhuntId ) {
		this.uhuntId = uhuntId;
	}

	public String getUname() {
		return uname;
	}

	public void setUname( String uname ) {
		this.uname = uname;
	}

	public String getUvaName() {
		return uvaName;
	}

	public void setUvaName( String uvaName ) {
		this.uvaName = uvaName;
	}

}
