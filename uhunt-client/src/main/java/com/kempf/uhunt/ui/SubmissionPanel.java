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
		add( new SubmissionTablePanel( model, new UserSubmissionProvider( model.getApi() ) ) );
		add( new SubmissionTablePanel( model, new UserSubmissionProvider( model.getApi() ) ) );
	}

	private static class UserSubmissionProvider implements TableDataProvider {
		private static final int POLLING_INTERVAL_MILLIS = 1000 * 60 * 10;

		private UHuntAPI api;

		public UserSubmissionProvider( UHuntAPI api ) {
			this.api = api;
		}

		@Override
		public List<EnrichedSubmission> getInitialSubmissions() {
			return Collections.emptyList();
		}

		@Override
		public List<EnrichedSubmission> getUpdates() {
			return Collections.emptyList();
		}

		@Override
		public int getPollingIntervalInMillis() {
			return POLLING_INTERVAL_MILLIS;
		}

	}

	private static class RealTimeSubmissionProvider implements TableDataProvider {
		private static final int POLLING_INTERVAL_MILLIS = 1000 * 2;
		private static final int FIRST_LIVE_SUBS_REQUEST = 0;

		private UHuntAPI api;
		private long nextToken;

		public RealTimeSubmissionProvider( UHuntAPI api ) {
			this.api = api;
		}

		@Override
		public List<EnrichedSubmission> getInitialSubmissions() {
			List<EnrichedSubmission> subs = getSubsFromLastId( FIRST_LIVE_SUBS_REQUEST );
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
			return getSubsFromLastId( nextToken );
		}

		@Override
		public int getPollingIntervalInMillis() {
			return POLLING_INTERVAL_MILLIS;
		}

		private List<EnrichedSubmission> getSubsFromLastId( long token ) {
			try {
				return processSubs( api.getLiveSubmissions( token ) );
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
