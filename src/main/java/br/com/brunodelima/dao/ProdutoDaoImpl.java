package br.com.brunodelima.dao;

import br.com.brunodelima.infra.JPAUtil;
import br.com.brunodelima.infra.LogOperacao;
import br.com.brunodelima.model.Estoque;
import br.com.brunodelima.model.Produto;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ProdutoDaoImpl implements IProdutoDao {

    private final LogDao logDao = new LogDao();

    @Override
    public String salvar(Produto produto) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(produto);
            Estoque estoque = new Estoque(produto, 0);
            em.persist(estoque);
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("SALVAR", "Produto", "Produto salvo: " + produto.getNome()));
            return "Produto salvo com sucesso: " + produto.getNome();
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao salvar produto: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public String atualizar(Produto produto) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(produto);
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("ATUALIZAR", "Produto", "Produto atualizado: " + produto.getNome()));
            return "Produto atualizado com sucesso: " + produto.getNome();
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao atualizar produto: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public String excluir(String nome) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Produto produto = buscarPorNome(nome);
            if (produto == null) return "Nenhum produto encontrado com nome: " + nome;
            em.remove(em.merge(produto));
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("EXCLUIR", "Produto", "Produto excluído: " + nome));
            return "Produto excluído com sucesso.";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao excluir produto: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public Produto buscarPorNome(String nome) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Produto p WHERE p.nome = :nome", Produto.class)
                    .setParameter("nome", nome)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Produto> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Produto p", Produto.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}