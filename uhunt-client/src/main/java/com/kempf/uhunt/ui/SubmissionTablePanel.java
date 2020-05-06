package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;

import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Verdict;
import com.kempf.uhunt.model.UHuntModel;

/**
  * @since May 2, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class SubmissionTablePanel extends JPanel {

	public static interface TableDataProvider {

		public List<EnrichedSubmission> getInitialSubmissions();

		public List<EnrichedSubmission> getUpdates();

		public int getPollingIntervalInMillis();

		public default void retrieveMore() {

		}

	}

	private static final Color DARK_GREEN = new Color( 0, 153, 0 );

	private UHuntModel model;
	private TableDataProvider dataProvider;
	private boolean deleteOnEveryUpdate;
	private SubmissionTableModel tableModel;

	public SubmissionTablePanel( UHuntModel model, TableDataProvider dataProvider ) {
		this( model, dataProvider, false );
	}

	public SubmissionTablePanel( UHuntModel model, TableDataProvider dataProvider, boolean deleteOnEveryUpdate ) {
		this.model = model;
		this.dataProvider = dataProvider;
		this.deleteOnEveryUpdate = deleteOnEveryUpdate;

		initUI();
	}

	public void refresh() {
		if ( tableModel != null ) {
			new Thread( () -> tableModel.refresh() ).start();
		}
	}

	private void initUI() {
		setLayout( new BorderLayout() );

		JTable submissionTable = new JTable( tableModel = new SubmissionTableModel( model, dataProvider, deleteOnEveryUpdate ) );
		JScrollPane scroller = new JScrollPane( submissionTable );
		add( scroller, BorderLayout.CENTER );

		TableColumnModel columnModel = submissionTable.getColumnModel();
		int[] preferredWidths = new int[] { 8, 27, 215, 215, 70, 30, 18, 90 };
		for ( int i = 0; i < SubmissionTableModel.colNames.length; ++i ) {
			columnModel.getColumn( i ).setPreferredWidth( preferredWidths[i] );
		}

		columnModel.getColumn( 0 ).setCellRenderer( new ImageRenderer() );
		columnModel.getColumn( 1 ).setCellRenderer( new ProblemNumberRenderer( model ) );
		columnModel.getColumn( 3 ).setCellRenderer( new UserNameRenderer() );
		columnModel.getColumn( 4 ).setCellRenderer( new VerdictRenderer() );
	}

	private static class UserNameRenderer extends DefaultTableCellRenderer {
		private JLabel label;

		public UserNameRenderer() {
			label = new JLabel();

			Font font = label.getFont();
			label.setFont( font.deriveFont( font.getStyle() | Font.PLAIN ) );
		}

		public Component getTableCellRendererComponent( JTable table, Object value, boolean isSelected,
				boolean hasFocus, int row, int column ) {

			label.setText( value.toString() );
			label.setForeground( Color.BLUE );
			return label;
		}

	}

	private static class VerdictRenderer extends DefaultTableCellRenderer {
		private static final Color AC_GREEN = DARK_GREEN;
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

	private static class ProblemNumberRenderer extends DefaultTableCellRenderer {
		private static final Color WITHIN_LAST_WEEK_GREEN = DARK_GREEN;

		private UHuntModel model;
		private JLabel label;

		public ProblemNumberRenderer( UHuntModel model ) {
			this.model = model;
			label = new JLabel();

			Font font = label.getFont();
			label.setFont( font.deriveFont( font.getStyle() | Font.BOLD ) );
		}

		public Component getTableCellRendererComponent( JTable table, Object value, boolean isSelected,
				boolean hasFocus, int row, int column ) {

			EnrichedSubmission sub = (EnrichedSubmission) value;
			LocalDateTime now = LocalDateTime.now();
			Duration dur = Duration.between( sub.getSubTime(), now );

			if ( dur.toHours() <= 48 ) {
				label.setForeground( Color.RED );
			} else if ( dur.toHours() <= 168 ) {
				label.setForeground( WITHIN_LAST_WEEK_GREEN );
			} else {
				label.setForeground( Color.BLUE );
			}

			label.setText( String.valueOf( model.getProblemDictionary().getProblemForId( sub.getProblemId() ).getProblemNum() ) );
			return label;
		}

	}

	private static class ImageRenderer extends DefaultTableCellRenderer {
		private JLabel label;
		private ImageIcon solved;
		private ImageIcon failed;
		private ImageIcon notAttempted;

		public ImageRenderer() {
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

	private static enum SolvedState {
		Solved, Failed, NotAttempted;
	}

	private static class SubmissionTableModel extends AbstractTableModel {
		public static final String[] colNames = new String[] { "S", "Num", "Title", "User (uhunt)", "Verdict", "Lang", "Time",
				"Submitted" };

		private static final DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern( "MM/dd/yy hh:mma" );

		private UHuntModel model;
		private TableDataProvider dataProvider;
		private List<EnrichedSubmission> submissions = new ArrayList<>();
		private Map<Integer, EnrichedSubmission> pendingSubIdToSubmission = new HashMap<>();
		private Set<Integer> entirelyDone = new HashSet<>();
		private boolean deleteOnEveryUpdate;
		private Object processLock = new Object();

		public SubmissionTableModel( UHuntModel model, TableDataProvider dataProvider, boolean deleteOnEveryUpdate ) {
			this.model = model;
			this.dataProvider = dataProvider;
			this.deleteOnEveryUpdate = deleteOnEveryUpdate;

			init();
		}

		private void init() {
			processSubmissions( dataProvider.getInitialSubmissions() );
			new Thread( new SubmissionUpdater() ).start();
		}

		@Override
		public Class<?> getColumnClass( int col ) {
			if ( col == 0 ) {
				return ImageIcon.class.getClass();
			}

			return super.getColumnClass( col );
		}

		public void refresh() {
			List<EnrichedSubmission> updates = dataProvider.getUpdates();

			if ( deleteOnEveryUpdate ) {
				submissions.clear();
			}

			processSubmissions( updates );
			this.fireTableDataChanged();
		}

		private void processSubmissions( List<EnrichedSubmission> latestSubmissions ) {
			synchronized ( processLock ) {
				for ( EnrichedSubmission sub : latestSubmissions ) {
					if ( entirelyDone.contains( sub.getSubId() ) ) {
						continue;
					}

					if ( pendingSubIdToSubmission.containsKey( sub.getSubId() ) ) {
						EnrichedSubmission original = pendingSubIdToSubmission.get( sub.getSubId() );
						original.copyValues( sub );
						pendingSubIdToSubmission.remove( sub.getSubId() );
						entirelyDone.add( sub.getSubId() );
					} else {
						submissions.add( sub );

						if ( sub.getVerdict() == Verdict.InQ || sub.getVerdict() == Verdict.InQueue ) {
							pendingSubIdToSubmission.put( sub.getSubId(), sub );
						}
					}
				}

				Collections.sort( submissions, ( a, b ) -> b.getSubId() - a.getSubId() );
			}
		}

		@Override
		public int getColumnCount() {
			return colNames.length;
		}

		@Override
		public int getRowCount() {
			if ( submissions != null ) {
				return submissions.size();
			}

			return 0;
		}

		@Override
		public String getColumnName( int column ) {
			return colNames[column];
		}

		@Override
		public Object getValueAt( int row, int col ) {
			EnrichedSubmission sub = submissions.get( row );

			switch ( col ) {
				case 0 :
					return getStatus( sub );
				case 1 :
					return sub;
				case 2 :
					return model.getProblemDictionary().getProblemForId( sub.getProblemId() ).getTitle();
				case 3 :
					return sub.getUvaName() + " (" + sub.getUname() + ")";
				case 4 :
					return sub.getVerdict();
				case 5 :
					return sub.getLanguage().getDesc();
				case 6 :
					if ( sub.getVerdict() == Verdict.AC ) {
						return sub.getRunTime() / 1000.0;
					} else {
						return "---";
					}
				case 7 :
					return getSubmittedElapsedTime( sub );
				default:
					return "";
			}
		}

		private Object getStatus( EnrichedSubmission sub ) {
			if ( model.getSolvedPids().contains( sub.getProblemId() ) ) {
				return SolvedState.Solved;
			} else if ( model.getFailedPids().contains( sub.getProblemId() ) ) {
				return SolvedState.Failed;
			} else {
				return SolvedState.NotAttempted;
			}
		}

		private Object getSubmittedElapsedTime( EnrichedSubmission sub ) {
			LocalDateTime now = LocalDateTime.now();
			Duration dur = Duration.between( sub.getSubTime(), now );

			if ( dur.toDays() > 15 ) {
				return dateTimeFormat.format( sub.getSubTime() );
			} else if ( dur.toDays() > 0 ) {
				return dur.toDays() + " days";
			} else if ( dur.toHours() > 0 ) {
				return dur.toHours() + " hours";
			} else if ( dur.toMinutes() > 0 ) {
				return dur.toMinutes() + " mins";
			} else {
				return dur.toMillis() / 1000 + " secs";
			}
		}

		private class SubmissionUpdater implements Runnable {

			@Override
			public void run() {
				try {
					while ( true ) {
						Thread.sleep( dataProvider.getPollingIntervalInMillis() );
						refresh();
					}
				} catch ( InterruptedException e ) {
					//no-op
				}

			}

		}

	}

}
