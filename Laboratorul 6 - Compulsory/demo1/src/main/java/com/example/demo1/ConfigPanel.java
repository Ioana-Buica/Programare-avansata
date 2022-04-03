package com.example.demo1;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class ConfigPanel extends JPanel {
    final MainFrame frame;
    JLabel label;

    JSpinner rows, cols;
    int row ,col;

    JButton createBtn;

    public ConfigPanel(MainFrame frame) {
        this.frame = frame;
        init();
    }

    private void init() {
        //create the label and the spinner
        label = new JLabel("Grid size:");

        //create spinners for rows and cols, and the button
        rows = new JSpinner(new SpinnerNumberModel(10, 2, 100, 1));
        cols = new JSpinner(new SpinnerNumberModel(10, 2, 100, 1));

        createBtn = new JButton("Create");
        //row = col = 10;

        add(label); //JPanel uses FlowLayout by default
        add(rows);
        add(cols);
        add(createBtn);

        createBtn.addActionListener(this::saveRowsCols);
    }

    private void saveRowsCols(ActionEvent e) {
        row = Integer.parseInt(String.valueOf(rows.getValue()));
        col = Integer.parseInt(String.valueOf(cols.getValue()));
        frame.create();
        frame.setVisible(true);
    }


    public int getRows() {
        return row;
    }
    public int getCols() {
        return col;
    }
}