package com.example.spark;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

import static org.apache.spark.sql.functions.*;

public class SalesProcessor {
    public static void process(SparkSession spark) {
        String out = "file:///C:/spark_out/category_sales_" + System.currentTimeMillis();

        Dataset<Row> sales = spark.read()
                .option("header", true)
                .option("inferSchema", true)
                .csv("input/sales.csv");

        Dataset<Row> categorySales = sales
                .groupBy("category")
                .agg(sum("amount").alias("total_sales"));

        categorySales.show();

        categorySales.write()
                .mode("overwrite")
                .parquet(out);
    }
}
