package com.kempf.uhunt.ui;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import com.kempf.uhunt.model.UHuntModel;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
@SuppressWarnings( "serial" )
public class UHuntUIMainFrame extends JFrame {
	private UHuntModel model;

	public UHuntUIMainFrame( UHuntModel model ) {
		this.model = model;

		initLayout();
	}

	private void initLayout() {
		setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		setSize( 1300, 800 );

		getContentPane().add( new UHuntUIMainPanel( model ) );
		setVisible( true );
	}

	private void installLookAndFeel() {
		try {
			for ( LookAndFeelInfo info : UIManager.getInstalledLookAndFeels() ) {
				if ( "Metal".equals( info.getName() ) ) {
					UIManager.setLookAndFeel( info.getClassName() );
				}
			}
		} catch ( Exception e ) {

		}
	}

}
