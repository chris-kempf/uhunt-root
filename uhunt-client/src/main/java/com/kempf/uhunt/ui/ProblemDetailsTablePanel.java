package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumnModel;

import com.kempf.uhunt.Problem;
import com.kempf.uhunt.model.UHuntModel;
import com.kempf.uhunt.ui.accoutrements.ProblemTableContextMenu;
import com.kempf.uhunt.ui.accoutrements.SolvedStateRenderer;

/**
  * @since May 6, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class ProblemDetailsTablePanel extends JPanel {
	private static Set<Integer> problemColumns;

	static {
		problemColumns = new HashSet<>();
		problemColumns.add( 1 );
		problemColumns.add( 2 );
	}

	private UHuntModel model;
	private ProblemDetailsTableModel tableModel;

	public ProblemDetailsTablePanel( UHuntModel model, List<Problem> problems ) {
		this.model = model;

		initUI( problems );
	}

	public void addAll( List<Problem> problems ) {
		tableModel.add( problems );
	}

	public void clearAndAdd( List<Problem> problems ) {
		tableModel.clearAndAdd( problems );
	}

	private void initUI( List<Problem> problems ) {
		setLayout( new BorderLayout() );

		JTable problemTable = new JTable( tableModel = new ProblemDetailsTableModel( model, problems ) );
		JScrollPane scroller = new JScrollPane( problemTable );
		add( scroller, BorderLayout.CENTER );

		TableColumnModel columnModel = problemTable.getColumnModel();
		int[] preferredWidths = new int[] { 8, 27, 215, 10, 10, 10, 10, 10, 10, 10, 10 };
		for ( int i = 0; i < ProblemDetailsTableModel.colNames.length; ++i ) {
			columnModel.getColumn( i ).setPreferredWidth( preferredWidths[i] );
		}

		columnModel.getColumn( 0 ).setCellRenderer( new SolvedStateRenderer() );

		ProblemTableContextMenu menu = ProblemTableContextMenu.builder()
				.model( model )
				.problemColumns( problemColumns )
				.problemIdExtractor( row -> tableModel.getProblem( row ).getProblemId() )
				.build();
		problemTable.addMouseListener( menu );
	}

	private static class ProblemDetailsTableModel extends AbstractTableModel {
		public static final String[] colNames = new String[] { "S", "Num", "Title", "ULevel", "DACU", "AC", "WA", "TL",
				"RE", "PE", "Notes" };

		private UHuntModel model;
		private List<Problem> problems = new ArrayList<>();
		private Object modelLock = new Object();

		public ProblemDetailsTableModel( UHuntModel model, List<Problem> problems ) {
			this.model = model;
			this.problems = problems;
		}

		public Problem getProblem( int row ) {
			synchronized ( modelLock ) {
				return problems != null ? problems.get( row ) : null;
			}
		}

		public void add( List<Problem> problems ) {
			synchronized ( modelLock ) {
				Set<Problem> existingProblems = new HashSet<>( this.problems );

				for ( Problem prob : problems ) {
					if ( !existingProblems.contains( prob ) ) {
						this.problems.add( prob );
					}
				}
			}

			this.fireTableDataChanged();
		}

		public void clearAndAdd( List<Problem> problems ) {
			synchronized ( modelLock ) {
				this.problems.clear();
				this.problems.addAll( problems );
			}

			this.fireTableDataChanged();
		}

		@Override
		public int getRowCount() {
			synchronized ( modelLock ) {
				return problems != null ? problems.size() : 0;
			}
		}

		@Override
		public String getColumnName( int column ) {
			return colNames[column];
		}

		@Override
		public int getColumnCount() {
			return colNames.length;
		}

		@Override
		public Object getValueAt( int row, int col ) {
			Problem prob = getProblem( row );

			switch ( col ) {
				case 0 :
					return model.getSolvedState( prob.getProblemId() );
				case 1 :
					return prob.getProblemNum();
				case 2 :
					return prob.getTitle();
				case 3 :
					return prob.getUhuntLevel();
				case 4 :
					return prob.getDacu();
				case 5 :
					return prob.getAc();
				case 6 :
					return prob.getWa();
				case 7 :
					return prob.getTl();
				case 8 :
					return prob.getRe();
				case 9 :
					return prob.getPe();
				case 10 :
					return "";
			}

			return "";
		}

	}

}
