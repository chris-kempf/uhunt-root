package com.kempf.uhunt;

import lombok.Data;

/**
 * @since Feb 25, 2018 7:37:27 PM
 * @author anacharis
 */
@Data
public class RanklistEntry {
	private int rank;
	private String name;
	private String username;
	private int ac;
	private int nos;
	private int[] activity;

}
