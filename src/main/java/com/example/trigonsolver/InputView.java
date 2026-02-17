package com.example.trigonsolver;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class InputView {

    public void show(Stage stage) {

        TextField equationField =
                new TextField("3*sin(x)");

        ColorPicker colorPicker =
                new ColorPicker(Color.BLUE);

        CheckBox derivativeBox =
                new CheckBox("Show Derivative");

        CheckBox darkMode =
                new CheckBox("Dark Mode");

        Button plotBtn = new Button("Plot");
        Button saveBtn = new Button("Save PNG");
        Button csvBtn = new Button("Export CSV");

        VBox root = new VBox(10,
                new Label("Enter Equation:"),
                equationField,
                colorPicker,
                derivativeBox,
                darkMode,
                plotBtn,
                saveBtn,
                csvBtn);

        root.setPadding(new Insets(15));

        EquationPlotter plotter =
                new EquationPlotter();

        plotBtn.setOnAction(e -> {

            Stage graphStage = new Stage();

            Scene scene = new Scene(
                    plotter.plot(
                            equationField.getText(),
                            colorPicker.getValue(),
                            derivativeBox.isSelected()),
                    900, 600);

            if (darkMode.isSelected()) {
                scene.getRoot().setStyle(
                        "-fx-base: #202020;" +
                                "-fx-background: #202020;" +
                                "-fx-text-fill: white;");
            }

            graphStage.setScene(scene);
            graphStage.show();
        });

        saveBtn.setOnAction(e -> plotter.savePNG());
        csvBtn.setOnAction(e -> plotter.exportCSV());

        stage.setScene(new Scene(root, 400, 350));
        stage.setTitle("Professional Function Plotter");
        stage.show();
    }
}
