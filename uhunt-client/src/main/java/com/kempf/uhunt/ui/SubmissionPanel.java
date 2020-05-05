package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Submission;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.model.UHuntModel;
import com.kempf.uhunt.ui.SubmissionTablePanel.TableDataProvider;

/**
  * @since May 2, 2020
  * @author anacharis
  */

@SuppressWarnings( "serial" )
public class SubmissionPanel extends JPanel {
	private UHuntModel model;

	public SubmissionPanel( UHuntModel model ) {
		this.model = model;

		init();
	}

	private void init() {
		setLayout( new GridLayout( 3, 1 ) );

		add( getSubmissionPanel( "Real-time submissions", new RealTimeSubmissionProvider( model.getApi() ), false, 0 ) );
		add( getSubmissionPanel( "Rival's submissions", new UserSubmissionProvider( model, model.getRivals() ), true, 100 ) );
		add( getSubmissionPanel( "User's submissions", new UserSubmissionProvider( model, Collections.singletonList( "anacharsis" ) ), true, 100 ) );
	}

	private JPanel getSubmissionPanel( String title, final TableDataProvider dataProvider, boolean deleteOnUpdate, int nextDownloadSize ) {
		JPanel panel = new JPanel( new BorderLayout() );
		SubmissionTablePanel submissionPanel = new SubmissionTablePanel( model, dataProvider, deleteOnUpdate );
		panel.add( submissionPanel, BorderLayout.CENTER );

		JPanel controlPanel = new JPanel( new BorderLayout() );
		JPanel controls = new JPanel( new GridLayout( 1, 2 ) );

		JButton refresh = new JButton( "Refresh" );
		refresh.addActionListener( ( ae ) -> submissionPanel.refresh() );
		controls.add( refresh );

		JButton more = new JButton( "More subs" );
		more.addActionListener( ( ae ) -> {
			dataProvider.retrieveMore();
			submissionPanel.refresh();
		} );
		controls.add( more );

		controlPanel.add( controls, BorderLayout.EAST );
		panel.add( controlPanel, BorderLayout.NORTH );

		panel.setBorder( BorderFactory.createCompoundBorder( new EmptyBorder( 8, 8, 7, 7 ),
				BorderFactory.createCompoundBorder(
						new TitledBorder( BorderFactory.createMatteBorder( 2, 2, 2, 2, new Color( 13, 140, 198 ) ), title ),
						new EmptyBorder( 4, 6, 4, 6 ) ) ) );

		return panel;
	}

	private static class UserSubmissionProvider extends RealTimeSubmissionProvider {
		private static final int POLLING_INTERVAL_MILLIS = 1000 * 60 * 10;
		private static final int DEFAULT_RECORDS_PER_USER = 75;

		private int[] userIds;

		private int recordsPerUser;
		private int extraRecordsToPull;

		public UserSubmissionProvider( UHuntModel model, List<String> users ) {
			this( model, users, DEFAULT_RECORDS_PER_USER );
		}

		public UserSubmissionProvider( UHuntModel model, List<String> users, int recordsPerUser ) {
			super( model.getApi() );

			this.recordsPerUser = recordsPerUser;
			extraRecordsToPull = recordsPerUser;
			userIds = new int[ users.size() ];

			for ( int i = 0, lim = users.size(); i < lim; ++i ) {
				try {
					userIds[i] = api.getUserId( users.get( i ) );
				} catch ( Throwable e ) {
					e.printStackTrace();
				}
			}
		}

		@Override
		public int getPollingIntervalInMillis() {
			return POLLING_INTERVAL_MILLIS;
		}

		@Override
		public void retrieveMore() {
			recordsPerUser += extraRecordsToPull;
		}

		protected List<EnrichedSubmission> getSubsFromLastId() {
			List<EnrichedSubmission> subs = new ArrayList<>();
			CountDownLatch latch = new CountDownLatch( userIds.length );

			for ( int userId : userIds ) {
				try {
					new Thread( () -> loadSubs( userId, subs, latch ) ).start();
				} catch ( Throwable t ) {
					t.printStackTrace();
				}
			}

			try {
				latch.await();
			} catch ( InterruptedException e ) {

			}

			return subs;
		}

		private void loadSubs( int userId, List<EnrichedSubmission> subs, CountDownLatch latch ) {
			try {
				List<EnrichedSubmission> enriched = getEnrichedSubmissions( api.getSubmissions( userId, recordsPerUser ), userId );
				Collections.sort( subs, ( a, b ) -> b.getSubId() - a.getSubId() );

				synchronized ( subs ) {
					subs.addAll( enriched );
				}
			} catch ( Throwable t ) {
				t.printStackTrace();
			} finally {
				latch.countDown();
			}
		}

		private List<EnrichedSubmission> getEnrichedSubmissions( SubmissionResultsByUser results, int userId ) {
			List<EnrichedSubmission> subs = new ArrayList<>();

			for ( Submission sub : results.getSubs() ) {
				EnrichedSubmission enriched = new EnrichedSubmission();

				enriched.setUvaName( results.getUname() );
				enriched.setUname( results.getName() );
				enriched.setUhuntId( userId );

				enriched.setSubId( sub.getSubId() );
				enriched.setProblemId( sub.getProblemId() );
				enriched.setVerdict( sub.getVerdict() );
				enriched.setRunTime( sub.getRunTime() );
				enriched.setSubTime( sub.getSubTime() );
				enriched.setLanguage( sub.getLanguage() );
				enriched.setSubRank( sub.getSubRank() );

				subs.add( enriched );
			}

			return subs;
		}

	}

	private static class RealTimeSubmissionProvider implements TableDataProvider {
		private static final int POLLING_INTERVAL_MILLIS = 1000 * 2;
		private static final int FIRST_LIVE_SUBS_REQUEST = 0;

		protected UHuntAPI api;
		private long nextToken = FIRST_LIVE_SUBS_REQUEST;

		public RealTimeSubmissionProvider( UHuntAPI api ) {
			this.api = api;
		}

		@Override
		public List<EnrichedSubmission> getInitialSubmissions() {
			List<EnrichedSubmission> subs = getSubsFromLastId();
			Collections.sort( subs, ( a, b ) -> (int) ( b.getToken() - a.getToken() ) );

			List<EnrichedSubmission> noDups = new ArrayList<>();
			Set<Integer> seenIds = new HashSet<>();
			for ( EnrichedSubmission sub : subs ) {
				if ( !seenIds.contains( sub.getSubId() ) ) {
					noDups.add( sub );
					seenIds.add( sub.getSubId() );
				}
			}

			return noDups;
		}

		@Override
		public List<EnrichedSubmission> getUpdates() {
			return getSubsFromLastId();
		}

		@Override
		public int getPollingIntervalInMillis() {
			return POLLING_INTERVAL_MILLIS;
		}

		protected List<EnrichedSubmission> getSubsFromLastId() {
			try {
				return processSubs( api.getLiveSubmissions( nextToken ) );
			} catch ( IOException e ) {
				e.printStackTrace();
				return Collections.emptyList();
			}
		}

		private List<EnrichedSubmission> processSubs( List<EnrichedSubmission> subs ) {
			if ( subs.isEmpty() ) {
				return subs;
			}

			Collections.sort( subs, ( a, b ) -> b.getSubId() - a.getSubId() );
			nextToken = subs.get( 0 ).getToken();
			return subs;
		}

	}

}
