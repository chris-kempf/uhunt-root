package com.kempf.uhunt;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
  * @since Feb 16, 2018
  * @author anacharis
  */
@Data
@EqualsAndHashCode(callSuper = true)
public class EnrichedSubmission extends Submission {
	private int uhuntId;
	private String uname;
	private String uvaName;

}
