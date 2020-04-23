package com.kempf.uhunt;

/**
  * @since Feb 8, 2018
  * @author anacharis
  */

public class Problem {
	private int problemId;
	private int problemNum;
	private String title;

	private int uhuntLevel;  

	private int dacu;
	private int ac;
	private int wa;
	private int re;
	private int tl;
	private int pe;
	private int ce;

	private int total;
	private int totalACAdjusted;

	public void calc() {
		total = ac + wa + re + tl + pe + ce;
		totalACAdjusted = total - ( ac - dacu );
		uhuntLevel = calcUhuntLevel();
	}

	public int getUhuntLevel() {
		return uhuntLevel;
	}

	public int getTotal() {
		return total;
	}

	public int getTotalACAdjusted() {
		return totalACAdjusted;
	}

	private int calcUhuntLevel() {
		if ( dacu == 0 ) {
			return 10;
		}
		
		double logComponent = Math.min( 10, Math.log( dacu ) );
		return 10 - (int) Math.floor( logComponent );
	}

	public int getProblemId() {
		return problemId;
	}

	public void setProblemId( int problemId ) {
		this.problemId = problemId;
	}

	public int getProblemNum() {
		return problemNum;
	}

	public void setProblemNum( int problemNum ) {
		this.problemNum = problemNum;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle( String title ) {
		this.title = title;
	}

	public int getDacu() {
		return dacu;
	}

	public void setDacu( int dacu ) {
		this.dacu = dacu;
	}

	public int getAc() {
		return ac;
	}

	public void setAc( int ac ) {
		this.ac = ac;
	}

	public int getWa() {
		return wa;
	}

	public void setWa( int wa ) {
		this.wa = wa;
	}

	public int getRe() {
		return re;
	}

	public void setRe( int re ) {
		this.re = re;
	}

	public int getTl() {
		return tl;
	}

	public void setTl( int tl ) {
		this.tl = tl;
	}

	public int getPe() {
		return pe;
	}

	public void setPe( int pe ) {
		this.pe = pe;
	}

	public int getCe() {
		return ce;
	}

	public void setCe( int ce ) {
		this.ce = ce;
	}

}
