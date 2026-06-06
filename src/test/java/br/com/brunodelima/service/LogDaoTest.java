package br.com.brunodelima.service;

import br.com.brunodelima.dao.LogDao;
import br.com.brunodelima.infra.LogOperacao;
import org.bson.Document;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LogDaoTest {

    private final LogDao logDao = new LogDao();

    @Test
    public void deveSalvarLogNoMongoDB() {
        LogOperacao log = new LogOperacao("TESTE", "LogDaoTest", "Teste de salvamento de log");
        assertDoesNotThrow(() -> logDao.salvar(log));
    }

    @Test
    public void deveListarLogsDoMongoDB() {
        LogOperacao log = new LogOperacao("TESTE", "LogDaoTest", "Log para listagem");
        logDao.salvar(log);

        List<Document> logs = logDao.listarTodos();
        assertNotNull(logs);
        assertFalse(logs.isEmpty());
    }

    @Test
    public void deveSalvarLogComCamposCorretos() {
        LogOperacao log = new LogOperacao("SALVAR", "Produto", "Produto teste salvo");
        logDao.salvar(log);

        List<Document> logs = logDao.listarTodos();
        Document ultimo = logs.get(logs.size() - 1);

        assertEquals("SALVAR", ultimo.getString("operacao"));
        assertEquals("Produto", ultimo.getString("entidade"));
    }
}