package br.com.brunodelima.infra;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoUtil {

    private static MongoClient client;

    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create("mongodb://localhost:27017");
        }
        return client.getDatabase("sistema_vendas_logs");
    }

    public static void fechar() {
        if (client != null) {
            client.close();
            client = null;
        }
    }
}