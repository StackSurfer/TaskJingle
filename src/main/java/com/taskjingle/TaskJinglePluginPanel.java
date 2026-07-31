package com.taskjingle;

import net.runelite.client.ui.PluginPanel;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class TaskJinglePluginPanel extends PluginPanel
{
	public TaskJinglePluginPanel(TaskJinglePlugin plugin)
	{
		super(false);

		setLayout(new BorderLayout());
		setBorder(new EmptyBorder(10, 10, 10, 10));

		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setLayout(new GridLayout(0, 1, 0, 10));

		JButton testTaskJingleButton = new JButton("Test Task Jingle");
		testTaskJingleButton.addActionListener(e -> plugin.testcustomtrack());

		JButton testLvlJingleButton = new JButton("Test Level Up Jingle");
		testLvlJingleButton.addActionListener(e -> plugin.testcustomltrack());

		buttonsPanel.add(testTaskJingleButton);
		buttonsPanel.add(testLvlJingleButton);

		add(buttonsPanel, BorderLayout.NORTH);
	}
}
