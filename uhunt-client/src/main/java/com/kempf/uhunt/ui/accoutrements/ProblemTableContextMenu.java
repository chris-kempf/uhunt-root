package com.kempf.uhunt.ui.accoutrements;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Set;

import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;

import com.kempf.uhunt.model.UHuntModel;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
  * @since May 7, 2020
  * @author anacharis
  */
@Data
@EqualsAndHashCode( callSuper = false )
@Builder
public class ProblemTableContextMenu extends MouseAdapter {

	public static interface ProblemIdExtractor {

		public int getProblemIdForRow( int row );

	}

	private ProblemIdExtractor problemIdExtractor;
	private Set<Integer> problemColumns;
	private int authorColumn;
	private UHuntModel model;

	public void mousePressed( MouseEvent e ) {
		showPopup( e );
	}

	public void mouseReleased( MouseEvent e ) {
		showPopup( e );
	}

	private void showPopup( MouseEvent e ) {
		if ( e.isPopupTrigger() ) {
			JTable source = (JTable) e.getSource();
			int row = source.rowAtPoint( e.getPoint() );
			int column = source.columnAtPoint( e.getPoint() );

			if ( problemColumns.contains( column ) ) {
				JPopupMenu popupMenu = new JPopupMenu();

				JMenuItem displayProblemStatement = new JMenuItem( "Show statement" );
				displayProblemStatement.addActionListener( new OpenPdfActionListener( problemIdExtractor.getProblemIdForRow( row ) ) );
				popupMenu.add( displayProblemStatement );

				popupMenu.show( e.getComponent(), e.getX(), e.getY() );
			}
		}
	}

	private class OpenPdfActionListener implements ActionListener {
		private int problemId;

		public OpenPdfActionListener( int problemId ) {
			this.problemId = problemId;
		}

		@Override
		public void actionPerformed( ActionEvent e ) {
			model.openPdf( problemId );
		}

	}

}
