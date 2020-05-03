package com.kempf.uhunt.client;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Problem;
import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;

/**
  * @since Feb 11, 2018
  * @author anacharis
  */

public interface UHuntAPI {

	public List<Problem> getProblems() throws IOException;

	public SolvedProblemsByUser getSolvedPids( int userId ) throws IOException;

	public List<SolvedProblemsByUser> getSolvedPids( List<Integer> userIds ) throws IOException;

	public SubmissionResultsByUser getSubmissions( int user ) throws IOException;

	public SubmissionResultsByUser getSubmissions( int user, int submissionCap ) throws IOException;

	public SubmissionResultsByUser getSubmissionsForProblem( int user, int problemId ) throws IOException;

	public Map<Integer, SubmissionResultsByUser> getSubmissionsForProblem( List<Integer> users, List<Integer> problemIds ) throws IOException;

	public int getUserId( String uname ) throws NumberFormatException, IOException;

	public List<EnrichedSubmission> getSubmissionsByPidAndTime( List<Integer> pids, int start, int end ) throws IOException;

	public List<EnrichedSubmission> getSubmissionsByPidAndRank( int pid, int rank, int count ) throws IOException;

	public List<EnrichedSubmission> getSubmissionRankListForPidAndUser( int pid, int uid, int above, int below ) throws IOException;

	public List<EnrichedSubmission> getLiveSubmissions( long subStartId ) throws IOException;

	public List<RanklistEntry> getRanklist( int user, int above, int below ) throws IOException;

	public List<RanklistEntry> getRanklist( int pos, int count ) throws IOException;

}
