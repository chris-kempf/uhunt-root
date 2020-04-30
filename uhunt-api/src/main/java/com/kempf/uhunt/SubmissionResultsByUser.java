package com.kempf.uhunt;

import lombok.Data;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */
@Data
public class SubmissionResultsByUser {
	private String name;
	private String uname;
	private Submission[] subs;

}
