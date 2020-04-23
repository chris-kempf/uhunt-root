package com.kempf.uhunt;

/**
  * @since Feb 16, 2018
  * @author anacharis
  */

public class Submission {
	private int subId;
	private int problemId;
	private Verdict verdict;
	private int runTime;
	private int subTime;
	private Language language;
	private int subRank;

	public int getSubId() {
		return subId;
	}

	public void setSubId( int subId ) {
		this.subId = subId;
	}

	public int getProblemId() {
		return problemId;
	}

	public void setProblemId( int problemId ) {
		this.problemId = problemId;
	}

	public Verdict getVerdict() {
		return verdict;
	}

	public void setVerdict( Verdict verdict ) {
		this.verdict = verdict;
	}

	public int getRunTime() {
		return runTime;
	}

	public void setRunTime( int runTime ) {
		this.runTime = runTime;
	}

	public int getSubTime() {
		return subTime;
	}

	public void setSubTime( int subTime ) {
		this.subTime = subTime;
	}

	public Language getLanguage() {
		return language;
	}

	public void setLanguage( Language language ) {
		this.language = language;
	}

	public int getSubRank() {
		return subRank;
	}

	public void setSubRank( int subRank ) {
		this.subRank = subRank;
	}

}
