package com.kempf.uhunt.ui;

import javax.swing.JPanel;
import javax.swing.table.AbstractTableModel;

import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 2, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class SubmissionPanel extends JPanel {
	private UHuntModel model;

	public SubmissionPanel( UHuntModel model ) {
		this.model = model;

		initUI();
	}

	private void initUI() {

	}

	private static class SubmissionTableMode extends AbstractTableModel {

		@Override
		public int getColumnCount() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public int getRowCount() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public Object getValueAt( int arg0, int arg1 ) {
			// TODO Auto-generated method stub
			return null;
		}

	}

}
