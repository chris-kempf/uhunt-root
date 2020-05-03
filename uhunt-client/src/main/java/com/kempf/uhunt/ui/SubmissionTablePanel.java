package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;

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

	}

	private UHuntModel model;
	private TableDataProvider dataProvider;
	private boolean deleteOnEveryUpdate;

	public SubmissionTablePanel( UHuntModel model, TableDataProvider dataProvider ) {
		this( model, dataProvider, false );
	}

	public SubmissionTablePanel( UHuntModel model, TableDataProvider dataProvider, boolean deleteOnEveryUpdate ) {
		this.model = model;
		this.dataProvider = dataProvider;
		this.deleteOnEveryUpdate = deleteOnEveryUpdate;

		initUI();
	}

	private void initUI() {
		setLayout( new BorderLayout() );

		JTable submissionTable = new JTable( new SubmissionTableModel( model, dataProvider, deleteOnEveryUpdate ) );
		JScrollPane scroller = new JScrollPane( submissionTable );
		add( scroller, BorderLayout.CENTER );
	}

	private static class SubmissionTableModel extends AbstractTableModel {
		private static final String[] colNames = new String[] { "Status", "Problem #", "Title", "User (uhunt)", "Verdict", "Lang", "Time",
				"Submitted", "Sub id" };

		private UHuntModel model;
		private TableDataProvider dataProvider;
		private List<EnrichedSubmission> submissions = new ArrayList<>();
		private Map<Integer, EnrichedSubmission> pendingSubIdToSubmission = new HashMap<>();
		private Set<Integer> entirelyDone = new HashSet<>();
		private boolean deleteOnEveryUpdate;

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

		private void processSubmissions( List<EnrichedSubmission> latestSubmissions ) {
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
					return model.getProblemDictionary().getProblemForId( sub.getProblemId() ).getProblemNum();
				case 2 :
					return model.getProblemDictionary().getProblemForId( sub.getProblemId() ).getTitle();
				case 3 :
					return sub.getUvaName() + " (" + sub.getUname() + ")";
				case 4 :
					return sub.getVerdict().getDesc();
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
				case 8 :
					return sub.getSubId();
				default:
					return "";
			}
		}

		private String getStatus( EnrichedSubmission sub ) {
			if ( model.getSolvedPids().contains( sub.getProblemId() ) ) {
				return "Solved";
			} else {
				return "";
			}
		}

		private Object getSubmittedElapsedTime( EnrichedSubmission sub ) {
			LocalDateTime now = LocalDateTime.now();
			Duration dur = Duration.between( sub.getSubTime(), now );

			if ( dur.toDays() > 15 ) {
				return sub.getSubTime();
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

		private void processUpdates( List<EnrichedSubmission> updates ) {
			if ( deleteOnEveryUpdate ) {
				submissions.clear();
			}

			processSubmissions( updates );
			this.fireTableDataChanged();
		}

		private class SubmissionUpdater implements Runnable {

			@Override
			public void run() {
				try {
					while ( true ) {
						Thread.sleep( dataProvider.getPollingIntervalInMillis() );
						processUpdates( dataProvider.getUpdates() );
					}
				} catch ( InterruptedException e ) {
					//no-op
				}

			}

		}

	}

}
