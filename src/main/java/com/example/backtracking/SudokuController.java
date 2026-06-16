package com.example.backtracking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.controlsfx.control.spreadsheet.Grid;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class SudokuController {
    int zeroCounter = 0;

    @FXML
    ScrollPane sp = new ScrollPane();
    @FXML
    GridPane gp = new GridPane();
    @FXML
    Button showSolution;
    @FXML
    ImageView restart;
    @FXML
    Button revert;
    @FXML
    Button submit;
    @FXML
    Label resultLabel;
    int[][] grid = new int[9][9]; // for initialize
    int[][] gridBefore = new int[9][9]; // for the restart button
    int[][] gridAfter = new int[9][9]; // for the show solution button
    int[][] currentGrid = new int[9][9]; // for the return button

    public void initialize(){
        try {
            File f = new File("C:\\Users\\feras\\IdeaProjects\\backtracking\\src\\main\\java\\com\\example\\backtracking\\SudokuData.txt");
            Scanner sc = new Scanner(f);
            for(int i=0;i<9;++i){
                for(int j=0;j<9;++j) {
                    String s = sc.next();
                    if (s.equals("grid") || s.equals("=")) {
                        --j;
                        continue;
                    }
                    s = s.replace("{", "");
                    s = s.replace("}", "");
                    s = s.replace(",", "");
                    s = s.replaceAll("\\D", "");
                    int y = Integer.parseInt(s);
                    if(y>9){
                        resultLabel.setText("The Entered Sudoku Has A Value Larger Than 9!");
                        resultLabel.setStyle("-fx-font-family: impact;-fx-text-fill: Red");
                        showSolution.setDisable(true);
                        submit.setDisable(true);
                        revert.setDisable(true);
                        restart.setDisable(true);
                    }
                        grid[i][j] = Integer.parseInt(s);
                        gridBefore[i][j] = grid[i][j];
                }
            }
            fillGridPane(grid,gp,"white");
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void showSolution(ActionEvent e){
        int[][] g = new int[9][9];
        GridPane gridPane = new GridPane();
        g = grid;
        boolean result = Sudoku.solveSudoku(g);
        if(!result){
            resultLabel.setText("No Solution Found! Illegal Sudoku Puzzle!");
            resultLabel.setStyle("-fx-text-fill: red;-fx-font-family: impact;");
        }else {
            for (int i = 0; i < 9; ++i) {
                for (int j = 0; j < 9; ++j) {
                    gridAfter[i][j] = g[i][j];
                }
            }
           fillGridPane(g,gridPane,"black");
            submit.setDisable(true);
        }
    }
    public void restart(MouseEvent e){
        GridPane gridPane = new GridPane();
        int[][] g = gridBefore;
        fillGridPane(g,gridPane,"white");
        submit.setDisable(false);
        showSolution.setDisable(false);
        resultLabel.setText("");
    }
    public void checkAnswer(ActionEvent e){
        boolean result = submitAnswer();
        if(result){
            resultLabel.setText("You Solved The Soduku Correctly :)");
            resultLabel.setStyle("-fx-font-family: impact;-fx-text-fill: #00ff07");
            showSolution.setDisable(true);
        }
        else{
            resultLabel.setText("You Did NOT Solve The Soduku Correctly :(");
            resultLabel.setStyle("-fx-font-family: impact;-fx-text-fill: red");
        }
    }

    public boolean submitAnswer(){
        int[][] g = new int[9][9];
        for(int i=0;i<9;++i){
            for(int j=0;j<9;++j){
                g[i][j] = gridBefore[i][j];
            }
        }
        boolean result = Sudoku.solveSudoku(g);
        if(!result){
            return false;
        }else {
            GridPane gridPane = (GridPane) sp.getContent();
            int[][] userSolution = new int[9][9];
            for (int i = 0; i < 9; ++i) {
                for (int j = 0; j < 9; ++j) {
                    userSolution[i][j] = find(gridPane, i, j);
                    if (userSolution[i][j] != g[i][j]) {
                        return false;
                    }
                }
            }

            return true;
        }
    }

    public int find(GridPane gridPane, int row, int col){
        for(Node node: gridPane.getChildren()){
            int r = GridPane.getRowIndex(node);
            int c = GridPane.getColumnIndex(node);
            if(r==row && c==col){
                TextField tf = (TextField) node;
                try {
                    return Integer.parseInt(tf.getText());
                }catch(Exception e){

                }
            }
        }
        return -1;
    }
    public void fillGridPane(int[][] grid, GridPane gridPane,String color){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                TextField tf;
                if(grid[i][j]>0){
                    tf = new TextField(String.valueOf(grid[i][j]));
                    tf.setEditable(false);
                    tf.setFocusTraversable(false);
                }else{
                    ++zeroCounter;
                    tf = new TextField("");
                }

                tf.textProperty().addListener((observable, oldValue, newValue) -> {
                    getCurrentGrid();
                });
                tf.setTextFormatter(new javafx.scene.control.TextFormatter<>(e -> {
                    String newText = e.getControlNewText();
                    if (newText.matches("[1-9]?")) {
                        return e;
                    }
                    return null;
                }));
                String style;
                if((i>=0 && i<3) && (j>2 && j<6) || (i>2 && i<6) && (j>=0 && j<3) || i>5 && (j>2 && j<6) || (i>2 && i<6) && j>5){
                    style = "-fx-font-family: impact;-fx-alignment: center;-fx-background-color:#B04F57;-fx-font-size:20px;-fx-border-color:black;";
                }
                else {
                    style = "-fx-font-family: impact;-fx-alignment: center;-fx-background-color:#4fb0a8;-fx-font-size:20px;-fx-border-color:black;";
                }

                if(gridBefore[i][j]==0){
                    style+="-fx-text-fill:"+color;
                }else{
                    style+="-fx-text-fill:white";
                }
                tf.setStyle(style);
                gridPane.add(tf, j, i);
            }

        }
        if(zeroCounter==0){
            resultLabel.setText("The Entered Sudoku Puzzle Has No Empty Values!");
            resultLabel.setStyle("-fx-font-family: impact;-fx-text-fill: red");
            showSolution.setDisable(true);
        }
        gridPane.setAlignment(Pos.CENTER);
        for(int i=0;i<9;++i) {
            ColumnConstraints colConstraint = new ColumnConstraints();
            colConstraint.setMinWidth(44);
            colConstraint.setMaxWidth(44);
            colConstraint.setPrefWidth(44);
            gridPane.getColumnConstraints().add(colConstraint);

            RowConstraints rowConstraint = new RowConstraints();
            rowConstraint.setMinHeight(33);
            rowConstraint.setMaxHeight(33);
            rowConstraint.setPrefHeight(33);
            gridPane.getRowConstraints().add(rowConstraint);
        }
        gridPane.setHgap(0);
        gridPane.setVgap(0);
        gridPane.setStyle("-fx-border-color: white;");
        sp.setContent(gridPane);
    }
    public int[][] getCurrentGrid(){
        for(int i=0;i<9;++i){
            for(int j=0;j<9;++j){
                currentGrid[i][j] = find(gp,i,j);
            }
        }
        return currentGrid;
    }

    public void revert(ActionEvent e){
        GridPane gridPane = gp;
        sp.setContent(gridPane);
        submit.setDisable(false);
    }

    public void mouseOnShowSolution(MouseEvent e){
        showSolution.setStyle("-fx-background-radius:12;-fx-background-color: #B04F57;-fx-text-fill: white;");
    }
    public void mouseOffShowSolution(MouseEvent e){
        showSolution.setStyle("-fx-background-radius:12;-fx-background-color: #4fb0a8;-fx-text-fill: white;");
    }

    public void mouseOnSubmit(MouseEvent e){
        submit.setStyle("-fx-background-radius:12;-fx-background-color: #B04F57;-fx-text-fill: white;");
    }
    public void mouseOffSubmit(MouseEvent e){
        submit.setStyle("-fx-background-radius:12;-fx-background-color: #4fb0a8;-fx-text-fill: white;");
    }

    public void mouseOnReturn(MouseEvent e){
        revert.setStyle("-fx-background-radius:12;-fx-background-color: #B04F57;-fx-text-fill: white;");
    }
    public void mouseOffReturn(MouseEvent e){
        revert.setStyle("-fx-background-radius:12;-fx-background-color: #4fb0a8;-fx-text-fill: white;");
    }


      public void showSolutionOnMousePressed(MouseEvent e){
        showSolution.setScaleX(0.95);
        showSolution.setScaleY(0.95);
    }

    public void showSolutionOnMouseReleased(MouseEvent e){
        showSolution.setScaleX(1);
        showSolution.setScaleY(1);
    }
    public void submitOnMousePressed(MouseEvent e){
        submit.setScaleX(0.95);
        submit.setScaleY(0.95);
    }

    public void submitOnMouseReleased(MouseEvent e){
        submit.setScaleX(1);
        submit.setScaleY(1);
    }
    public void returnOnMousePressed(MouseEvent e){
        revert.setScaleX(0.95);
        revert.setScaleY(0.95);
    }

    public void returnOnMouseReleased(MouseEvent e){
        revert.setScaleX(1);
        revert.setScaleY(1);
    }

    public void restartOnMousePressed(MouseEvent e){
        restart.setScaleX(0.95);
        restart.setScaleY(0.95);
    }

    public void restartOnMouseReleased(MouseEvent e){
        restart.setScaleX(1);
        restart.setScaleY(1);
    }

}