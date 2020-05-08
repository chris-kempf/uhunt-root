package com.kempf.uhunt.model;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.stream.Collectors;

import com.kempf.uhunt.Problem;
import com.kempf.uhunt.RanklistEntry;
import com.kempf.uhunt.SolvedProblemsByUser;
import com.kempf.uhunt.SubmissionResultsByUser;
import com.kempf.uhunt.client.UHuntAPI;
import com.kempf.uhunt.model.pdf.PdfProblemDisplayer;
import com.kempf.uhunt.model.pdf.ProblemDisplayer;
import com.kempf.uhunt.service.UHuntService;

import lombok.Getter;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
@Getter
public class UHuntModel {
	public static final String PDF_VIEWING_APP = "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe";
	public static final String PDF_ROOT = "D:\\UVA\\raw-problem-stmts\\";

	private static final String uhuntName = "anacharsis";
	private static final String lastUhunter = "willmcgowan85";

	private CountDownLatch countDown;
	private UHuntAPI api = new PoolBackedUHuntAPI( 10 );
	private UHuntService service;
	private UHuntUser user;
	private SolvedProblemsByUser solvedProblems;
	private ProblemDictionary problemDictionary;
	private UserSubmissionModel submissions;
	private RanklistEntry userRank;
	private RanklistEntry lastPlace;
	private Set<Integer> solvedPids;
	private Set<Integer> failedPids;
	private Map<String, List<Problem>> rivalToSolvedProblems = new HashMap<>();
	private ProblemDisplayer problemDisplayer;

	public UHuntModel( UHuntService service ) throws NumberFormatException, IOException, InterruptedException {
		this.service = service;

		init();
	}

	public List<String> getRivals() {
		return service.getRivals();
	}

	public void openPdf( int problemId ) {
		problemDisplayer.displayProblemStatement( problemDictionary.getProblemForId( problemId ) );
	}

	public List<Problem> getProblemsSolvedByRival( String rival ) {
		try {
			if ( !rivalToSolvedProblems.containsKey( rival ) ) {
				int userId = api.getUserId( rival );

				Set<Integer> rivalSolvedPids = api.getSolvedPids( userId ).getSolvedPids();
				rivalSolvedPids.removeAll( solvedPids );

				rivalToSolvedProblems.put( rival, problemDictionary.getProblemsForPids( rivalSolvedPids ) );
			}

			return rivalToSolvedProblems.get( rival );
		} catch ( Throwable t ) {
			t.printStackTrace();
			return Collections.emptyList();
		}
	}

	public SolvedState getSolvedState( int problemId ) {
		if ( getSolvedPids().contains( problemId ) ) {
			return SolvedState.Solved;
		} else if ( getFailedPids().contains( problemId ) ) {
			return SolvedState.Failed;
		} else {
			return SolvedState.NotAttempted;
		}
	}

	private void init() throws NumberFormatException, IOException, InterruptedException {
		int userId = api.getUserId( uhuntName );

		countDown = new CountDownLatch( 5 );

		new Thread( () -> loadUserAndSubmissions( userId ) ).start();
		new Thread( () -> loadProblemDictionary() ).start();
		new Thread( () -> loadUserRank( userId ) ).start();
		new Thread( () -> loadSolvedPids( userId ) ).start();
		new Thread( () -> loadLastPlace() ).start();

		countDown.await();

		failedPids = Arrays.stream( submissions.getAllSubmissions() )
				.map( s -> s.getProblemId() )
				.collect( Collectors.toSet() );
		failedPids.removeAll( solvedPids );

		problemDisplayer = new PdfProblemDisplayer( PDF_VIEWING_APP, PDF_ROOT );
	}

	private void loadProblemDictionary() {
		try {
			problemDictionary = new ProblemDictionary( api.getProblems() );
		} catch ( Throwable t ) {
			t.printStackTrace();
		} finally {
			countDown.countDown();
		}
	}

	private void loadLastPlace() {
		try {
			lastPlace = api.getRanklist( api.getUserId( lastUhunter ), 0, 0 ).get( 0 );
		} catch ( Throwable t ) {
			t.printStackTrace();
		} finally {
			countDown.countDown();
		}
	}

	private void loadSolvedPids( int userId ) {
		try {
			solvedProblems = api.getSolvedPids( userId );
			solvedPids = solvedProblems.getSolvedPids();
		} catch ( Throwable t ) {
			t.printStackTrace();
		} finally {
			countDown.countDown();
		}
	}

	private void loadUserAndSubmissions( int userId ) {
		try {
			SubmissionResultsByUser subsByUser = api.getSubmissions( userId );
			user = new UHuntUser( subsByUser.getName(), uhuntName, userId );
			submissions = new UserSubmissionModel( subsByUser );
		} catch ( Throwable t ) {
			t.printStackTrace();
		} finally {
			countDown.countDown();
		}
	}

	private void loadUserRank( int userId ) {
		try {
			userRank = api.getRanklist( userId, 0, 0 ).get( 0 );
		} catch ( Throwable t ) {
			t.printStackTrace();
		} finally {
			countDown.countDown();
		}

	}
}
