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
                System.out.println("Error reading file: " + filePath);
                continue;
            }

            int TP = 0, TN = 0, FP = 0, FN = 0;

            for (String[] row : allData) {
                double true_val = Double.parseDouble(row[0]);
                int y_true = (true_val >= 0.5) ? 1 : 0;
                double prob = Double.parseDouble(row[1]);
                int y_pred = (prob >= 0.5) ? 1 : 0;

                if (y_true == 1 && y_pred == 1) TP++;
                else if (y_true == 0 && y_pred == 0) TN++;
                else if (y_true == 0 && y_pred == 1) FP++;
                else if (y_true == 1 && y_pred == 0) FN++;
            }

            double accuracy = (double)(TP + TN) / (TP + TN + FP + FN);
            double precision = (double)TP / (TP + FP);
            double recall = (double)TP / (TP + FN);
            double f1 = 2 * precision * recall / (precision + recall);

            System.out.println("\nResults for: " + filePath);
            System.out.println("TP: " + TP + " TN: " + TN + " FP: " + FP + " FN: " + FN);
            System.out.println("Accuracy: " + accuracy);
            System.out.println("Precision: " + precision);
            System.out.println("Recall: " + recall);
            System.out.println("F1 Score: " + f1);
        }
    }
}