package com.kempf.uhunt.ui;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 1, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class UserDashboardPanel extends JPanel {
	private UHuntModel model;

	public UserDashboardPanel( UHuntModel model ) {
		this.model = model;

		initUI();
	}

	private void initUI() {
		setLayout( new GridBagLayout() );

		Font font = new Font( "Poor Richard", Font.BOLD, 24 );

		GridBagConstraints c = new GridBagConstraints();
		c.fill = GridBagConstraints.HORIZONTAL;
		c.anchor = GridBagConstraints.LINE_START;
		c.gridx = 1;
		c.gridy = 0;
		c.weightx = 0.5;
		JLabel userLabel = new JLabel( model.getUser().getUvaName() + " (" + model.getUser().getUhuntName() + ") " );
		userLabel.setFont( font );
		add( userLabel, c );

		c.gridx = 10;
		c.gridy = 0;
		c.weightx = 0.5;
		JLabel rankLabel = new JLabel(
				"# " + String.format( "%,d", model.getUserRank().getRank() ) + " / " + String.format( "%,d", model.getLastPlace().getRank() ) );
		rankLabel.setFont( font );
		add( rankLabel, c );

		c.gridx = 15;
		c.gridy = 0;
		c.weightx = 0.5;
		JLabel solvedLabel = new JLabel( "Solved : " + model.getUserRank().getAc() );
		solvedLabel.setFont( font );
		add( solvedLabel, c );

		c.gridx = 20;
		c.gridy = 0;
		c.weightx = 0.5;
		JLabel subsLabel = new JLabel( "Submissions : " + model.getUserRank().getNos() );
		subsLabel.setFont( font );
		add( subsLabel, c );
	}

}
