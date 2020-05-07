package com.kempf.uhunt.model.pdf;

import java.io.IOException;

import com.kempf.uhunt.Problem;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
  * @since May 7, 2020
  * @author anacharis
  */
@Data
@AllArgsConstructor
public class PdfProblemDisplayer implements ProblemDisplayer {
	private String pathToDisplayApp;
	private String pathToProblemStatementRoot;

	@Override
	public void displayProblemStatement( Problem problem ) {
		String subFolder = String.valueOf( problem.getProblemNum() / 100 * 100 );
		String pdfFile = pathToProblemStatementRoot + "/" + subFolder + "/" + problem.getProblemNum() + ".pdf";

		try {
			Runtime.getRuntime().exec( new String[] { pathToDisplayApp, pdfFile } );
		} catch ( IOException e ) {
			e.printStackTrace();
		}
	}

	public static void main( String[] args ) {
		PdfProblemDisplayer displayer = new PdfProblemDisplayer( "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe",
				"D:\\UVA\\raw-problem-stmts\\" );

		Problem p100 = new Problem();
		p100.setProblemNum( 100 );
		displayer.displayProblemStatement( p100 );

		Problem p455 = new Problem();
		p455.setProblemNum( 455 );
		displayer.displayProblemStatement( p455 );
	}

}
