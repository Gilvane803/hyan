/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package turma;

import escola.Escolas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author paulo
 */
public class TurmaDAO {
    
    EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Escolas-PU");
    
    
    public void inserir(Turma turma)
    {
        EntityManager em = fabricaEntidade.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(turma);
            em.getTransaction().commit();

        }
        catch (Exception e) 
        {
            if (em.getTransaction().isActive()) 
            {
                em.getTransaction().rollback();
            }
            JOptionPane.showMessageDialog(null,
                    "Erro ao cadastrar turma: " + e.getMessage());

        } 
        finally 
        {
            em.close();
        }
    }

    
    
    public List<Turma> listar()
            
     {
         EntityManager em = fabricaEntidade.createEntityManager();
         Persistence.createEntityManagerFactory("Escolas-PU");
         
         try 
         {
             return em.createQuery("SELECT e FROM Turma e", Turma.class).getResultList();
             
         } 
         finally 
         {
             em.close();
         }
     }
    
}
