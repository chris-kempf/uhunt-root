package com.kempf.uhunt.ui.accoutrements;

import java.awt.Component;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import com.kempf.uhunt.model.SolvedState;

/**
  * @since May 6, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class SolvedStateRenderer extends DefaultTableCellRenderer {
	private JLabel label;
	private ImageIcon solved;
	private ImageIcon failed;
	private ImageIcon notAttempted;

	public SolvedStateRenderer() {
		solved = new ImageIcon( "src/main/resources/green-check.jpg" );
		failed = new ImageIcon( "src/main/resources/red-cross.jpg" );
		notAttempted = new ImageIcon( "src/main/resources/blue-question.jpg" );
		label = new JLabel( solved, SwingConstants.CENTER );
	}

	public Component getTableCellRendererComponent( JTable table, Object value, boolean isSelected,
			boolean hasFocus, int row, int column ) {

		switch ( (SolvedState) value ) {
			case Solved :
				label.setIcon( solved );
				break;
			case Failed :
				label.setIcon( failed );
				break;
			case NotAttempted :
				label.setIcon( notAttempted );
				break;
		}

		return label;
	}
}
