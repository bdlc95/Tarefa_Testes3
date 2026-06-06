package br.com.brunodelima.dao;

import br.com.brunodelima.infra.JPAUtil;
import br.com.brunodelima.infra.LogOperacao;
import br.com.brunodelima.model.NotaFiscal;
import jakarta.persistence.EntityManager;
import java.util.List;

public class NotaFiscalDaoImpl implements INotaFiscalDao {

    private final LogDao logDao = new LogDao();

    @Override
    public String salvar(NotaFiscal notaFiscal) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(notaFiscal);
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("SALVAR", "NotaFiscal", "Nota fiscal salva: " + notaFiscal.getNumero()));
            return "Nota fiscal salva com sucesso: " + notaFiscal.getNumero();
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao salvar nota fiscal: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public String excluir(String numero) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            NotaFiscal nota = buscarPorNumero(numero);
            if (nota == null) return "Nenhuma nota encontrada com número: " + numero;
            em.remove(em.merge(nota));
            em.getTransaction().commit();
            logDao.salvar(new LogOperacao("EXCLUIR", "NotaFiscal", "Nota fiscal excluída: " + numero));
            return "Nota fiscal excluída com sucesso.";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Erro ao excluir nota fiscal: " + e.getMessage();
        } finally {
            em.close();
        }
    }

    @Override
    public NotaFiscal buscarPorNumero(String numero) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT n FROM NotaFiscal n WHERE n.numero = :numero", NotaFiscal.class)
                    .setParameter("numero", numero)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<NotaFiscal> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT n FROM NotaFiscal n", NotaFiscal.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}