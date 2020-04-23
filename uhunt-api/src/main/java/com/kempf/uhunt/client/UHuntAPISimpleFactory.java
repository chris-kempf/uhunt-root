package com.kempf.uhunt.client;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public class UHuntAPISimpleFactory {
	private static UHuntAPI api = new UHuntAPIImpl();

	public static UHuntAPI getUHuntAPI() {
		return api;
	}

}
