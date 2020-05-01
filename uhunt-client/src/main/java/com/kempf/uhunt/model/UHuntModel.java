package com.kempf.uhunt.model;

import java.io.IOException;

import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.client.UHuntAPISimpleFactory;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
public class UHuntModel {
	private static final String uhuntName = "anacharsis";

	private UHuntAPI api = UHuntAPISimpleFactory.getUHuntAPI();
	private UHuntUser user;
	private SolvedProblemsByUser solvedProblems;
	private ProblemDictionary problemDictionary;

	public UHuntModel() throws NumberFormatException, IOException {
		init();
	}

	private void init() throws NumberFormatException, IOException {
		int userId = api.getUserId( uhuntName );
		solvedProblems = api.getSolvedPids( userId );
		problemDictionary = new ProblemDictionary( api.getProblems() );

		SubmissionResultsByUser subsByUser = api.getSubmissions( userId );
		System.out.println( "init" );
	}
}
