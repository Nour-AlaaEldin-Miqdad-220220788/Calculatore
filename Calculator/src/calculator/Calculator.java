/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Calculator extends Application {
    TextField tf1 = new TextField(); 
    TextField tf2 = new TextField();
    Label Result = new Label("Result: ");
    Label History = new Label("History: \n");
    BorderPane p = new BorderPane();
    String op = "";
    
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        try { new FileWriter("history.txt").close(); } catch(Exception e) {}

        tf1.setPrefHeight(40);
        tf1.setFont(Font.font("Arial", 16));
        tf2.setPrefHeight(40);
        tf2.setFont(Font.font("Arial", 16));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        Button add = new Button("+");
        Button sub = new Button("-");
        Button mul = new Button("*");
        Button div = new Button("/");
        Button clear = new Button("Clear");
        Button history = new Button("History");

        add.setPrefSize(60, 40);
        sub.setPrefSize(60, 40);
        mul.setPrefSize(60, 40);
        div.setPrefSize(60, 40);
        clear.setPrefSize(130, 40);
        history.setPrefSize(130, 40);

        grid.add(add, 0, 0);
        grid.add(sub, 1, 0);
        grid.add(mul, 2, 0);
        grid.add(div, 3, 0);
        grid.add(clear, 0, 1, 2, 1);
        grid.add(history, 2, 1, 2, 1);

        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(
                new Label("Number 1:"), tf1,
                new Label("Number 2:"), tf2,
                grid, 
                Result,  
                History
        );
        p.setCenter(vbox);

        add.setOnAction(e -> { op = "+"; doCalculate(); });
        sub.setOnAction(e -> { op = "-"; doCalculate(); });
        mul.setOnAction(e -> { op = "*"; doCalculate(); });
        div.setOnAction(e -> { op = "/"; doCalculate(); });

        clear.setOnAction(e -> {
            tf1.setText("");
            tf2.setText("");
            Result.setText("Result: ");
            History.setText("History: \n");
        });

        history.setOnAction(e -> {
            try {
                File f = new File("history.txt");
                if (f.exists()) {
                    Scanner s = new Scanner(f);
                    String allHistory = "History: \n";
                    while (s.hasNextLine()) {
                        String line = s.nextLine();
                        allHistory = allHistory + line + "\n";
                    }
                   History.setText(allHistory);
                    s.close();
                }
            } catch (Exception ex) {
                System.out.println("Error ");
            }
        });

        Scene scene = new Scene(p, 400, 580);
        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public void doCalculate() {
        try {
            float n1 = Float.parseFloat(tf1.getText());
            float n2 = Float.parseFloat(tf2.getText());
            float res = 0;
            switch (op) {
                case "+": res = n1 + n2; break;
                case "-": res = n1 - n2; break;
                case "*": res = n1 * n2; break;
                case "/": 
                    if (n2 == 0) {
                        Result.setText("error");
                        return;
                    }
                    res = n1 / n2; 
                    break;
            }
           Result.setText("Result: " + res);

            FileWriter fw = new FileWriter("history.txt", true);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(n1 + " " + op + " " + n2 + " = " + res);
            pw.close();
            fw.close();

        } catch (Exception e) {         
            Result.setText("Result: Enter valid numbers!");
        }}}