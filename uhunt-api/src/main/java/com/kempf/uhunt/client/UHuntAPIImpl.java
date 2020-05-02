package com.kempf.uhunt.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Problem;
import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.Submission;
import com.kempf.uhunt.SubmissionResultsByUser;

/**
  * @since Feb 11, 2018
  * @author anacharis
  */

public class UHuntAPIImpl implements UHuntAPI {
	private static final Gson gson = GsonFactory.getGson();
	private static final String UHUNT_API = "https://uhunt.onlinejudge.org/api";

	@Override
	public List<Problem> getProblems() throws IOException {
		return loadProblems( executeGet( UHUNT_API + "/p" ) );
	}

	@Override
	public SolvedProblemsByUser getSolvedPids( int userId ) throws IOException {
		return getSolvedPids( Arrays.asList( userId ) ).get( 0 );
	}

	@Override
	public List<SolvedProblemsByUser> getSolvedPids( List<Integer> userIds ) throws IOException {
		return loadPids( executeGet( UHUNT_API + "/solved-bits/" + getCommaSeperatedList( userIds ) ) );
	}

	@Override
	public SubmissionResultsByUser getSubmissions( int user ) throws IOException {
		return loadSubmissionResults( executeGet( UHUNT_API + "/subs-user/" + user ) );
	}

	@Override
	public SubmissionResultsByUser getSubmissions( int user, int submissionCap ) throws IOException {
		return loadSubmissionResults( executeGet( UHUNT_API + "/subs-user-last/" + user + "/" + submissionCap ) );
	}

	@Override
	public SubmissionResultsByUser getSubmissionsForProblem( int user, int problemId ) throws IOException {
		String json = executeGet( UHUNT_API + "/subs-pids/" + user + "/" + problemId + "/0" );
		return loadSubmissionsResultsMap( json ).get( user );
	}

	@Override
	public Map<Integer, SubmissionResultsByUser> getSubmissionsForProblem( List<Integer> users, List<Integer> problemIds ) throws IOException {
		return loadSubmissionsResultsMap( executeGet(
				UHUNT_API + "/subs-pids/" + getCommaSeperatedList( users ) + "/" + getCommaSeperatedList( problemIds ) + "/0" ) );
	}

	@Override
	public int getUserId( String uname ) throws NumberFormatException, IOException {
		return Integer.parseInt( executeGet( UHUNT_API + "/uname2uid/" + uname ) );
	}

	@Override
	public List<EnrichedSubmission> getSubmissionsByPidAndTime( List<Integer> pids, int start, int end ) throws IOException {
		return loadEnrichedSubmissions( executeGet( UHUNT_API + "/p/subs/" + getCommaSeperatedList( pids ) + "/" + start + "/" + end ) );
	}

	@Override
	public List<EnrichedSubmission> getSubmissionsByPidAndRank( int pid, int rank, int count ) throws IOException {
		return loadEnrichedSubmissions( executeGet( UHUNT_API + "/p/rank/" + pid + "/" + rank + "/" + count ) );
	}

	@Override
	public List<EnrichedSubmission> getSubmissionRankListForPidAndUser( int pid, int uid, int above, int below ) throws IOException {
		return loadEnrichedSubmissions( executeGet( UHUNT_API + "/p/ranklist/" + pid + "/" + uid + "/" + above + "/" + below ) );
	}

	@Override
	public List<EnrichedSubmission> getLiveSubmissions( int subStartId ) throws IOException {
		return loadEnrichedSubmissions( executeGet( UHUNT_API + "/poll/" + subStartId ) );
	}

	@Override
	public List<RanklistEntry> getRanklist( int user, int above, int below ) throws IOException {
		return loadRanklist( executeGet( UHUNT_API + "/ranklist/" + user + "/" + above + "/" + below ) );
	}

	@Override
	public List<RanklistEntry> getRanklist( int pos, int count ) throws IOException {
		return loadRanklist( executeGet( UHUNT_API + "/rank/" + pos + "/" + count ) );
	}

	private String getCommaSeperatedList( List<Integer> userIds ) {
		StringBuilder buffer = new StringBuilder( 256 );
		boolean first = true;

		for ( int userid : userIds ) {
			if ( !first ) {
				buffer.append( ',' );
			}

			buffer.append( userid );
			first = false;
		}

		return buffer.toString();
	}

