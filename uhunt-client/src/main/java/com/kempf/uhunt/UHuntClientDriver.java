package com.kempf.uhunt;

import java.io.IOException;

import javax.swing.SwingUtilities;

import com.kempf.uhunt.model.UHuntModel;
import com.kempf.uhunt.service.UHuntService;
import com.kempf.uhunt.ui.UHuntUIMainFrame;

/**
 * @since Apr 30, 2020
 * @author anacharis
 */
public class UHuntClientDriver {

	public static void main( String[] args ) throws NumberFormatException, IOException, InterruptedException {
		final UHuntModel model = new UHuntModel( new UHuntService() );

		SwingUtilities.invokeLater( () -> new UHuntUIMainFrame( model ) );
	}

}
