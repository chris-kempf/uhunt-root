package com.kempf.uhunt.model;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.client.UHuntAPISimpleFactory;
import com.kempf.uhunt.service.UHuntService;

import lombok.Getter;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
@Getter
public class UHuntModel {
	private static final String uhuntName = "anacharsis";
	private static final String lastUhunter = "willmcgowan85";

	private UHuntAPI api = UHuntAPISimpleFactory.getUHuntAPI();
	private UHuntService service;
	private UHuntUser user;
	private SolvedProblemsByUser solvedProblems;
	private ProblemDictionary problemDictionary;
	private UserSubmissionModel submissions;
	private RanklistEntry userRank;
	private RanklistEntry lastPlace;
	private Set<Integer> solvedPids;

	public UHuntModel( UHuntService service ) throws NumberFormatException, IOException {
		this.service = service;

		init();
	}

	public List<String> getRivals() {
		return service.getRivals();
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
