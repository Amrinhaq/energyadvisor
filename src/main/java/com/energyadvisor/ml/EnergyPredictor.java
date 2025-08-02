package com.energyadvisor.ml;

import org.apache.commons.csv.CSVFormat;
import org.springframework.stereotype.Component;
import smile.data.DataFrame;
import smile.data.formula.Formula;
import smile.io.Read;
import smile.regression.LinearModel;
import smile.regression.OLS;

import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class EnergyPredictor {

    private LinearModel model;   // ✅ correct type

    public EnergyPredictor() {
        try {
            Path csvPath = Paths.get(getClass().getClassLoader().getResource("energy_usage.csv").toURI());
            //DataFrame df = Read.csv(csvPath);
          //  DataFrame df = Read.csv(csvPath, CSVFormat.DEFAULT.withHeader(true).withDelimiter(','));
            //DataFrame df = Read.csv("C:/Users/amrin/Downloads/energyadvisor/target/classes/energy_usage.csv", CSVFormat.DEFAULT.withHeader(true).withDelimiter(',').withQuote('"'));
            DataFrame df = Read.csv(
                    "C:/Users/amrin/Downloads/energyadvisor/target/classes/energy_usage.csv",
                    CSVFormat.DEFAULT.withFirstRecordAsHeader().withDelimiter(',').withQuote('"')
            );

            System.out.println(df.schema());

            //System.out.println(df.schema());
            Formula formula = Formula.lhs("Predicted_savings");
            model = OLS.fit(formula, df);
            System.out.println("Model trained successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double predict(double acHours, double tvHours, double fridgeHours, int usageTime, double bill) {
        double[] features = {acHours, tvHours, fridgeHours, usageTime, bill};
        return model.predict(features);
    }
}
