package com.example.trigonsolver;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EquationPlotter {

    private NumberAxis xAxis = new NumberAxis();
    private NumberAxis yAxis = new NumberAxis();
    private LineChart<Number, Number> chart =
            new LineChart<>(xAxis, yAxis);

    private List<Double> lastX = new ArrayList<>();
    private List<Double> lastY = new ArrayList<>();

    public BorderPane plot(String equation,
                           Color color,
                           boolean showDerivative) {

        chart.setCreateSymbols(false);
        chart.getData().clear();
        lastX.clear();
        lastY.clear();

        EquationSolver solver = new EquationSolver(equation);

        XYChart.Series<Number, Number> series =
                new XYChart.Series<>();
        series.setName(equation);

        XYChart.Series<Number, Number> derivativeSeries =
                new XYChart.Series<>();
        derivativeSeries.setName("Derivative");

        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        for (double x = -2 * Math.PI; x <= 2 * Math.PI; x += 0.01) {
            try {
                double y = solver.evaluate(x);

                lastX.add(x);
                lastY.add(y);

                series.getData().add(new XYChart.Data<>(x, y));

                minY = Math.min(minY, y);
                maxY = Math.max(maxY, y);

                if (showDerivative) {
                    double dy = solver.derivative(x);
                    derivativeSeries.getData()
                            .add(new XYChart.Data<>(x, dy));
                }

            } catch (Exception ignored) {}
        }

        chart.getData().add(series);

        if (showDerivative)
            chart.getData().add(derivativeSeries);

        // Auto scale
        yAxis.setAutoRanging(false);
        yAxis.setLowerBound(minY - 1);
        yAxis.setUpperBound(maxY + 1);

        series.getNode().setStyle(
                "-fx-stroke: " + toRgbString(color) + ";");

        BorderPane root = new BorderPane(chart);

        return root;
    }

    private String toRgbString(Color c) {
        return "rgb(" +
                (int)(c.getRed()*255) + "," +
                (int)(c.getGreen()*255) + "," +
                (int)(c.getBlue()*255) + ")";
    }

    public void savePNG() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters()
                .add(new FileChooser.ExtensionFilter("PNG", "*.png"));

        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try {
                ImageIO.write(
                        SwingFXUtils.fromFXImage(
                                chart.snapshot(new SnapshotParameters(), null),
                                null),
                        "png",
                        file
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void exportCSV() {
        CSVExporter.export(lastX, lastY);
    }

    public LineChart<Number, Number> getChart() {
        return chart;
    }
}
