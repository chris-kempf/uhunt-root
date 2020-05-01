package com.kempf.uhunt.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.kempf.uhunt.Problem;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */

public class ProblemDictionary {
	private Map<Integer, Problem> idToProblem;
	private Map<Integer, Problem> numberToProblem;

	public ProblemDictionary( List<Problem> ps ) {
		init( ps );
	}

	public int getProblemId( int problemNum ) {
		return getProblemForNum( problemNum ).getProblemId();
	}

	public int getProblemNum( int problemId ) {
		return getProblemForId( problemId ).getProblemNum();
	}

	public Problem getProblemForId( int problemId ) {
		return idToProblem.get( problemId );
	}

	public Problem getProblemForNum( int problemNum ) {
		return numberToProblem.get( problemNum );
	}

	private void init( List<Problem> ps ) {
		idToProblem = ps.stream().collect( Collectors.toMap( Problem::getProblemId, Function.identity() ) );
		numberToProblem = ps.stream().collect( Collectors.toMap( Problem::getProblemNum, Function.identity() ) );
	}
}
