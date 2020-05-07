package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingWorker;

import com.kempf.uhunt.Problem;
import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 3, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class ProblemInvestigationPanel extends JPanel {
	private UHuntModel model;
	private ProblemDetailsTablePanel problemPanel;
	private JTabbedPane tabs;

	public ProblemInvestigationPanel( UHuntModel model ) {
		this.model = model;

		init();
	}

	private void init() {
		setLayout( new BorderLayout() );

		add( getRivalsPanel(), BorderLayout.NORTH );
		add( getProblemTodoPanel(), BorderLayout.CENTER );
	}

	private JPanel getRivalsPanel() {
		JPanel rivalsPanel = new JPanel( new BorderLayout() );

		String[] rivals = (String[]) model.getRivals().toArray( new String[ 0 ] );
		JList<String> rivalsList = new JList<>( rivals );
		rivalsList.setSelectionMode( ListSelectionModel.SINGLE_SELECTION );
		rivalsList.setVisibleRowCount( 10 );
		rivalsList.addMouseListener( new RivalSelectionMouseListener()  );

		JScrollPane scroller = new JScrollPane( rivalsList );
		rivalsPanel.add( scroller );

		return rivalsPanel;
	}

	private JPanel getProblemTodoPanel() {
		JPanel todo = new JPanel( new BorderLayout() );
		todo.add( problemPanel = new ProblemDetailsTablePanel( model, new ArrayList<>() ) );
		return todo;
	}

	private class RivalSelectionMouseListener extends MouseAdapter {

		@SuppressWarnings( "unchecked" )
		@Override
		public void mouseClicked( MouseEvent e ) {
			JList<String> list = (JList<String>) e.getSource();

			if ( e.getClickCount() >= 2 ) {
				new RivalProblemLoader( list.getSelectedValue() ).execute();
			}
		}

	}

	private class RivalProblemLoader extends SwingWorker<List<Problem>, Void> {
		private String rival;

		public RivalProblemLoader( String rival ) {
			this.rival = rival;
		}

		@Override
		protected List<Problem> doInBackground() throws Exception {
			return model.getProblemsSolvedByRival( rival );
		}

		@Override
		protected void done() {
			try {
				problemPanel.addAll( get() );
			} catch ( Throwable t ) {
				t.printStackTrace();
			}
		}
	}

}
