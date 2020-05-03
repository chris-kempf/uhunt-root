package com.kempf.uhunt.ui;

import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JPanel;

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

		add( new SubmissionTablePanel( model, new RealTimeSubmissionProvider( model.getApi() ) ) );
		add( new SubmissionTablePanel( model, new UserSubmissionProvider( model, model.getRivals() ), true ) );
		add( new SubmissionTablePanel( model, new UserSubmissionProvider( model, Collections.singletonList( "anacharsis" ) ), true ) );
	}

	private static class UserSubmissionProvider extends RealTimeSubmissionProvider {
		private static final int POLLING_INTERVAL_MILLIS = 1000 * 60 * 10;

		private int[] userIds;
		private long[] tokens;

		public UserSubmissionProvider( UHuntModel model, List<String> users ) {
			super( model.getApi() );

			userIds = new int[ users.size() ];
			tokens = new long[ userIds.length ];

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

		protected List<EnrichedSubmission> getSubsFromLastId() {
			List<EnrichedSubmission> subs = new ArrayList<>();

			for ( int i = 0; i < userIds.length; ++i ) {
				try {
					List<EnrichedSubmission> enriched = getEnrichedSubmissions( api.getSubmissions( userIds[i], 75 ), userIds[i] );
					Collections.sort( subs, ( a, b ) -> b.getSubId() - a.getSubId() );

					if ( enriched.size() > 0 ) {
						tokens[i] = enriched.get( 0 ).getToken();
					}
					subs.addAll( enriched );
				} catch ( IOException e ) {
					e.printStackTrace();
				}
			}

			return subs;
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
