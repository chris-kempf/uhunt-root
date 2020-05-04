package com.kempf.uhunt.model;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Problem;
import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;

/**
  * @since May 4, 2020
  * @author anacharis
  */

public class PoolBackedUHuntAPI implements UHuntAPI {
	private ApiPool apis;

	public PoolBackedUHuntAPI( int sz ) {
		apis = new ApiPool( sz );
	}

	@Override
	public List<Problem> getProblems() throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getProblems();
		} finally {
			apis.release( api );
		}
	}

	@Override
	public SolvedProblemsByUser getSolvedPids( int userId ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSolvedPids( userId );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<SolvedProblemsByUser> getSolvedPids( List<Integer> userIds ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSolvedPids( userIds );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public SubmissionResultsByUser getSubmissions( int user ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissions( user );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public SubmissionResultsByUser getSubmissions( int user, int submissionCap ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissions( user, submissionCap );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public SubmissionResultsByUser getSubmissionsForProblem( int user, int problemId ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissionsForProblem( user, problemId );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public Map<Integer, SubmissionResultsByUser> getSubmissionsForProblem( List<Integer> users, List<Integer> problemIds ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissionsForProblem( users, problemIds );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public int getUserId( String uname ) throws NumberFormatException, IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getUserId( uname );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<EnrichedSubmission> getSubmissionsByPidAndTime( List<Integer> pids, int start, int end ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissionsByPidAndTime( pids, start, end );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<EnrichedSubmission> getSubmissionsByPidAndRank( int pid, int rank, int count ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissionsByPidAndRank( pid, rank, count );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<EnrichedSubmission> getSubmissionRankListForPidAndUser( int pid, int uid, int above, int below ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getSubmissionRankListForPidAndUser( pid, uid, above, below );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<EnrichedSubmission> getLiveSubmissions( long subStartId ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getLiveSubmissions( subStartId );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<RanklistEntry> getRanklist( int user, int above, int below ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getRanklist( user, above, below );
		} finally {
			apis.release( api );
		}
	}

	@Override
	public List<RanklistEntry> getRanklist( int pos, int count ) throws IOException {
		UHuntAPI api = apis.lease();

		try {
			return api.getRanklist( pos, count );
		} finally {
			apis.release( api );
		}
	}

}
