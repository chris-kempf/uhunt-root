package com.kempf.uhunt;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
  * @since Feb 8, 2018
  * @author anacharis
  */
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Problem {
	@EqualsAndHashCode.Include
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

	private int calcUhuntLevel() {
		if ( dacu == 0 ) {
			return 10;
		}

		double logComponent = Math.min( 10, Math.log( dacu ) );
		return 10 - (int) Math.floor( logComponent );
	}

}
