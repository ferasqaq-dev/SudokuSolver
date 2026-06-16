package com.example.backtracking;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class SudokuPuzzle extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SudokuPuzzle.class.getResource("SudokuGUI.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 650);
        stage.setTitle("Sudoku Puzzle");
        stage.getIcons().add(new Image("C:\\Users\\feras\\IdeaProjects\\backtracking\\src\\main\\resources\\com\\example\\backtracking\\SudokuLogo.JPG"));
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}