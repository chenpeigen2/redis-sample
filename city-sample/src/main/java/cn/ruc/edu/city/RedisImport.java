package cn.ruc.edu.city;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.lambdaworks.redis.RedisClient;
import com.lambdaworks.redis.RedisConnection;
import com.lambdaworks.redis.RedisURI;

public class RedisImport {

    public static void main(String[] args) {

        String csvFile = "./csv/uscities.csv";
        BufferedReader br = null;
        String line = "";
        String cvsSplitBy = ",";
        RedisClient redisClient = new RedisClient(RedisURI.create("redis://127.0.0.1:6379"));
        RedisConnection<String, String> connection = redisClient.connect();

        try {

            br = new BufferedReader(new FileReader(csvFile));
            while ((line = br.readLine()) != null) {

                String[] city = line.split(cvsSplitBy);
                connection.set(city[0].replace("\"", ""), city[8].replace("\"", ""));
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        connection.close();
        redisClient.shutdown();

    }

}