	private List<RanklistEntry> loadRanklist( String json ) {
		Type type = new TypeToken<List<RanklistEntry>>() {}.getType();
		return gson.fromJson( json, type );
	}

	private List<EnrichedSubmission> loadEnrichedSubmissions( String json ) {
		Type type = new TypeToken<List<SubmissionResultsByUser>>() {}.getType();
		return gson.fromJson( json, type );
	}

	private Map<Integer, SubmissionResultsByUser> loadSubmissionsResultsMap( String json ) {
		Type type = new TypeToken<Map<Integer, SubmissionResultsByUser>>() {}.getType();
		return gson.fromJson( json, type );
	}

	private SubmissionResultsByUser loadSubmissionResults( String json ) {
		return gson.fromJson( json, SubmissionResultsByUser.class );
	}

	private List<SolvedProblemsByUser> loadPids( String json ) {
		List<SolvedProblemsByUser> solved = new ArrayList<>();
		SolvedProblemsByUser[] userPidLists = gson.fromJson( json, SolvedProblemsByUser[].class );

		for ( SolvedProblemsByUser pids : userPidLists ) {
			pids.calcPids();
			solved.add( pids );
		}

		return solved;
	}

	private List<Problem> loadProblems( String json ) {
		List<Problem> probs = new ArrayList<>();
		Type type = new TypeToken<List<List<String>>>() {}.getType();
		List<List<String>> rawProbs = gson.fromJson( json, type );

		for ( List<String> prob : rawProbs ) {
			probs.add( ProblemInitialiser.initialize( prob ) );
		}

		return probs;
	}

	private String executeGet( String get ) throws IOException {
		URL url = new URL( get );
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();

		try {
			conn.setRequestMethod( "GET" );
			conn.setRequestProperty( "Connection", "close" );
			StringBuilder buffer = new StringBuilder( 8096 );

			if ( conn.getResponseCode() == 200 ) {
				BufferedReader in = new BufferedReader( new InputStreamReader( conn.getInputStream() ) );

				String line = null;
				while ( ( line = in.readLine() ) != null ) {
					buffer.append( line );
				}
			} else {
				buffer.append( conn.getResponseMessage() );
			}

			return buffer.toString();
		} finally {
			conn.disconnect();
		}
	}

	private static void printSubmissionsByUser( SubmissionResultsByUser results, int max ) {
		int printed = 0;
		Submission[] subs = results.getSubs();
		Arrays.sort( subs, ( a, b ) -> b.getSubTime().compareTo( a.getSubTime() ) );

		for ( Submission sub : results.getSubs() ) {
			System.out.println( sub );
			++printed;

			if ( printed > max ) {
				break;
			}
		}
	}

	public static void main( String[] args ) throws IOException {
		UHuntAPI api = new UHuntAPIImpl();
		//		List<Problem> ps = api.getProblems();
		//
		//		System.out.println( ps.size() );
		//		System.out.println( api.getSolvedPids( 680464 ).getSolvedPids().size() );
		//
		//		SubmissionResultsByUser results = api.getSubmissions( 680464 );
		//		System.out.println( results.getSubs().length );
		//		printSubmissionsByUser( results, 200 );
		//		System.out.println( api.getSubmissions( 680464, 50 ).getSubs().length );
		//		printSubmissionsByUser( api.getSubmissionsForProblem( 680464, 2048 ), 100 );
		//		System.out.println( api.getUserId( "anacharsis" ) );
		//		System.out.println( api.getUserId( "mephisto-anacharsis" ) );
		//
		//		System.out.println( api.getSubmissionsForProblem( Arrays.asList( 680464, 236584, 46879 ), Arrays.asList( 2275, 2048, 373, 2864 ) ).size() );
		//		System.out.println( api.getSubmissionsByPidAndTime( Arrays.asList( 5189, 5194 ), 0, 2000000000 ).size() );
		//		System.out.println( api.getSubmissionsByPidAndRank( 1040, 0, 200 ).size() );
		//		System.out.println( api.getSubmissionRankListForPidAndUser( 148, 680464, 100, 100 ).size() );
		//		System.out.println( api.getLiveSubmissions( 0 ).size() );
		//
		//		System.out.println( api.getRanklist( 680464, 0, 1000 ).size() );
		//		System.out.println( api.getRanklist( 1017523, 100 ).size() );
 
		int id = api.getUserId( "willmcgowan85" );
		System.out.println( id );
//		System.out.println( api.getRanklist( 1_196_000, 20000 ) );
	}

}
