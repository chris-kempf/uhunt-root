package com.kempf.uhunt.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.kempf.uhunt.Language;
import com.kempf.uhunt.Submission;
import com.kempf.uhunt.SubmissionResultsByUser;

/**
  * @since May 1, 2020
  * @author anacharis
  */

public class UserSubmissionModel {
	private Submission[] subsOrderedBySubmissionDateDesc;
	private Map<Integer, List<Submission>> problemToSubs;
	private Map<Language, List<Submission>> languageToSubs;

	public UserSubmissionModel( SubmissionResultsByUser subs ) {
		init( subs );
	}

	public Submission[] getAllSubmissions() {
		return subsOrderedBySubmissionDateDesc;
	}

	public List<Submission> getSubmissionsForProblem( int problemId ) {
		return problemToSubs.getOrDefault( problemId, Collections.emptyList() );
	}

	public List<Submission> getSubmissionsForLanguage( Language language ) {
		return languageToSubs.getOrDefault( language, Collections.emptyList() );
	}

	private void init( SubmissionResultsByUser subs ) {
		subsOrderedBySubmissionDateDesc = subs.getSubs();
		Arrays.sort( subsOrderedBySubmissionDateDesc, ( a, b ) -> b.getSubId() - a.getSubId() );

		problemToSubs = Arrays.stream( subsOrderedBySubmissionDateDesc )
				.collect( Collectors.groupingBy( Submission::getProblemId ) );
		problemToSubs.values()
				.forEach( s -> Collections.sort( s, ( a, b ) -> b.getSubId() - a.getSubId() ) );

		languageToSubs = Arrays.stream( subsOrderedBySubmissionDateDesc )
				.collect( Collectors.groupingBy( Submission::getLanguage ) );
		languageToSubs.values()
				.forEach( s -> Collections.sort( s, ( a, b ) -> b.getSubId() - a.getSubId() ) );

	}
}
