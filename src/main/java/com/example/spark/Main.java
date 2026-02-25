package com.example.spark;

import org.apache.spark.sql.SparkSession;

public class Main {

    public static void main(String[] args) {

        System.setProperty("hadoop.home.dir", "C:\\hadoop");
        SparkSession spark = SparkSessionFactory.createSession();

        SalesProcessor.process(spark);

        spark.stop();
    }
}
