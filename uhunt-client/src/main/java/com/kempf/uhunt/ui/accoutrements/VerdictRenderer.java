package com.kempf.uhunt.ui.accoutrements;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import com.kempf.uhunt.Verdict;

/**
  * @since May 6, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class VerdictRenderer extends DefaultTableCellRenderer {
	private static final Color AC_GREEN = new Color( 0, 153, 0 );
	private static final Color PE_BROWN = new Color( 153, 102, 0 );
	private static final Color CE_ORANGE = new Color( 255, 102, 0 );

	private JLabel label;

	public VerdictRenderer() {
		label = new JLabel();

		Font font = label.getFont();
		label.setFont( font.deriveFont( font.getStyle() | Font.BOLD ) );
	}

	public Component getTableCellRendererComponent( JTable table, Object value, boolean isSelected,
			boolean hasFocus, int row, int column ) {

		Verdict verdict = (Verdict) value;
		switch ( verdict ) {
			case AC :
				label.setForeground( AC_GREEN );
				break;
			case TL :
				label.setForeground( Color.BLUE );
				break;
			case WA :
				label.setForeground( Color.RED );
				break;
			case RE :
				label.setForeground( Color.GRAY );
				break;
			case CE :
				label.setForeground( CE_ORANGE );
				break;
			case PE :
				label.setForeground( PE_BROWN );
				break;
			default:
				label.setForeground( Color.BLACK );
		}

		label.setText( verdict.getDesc() );
		return label;
	}
}
