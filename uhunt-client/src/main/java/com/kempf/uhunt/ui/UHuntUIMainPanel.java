package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JPanel;

import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 2, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class UHuntUIMainPanel extends JPanel {
	private UHuntModel model;

	public UHuntUIMainPanel( UHuntModel model ) {
		this.model = model;

		initUI();
	}

	private void initUI() {
		setLayout( new BorderLayout() );

		add( new UserDashboardPanel( model ), BorderLayout.NORTH );

		JPanel mainUI = new JPanel( new GridLayout( 1, 2 ) );
		mainUI.add( new ProblemTodoPanel( model ) );
		mainUI.add( new SubmissionPanel( model ) );

		add( mainUI, BorderLayout.CENTER );
	}

}
