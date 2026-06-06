package br.com.brunodelima.dao;

import br.com.brunodelima.infra.LogOperacao;
import br.com.brunodelima.infra.MongoUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class LogDao {

    private MongoCollection<Document> collection;

    public LogDao() {
        MongoDatabase db = MongoUtil.getDatabase();
        this.collection = db.getCollection("logs");
    }

    public void salvar(LogOperacao log) {
        Document doc = new Document()
                .append("operacao", log.getOperacao())
                .append("entidade", log.getEntidade())
                .append("descricao", log.getDescricao())
                .append("dataHora", log.getDataHora().toString());
        collection.insertOne(doc);
        System.out.println("Log salvo no MongoDB: " + log);
    }

    public List<Document> listarTodos() {
        List<Document> lista = new ArrayList<>();
        collection.find().into(lista);
        return lista;
    }
}