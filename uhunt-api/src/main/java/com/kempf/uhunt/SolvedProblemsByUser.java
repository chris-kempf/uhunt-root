package com.kempf.uhunt;

import java.util.ArrayList;
import java.util.List;

/**
  * @since Feb 12, 2018
  * @author anacharis
  */

public class SolvedProblemsByUser {
	private static long[] mask;

	static {
		mask = new long[ 32 ];
		mask[0] = 1;

		for ( int i = 1; i < mask.length; ++i ) {
			mask[i] = mask[i - 1] << 1;
		}
	}

	private String uid;
	private long[] solved;
	private List<Integer> solvedPids = new ArrayList<>();

	public String getUid() {
		return uid;
	}

	public void setUid( String uid ) {
		this.uid = uid;
	}

	public List<Integer> getSolvedPids() {
		return solvedPids;
	}

	public void setSolved( long[] solved ) {
		this.solved = solved;
	}

	public void calcPids() {
		int pid = 0;

		for ( long sol : solved ) {
			for ( int i = 0; i < mask.length; ++i ) {
				if ( ( mask[i] & sol ) == mask[i] ) {
					solvedPids.add( pid );
				}
				
				++pid;
			}
		}
	}

}
