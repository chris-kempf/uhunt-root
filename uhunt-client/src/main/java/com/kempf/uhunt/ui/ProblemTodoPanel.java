package com.kempf.uhunt.ui;

import javax.swing.JPanel;

import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 3, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class ProblemTodoPanel extends JPanel {
	private UHuntModel model;

	public ProblemTodoPanel( UHuntModel model ) {
		this.model = model;
	}
}
