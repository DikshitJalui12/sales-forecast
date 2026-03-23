# Sales & Demand Forecasting System 📊

An end-to-end Machine Learning pipeline built in Java to predict future retail sales based on historical data. This project was developed as part of **Machine Learning Task 1 for Future Interns**, focusing on practical, business-driven AI applications.

## 🎯 Project Objective
The goal of this project is to process raw time-series sales data, engineer relevant features (such as seasonality and weekend flags), and utilize a Machine Learning regression model to accurately forecast future demand. This enables business stakeholders to optimize inventory, manage cash flow, and prepare staffing schedules.

## 🛠️ Technology Stack
* **Language:** Java
* **Build Tool:** Maven
* **Machine Learning Library:** Weka (Waikato Environment for Knowledge Analysis)
* **Data Processing:** Apache Commons CSV, `java.time` API
* **Visualization:** Power BI / Tableau (for final output analysis)

## ⚙️ Core Features
* **Automated Data Ingestion:** Safely parses and cleans raw CSV business data, handling missing values and normalizing inconsistent date formats.
* **Time-Based Feature Engineering:** Extracts temporal features (`Year`, `Month`, `DayOfWeek`, `IsWeekend`) from standard date strings to feed into the mathematical model.
* **Linear Regression Modeling:** Utilizes Weka's robust regression algorithms to find trends across 80% of the training data.
* **Evaluation Metrics:** Calculates and reports the Mean Absolute Error (MAE) against a 20% testing split to prove model reliability.
* **Business Deliverable Output:** Generates a clean `forecast_results.csv` comparing actual vs. predicted sales for easy integration into BI dashboards.

## 📋 Requirements
To run this project locally, you will need:
* Java Development Kit (JDK) 11 or higher
* Apache Maven installed and configured in your system PATH
* An IDE like VS Code (with Java Extension Pack) or IntelliJ IDEA

## 🚀 How to Run
1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/YourUsername/Sales-Demand-Forecasting-Java.git](https://github.com/YourUsername/Sales-Demand-Forecasting-Java.git)
    cd Sales-Demand-Forecasting-Java
    ```
2.  **Ensure data is present:**
    Place your `superstore_sales.csv` dataset in the root directory of the project.
3.  **Compile and execute via Maven:**
    ```bash
    mvn clean compile exec:java "-Dexec.mainClass=com.futureinterns.App"
    ```
4.  **View Results:**
    The program will output the model's Mean Absolute Error to the console and generate a `forecast_results.csv` file containing the predictions.

## 👨‍💻 Author
**Dikshit Kumar Jalui** *B.Tech AI & ML*

---
*Built for the Future Interns Machine Learning track.*