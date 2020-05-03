package com.kempf.uhunt;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
  * @since Feb 16, 2018
  * @author anacharis
  */
@Data
@EqualsAndHashCode( callSuper = true )
@ToString( callSuper = true )
public class EnrichedSubmission extends Submission {
	private long token;
	private int uhuntId;
	private String uname;
	private String uvaName;

	public void copyValues( EnrichedSubmission sub ) {
		super.copyValues( sub );

		this.token = sub.getToken();
		this.uhuntId = sub.getUhuntId();
		this.uname = sub.getUname();
		this.uvaName = sub.getUvaName();
	}

}
