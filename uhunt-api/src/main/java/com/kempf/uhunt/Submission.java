package com.kempf.uhunt;

import java.time.LocalDateTime;

import lombok.Data;

/**
  * @since Feb 16, 2018
  * @author anacharis
  */

@Data
public class Submission {
	private int subId;
	private int problemId;
	private Verdict verdict;
	private int runTime;
	private LocalDateTime subTime;
	private Language language;
	private int subRank;

}
