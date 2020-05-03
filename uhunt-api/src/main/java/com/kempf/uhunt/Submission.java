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

	public void copyValues( Submission sub ) {
		this.subId = sub.getSubId();
		this.problemId = sub.getProblemId();
		this.verdict = sub.getVerdict();
		this.runTime = sub.getRunTime();
		this.subTime = sub.getSubTime();
		this.language = sub.getLanguage();
		this.subRank = sub.getSubRank();
	}

}
