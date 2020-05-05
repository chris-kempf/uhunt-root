package com.kempf.uhunt.ui;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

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

		init();
	}

	private void init() {
		setLayout( new BorderLayout() );

		JScrollPane scroller = new JScrollPane( new JTextArea( 200, 500 ) );
		add( scroller, BorderLayout.CENTER );
	}

	private JPanel getProblemTodoPanel() {
		JPanel todo = new JPanel();

		return todo;
	}

}
