package com.futureinterns;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import weka.classifiers.Evaluation;
import weka.classifiers.functions.LinearRegression;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instances;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        String inputFilePath = "superstore_sales.csv";
        String outputFilePath = "forecast_results.csv";

        try {
            System.out.println("1. Initializing Time-Series Features...");
            // Define the structure of our Machine Learning Dataset
            ArrayList<Attribute> attributes = new ArrayList<>();
            attributes.add(new Attribute("Year"));
            attributes.add(new Attribute("Month"));
            attributes.add(new Attribute("DayOfWeek"));
            attributes.add(new Attribute("IsWeekend"));
            attributes.add(new Attribute("Sales")); // Target Variable

            Instances dataset = new Instances("SalesDemandData", attributes, 0);
            dataset.setClassIndex(dataset.numAttributes() - 1); // Set 'Sales' as the target to predict

            System.out.println("2. Reading and Cleaning Data...");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
            
            try (Reader in = new FileReader(inputFilePath)) {
                Iterable<CSVRecord> records = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build().parse(in);
                
                for (CSVRecord record : records) {
                    // Adjust header names based on your exact CSV columns
                    String dateStr = record.get("Order Date");
                    String salesStr = record.get("Sales");

                    if (dateStr == null || dateStr.isEmpty() || salesStr == null || salesStr.isEmpty()) continue;
                    dateStr = dateStr.replace("-", "/");
                    
                    LocalDate orderDate = LocalDate.parse(dateStr, formatter);
                    double year = orderDate.getYear();
                    double month = orderDate.getMonthValue();
                    double dayOfWeek = orderDate.getDayOfWeek().getValue();
                    double isWeekend = (dayOfWeek == 6 || dayOfWeek == 7) ? 1.0 : 0.0;
                    double sales = Double.parseDouble(salesStr.replaceAll("[^\\d.]", "")); // Clean currency symbols

                    // Add engineered features to our Weka dataset
                    double[] instanceValues = new double[]{year, month, dayOfWeek, isWeekend, sales};
                    dataset.add(new DenseInstance(1.0, instanceValues));
                }
            }

            System.out.println("Data loaded successfully. Total records: " + dataset.numInstances());

            // Split Data: 80% Training, 20% Testing
            int trainSize = (int) Math.round(dataset.numInstances() * 0.8);
            int testSize = dataset.numInstances() - trainSize;
            Instances trainData = new Instances(dataset, 0, trainSize);
            Instances testData = new Instances(dataset, trainSize, testSize);

            System.out.println("3. Training the Forecasting Model...");
            LinearRegression model = new LinearRegression();
            model.buildClassifier(trainData);

            System.out.println("4. Evaluating Model Performance...");
            Evaluation eval = new Evaluation(trainData);
            eval.evaluateModel(model, testData);
            System.out.println("Mean Absolute Error (MAE): $" + String.format("%.2f", eval.meanAbsoluteError()));

            System.out.println("5. Generating Forecast Output...");
            try (FileWriter writer = new FileWriter(outputFilePath)) {
                writer.append("Year,Month,Actual_Sales,Predicted_Sales\n");
                for (int i = 0; i < testData.numInstances(); i++) {
                    double actualSales = testData.instance(i).classValue();
                    double predictedSales = model.classifyInstance(testData.instance(i));
                    
                    writer.append(String.valueOf((int)testData.instance(i).value(0))).append(",")
                          .append(String.valueOf((int)testData.instance(i).value(1))).append(",")
                          .append(String.format("%.2f", actualSales)).append(",")
                          .append(String.format("%.2f", predictedSales)).append("\n");
                }
            }
            System.out.println("Success! Forecast saved to " + outputFilePath);

        } catch (Exception e) {
            System.err.println("\n=== EXECUTION FAILED ===");
            System.err.println("Error message: " + e.getMessage());
            System.err.println("========================\n");
            e.printStackTrace();
        }
    }
}