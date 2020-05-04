package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.SwingConstants;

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

		JSplitPane splitter = new JSplitPane( SwingConstants.VERTICAL, new ProblemTodoPanel( model ), new SubmissionPanel( model ) );
		UIUtils.setDividerLocation( splitter, 0.3 );

		add( splitter, BorderLayout.CENTER );
	}

}
