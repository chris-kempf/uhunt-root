package com.kempf.uhunt.model;

import java.io.IOException;
import java.util.Set;

import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.client.UHuntAPISimpleFactory;

import lombok.AccessLevel;
import lombok.Getter;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
@Getter
public class UHuntModel {
	private static final String uhuntName = "anacharsis";
	private static final String lastUhunter = "willmcgowan85";

	@Getter( AccessLevel.NONE )
	private UHuntAPI api = UHuntAPISimpleFactory.getUHuntAPI();
	
	private UHuntUser user;
	private SolvedProblemsByUser solvedProblems;
	private ProblemDictionary problemDictionary;
	private UserSubmissionModel submissions;
	private RanklistEntry userRank;
	private RanklistEntry lastPlace;
	private Set<Integer> solvedPids;

	public UHuntModel() throws NumberFormatException, IOException {
		init();
	}

	private void init() throws NumberFormatException, IOException {
		int userId = api.getUserId( uhuntName );
		solvedProblems = api.getSolvedPids( userId );
		problemDictionary = new ProblemDictionary( api.getProblems() );

		SubmissionResultsByUser subsByUser = api.getSubmissions( userId );
		user = new UHuntUser( subsByUser.getName(), uhuntName, userId );
		submissions = new UserSubmissionModel( subsByUser );
		userRank = api.getRanklist( userId, 0, 0 ).get( 0 );
		solvedPids = api.getSolvedPids( userId ).getSolvedPids();
		lastPlace = api.getRanklist( api.getUserId( lastUhunter ), 0, 0 ).get( 0 );
	}
}
