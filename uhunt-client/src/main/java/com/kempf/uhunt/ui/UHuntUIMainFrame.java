package com.kempf.uhunt.ui;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.event.KeyEvent;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import com.kempf.swingbaseui.lnf.LnFSelectionPanelIT;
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
		setSize( 1600, 800 );

		getContentPane().add( new UHuntUIMainPanel( model ) );
		this.setJMenuBar( getUHuntMenuBar() );

		setVisible( true );
	}

	private JMenuBar getUHuntMenuBar() {
		JMenuBar menuBar = new JMenuBar();

		JMenu menu = new JMenu( "View" );
		menuBar.add( menu );

		JMenuItem menuItem = new JMenuItem( "Update L&F", KeyEvent.VK_L );
		menuItem.addActionListener( e -> showLnFPopup() );
		menu.add( menuItem );

		return menuBar;
	}

	private void showLnFPopup() {
		new LnFDialog( this ).setVisible( true );
	}

	private static class LnFDialog extends JDialog {

		public LnFDialog( Frame parent ) {
			super( parent, "Enter data", true );

			initUI();
		}

		private void initUI() {
			JPanel panel = new JPanel( new BorderLayout() );
			panel.add( new LnFSelectionPanelIT(), BorderLayout.CENTER );

			getContentPane().add( panel );
		}
	}

}
