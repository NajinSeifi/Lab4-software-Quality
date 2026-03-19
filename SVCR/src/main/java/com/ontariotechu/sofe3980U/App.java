package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

public class App
{
    public static void main(String[] args)
    {
        String[] files = {"model_1.csv", "model_2.csv", "model_3.csv"};

        for (String filePath : files) {

            FileReader filereader;
            List<String[]> allData;

            try {
                filereader = new FileReader(filePath);
                CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
                allData = csvReader.readAll();
            } catch (Exception e) {
                System.out.println("Error reading the CSV file: " + filePath);
                continue; // move to next file instead of stopping program
            }

            // Metrics variables (RESET for each file)
            double mse = 0;
            double mae = 0;
            double mare = 0;
            double epsilon = 1e-10;
            int n = 0;

            // Loop through data
            for (String[] row : allData) {
                double y_true = Double.parseDouble(row[0]);
                double y_predicted = Double.parseDouble(row[1]);

                mse += Math.pow(y_true - y_predicted, 2);
                mae += Math.abs(y_true - y_predicted);
                mare += Math.abs(y_true - y_predicted) / (Math.abs(y_true) + epsilon);

                n++;
            }

            // Final calculations
            mse /= n;
            mae /= n;
            mare = (mare / n) * 100;

            // Print results
            System.out.println("\nResults for: " + filePath);
            System.out.println("MSE: " + mse);
            System.out.println("MAE: " + mae);
            System.out.println("MARE: " + mare + "%");
        }
    }
}