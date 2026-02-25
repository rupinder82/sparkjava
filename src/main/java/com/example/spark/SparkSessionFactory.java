package com.example.spark;

import org.apache.spark.sql.SparkSession;

public class SparkSessionFactory {

    public static SparkSession createSession() {


               return SparkSession.builder()
                .appName("Sales Analytics Project")
                .master("local[*]")
                       // Put temp + warehouse in a safe location (not Downloads/User profile)
                       .config("spark.local.dir", "C:/spark_tmp/spark-local")
                       .config("spark.sql.warehouse.dir", "file:///C:/spark_tmp/spark-warehouse")

                       // Avoid some Windows NativeIO paths
                       .config("spark.hadoop.fs.file.checksum.enabled", "false")
                       .config("spark.hadoop.mapreduce.fileoutputcommitter.algorithm.version", "2")

                       // Try to prevent native lib usage
                       .config("spark.hadoop.hadoop.native.lib", "false")
                       .config("spark.hadoop.io.native.lib.available", "false")                       .getOrCreate();
    }
}
