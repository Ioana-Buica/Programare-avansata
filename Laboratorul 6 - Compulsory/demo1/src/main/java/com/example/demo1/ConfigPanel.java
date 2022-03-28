package com.example.demo1;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class ConfigPanel extends JPanel {
    final MainFrame frame;
    JLabel label;
    JSpinner spinner;

    JSpinner rows, cols;
    int row= 10 ,col = 10;
    JButton createBtn;

    public ConfigPanel(MainFrame frame) {
        this.frame = frame;
        init();
    }

    private void init() {
        //create the label and the spinner
        label = new JLabel("Grid size:");
        //spinner = new JSpinner(new SpinnerNumberModel(10, 2, 100, 1));

        //create spinners for rows and cols, and the button
        //int rows,cols;
        rows = new JSpinner(new SpinnerNumberModel(10, 2, 100, 1));
        cols = new JSpinner(new SpinnerNumberModel(10, 2, 100, 1));

        createBtn = new JButton("Create");

        add(label); //JPanel uses FlowLayout by default
        add(rows);
        add(cols);
        add(createBtn);
        createBtn.addActionListener(this::saveRowsCols);
        //...TODO
    }

    private void saveRowsCols(ActionEvent e) {
        row = Integer.parseInt(String.valueOf(rows.getValue()));
        col = Integer.parseInt(String.valueOf(cols.getValue()));
    }


    public int getRows() {
        return row;
    }
    public int getCols() {
        return col;
    }
}