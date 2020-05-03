package com.kempf.uhunt.service;

import java.util.ArrayList;
import java.util.List;

/**
  * @since May 2, 2020
  * @author anacharis
  */

public class UHuntService {
	private List<String> rivals;

	public UHuntService() {
		init();
	}

	public List<String> getRivals() {
		return rivals;
	}

	private void init() {
		rivals = new ArrayList<>();

		rivals.add( "0oMatatabio0" );
		rivals.add( "598088146" );
		rivals.add( "zex" );
		rivals.add( "dancooper" );
		rivals.add( "roadbike80" );
	}

}
