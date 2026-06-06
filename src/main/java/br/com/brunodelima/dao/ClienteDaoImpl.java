package br.com.brunodelima.dao;

import br.com.brunodelima.infra.JPAUtil;
import br.com.brunodelima.infra.LogOperacao;
import br.com.brunodelima.model.Cliente;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ClienteDaoImpl implements IClienteDao {

    private final LogDao logDao = new LogDao();

    @Override
    public String salvar(Cliente cliente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("SALVAR", "Cliente", "Cliente salvo: " + cliente.getNome()));
            return "Cliente salvo com sucesso: " + cliente.getNome();
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao salvar cliente: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public String atualizar(Cliente cliente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("ATUALIZAR", "Cliente", "Cliente atualizado: " + cliente.getNome()));
            return "Cliente atualizado com sucesso: " + cliente.getNome();
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao atualizar cliente: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public String excluir(String cpf) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente cliente = buscarPorCpf(cpf);
            if (cliente == null) return "Nenhum cliente encontrado com CPF: " + cpf;
            em.remove(em.merge(cliente));
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("EXCLUIR", "Cliente", "Cliente excluído com CPF: " + cpf));
            return "Cliente excluído com sucesso.";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao excluir cliente: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente buscarPorCpf(String cpf) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT c FROM Cliente c WHERE c.cpf = :cpf", Cliente.class)
                    .setParameter("cpf", cpf)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Cliente> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}