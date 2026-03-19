package com.ontariotechu.sofe3980U;


import java.io.FileReader; 
import java.util.List;
import com.opencsv.*;

/**
 * Evaluate Single Variable Continuous Regression
 *
 */
public class App 
{
    public static void main(String[] args)
    {
        String filePath = "model.csv";
        FileReader filereader;
        List<String[]> allData;

        try {
            filereader = new FileReader(filePath);
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println("Error reading the CSV file");
            return;
        }

        int correct = 0;
        int total = 0;

        for (String[] row : allData) {

            int y_true = Integer.parseInt(row[0]);

            // find predicted class (max probability)
            int predictedClass = 1;
            double maxProb = Double.parseDouble(row[1]);

            for (int i = 2; i < row.length; i++) {
                double prob = Double.parseDouble(row[i]);
                if (prob > maxProb) {
                    maxProb = prob;
                    predictedClass = i; // index = class number
                }
            }

            if (predictedClass == y_true) {
                correct++;
            }

            total++;
        }

        double accuracy = (double) correct / total;

        System.out.println("Correct: " + correct);
        System.out.println("Total: " + total);
        System.out.println("Accuracy: " + accuracy);
    }
	
}
