package com.kempf.uhunt.model;

import java.util.LinkedList;

import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.client.UHuntAPISimpleFactory;

/**
  * @since May 4, 2020
  * @author anacharis
  */

public class ApiPool {
	private LinkedList<UHuntAPI> apis = new LinkedList<>();

	public ApiPool( int sz ) {
		for ( int i = 0; i < sz; ++i ) {
			apis.add( createAPI() );
		}
	}

	public UHuntAPI lease() {
		synchronized ( apis ) {
			if ( !apis.isEmpty() ) {
				return apis.remove();
			} else {
				return createAPI();
			}
		}
	}

	public void release( UHuntAPI api ) {
		synchronized ( this ) {
			apis.add( api );
		}
	}

	private UHuntAPI createAPI() {
		return UHuntAPISimpleFactory.getUHuntAPI();
	}
}
