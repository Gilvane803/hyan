/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aluno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import javax.swing.JOptionPane;
import turma.Turma;

/**
 *
 * @author paulo
 */
public class AlunoDAO {
    
         EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Escolas-PU");
         
    
     public void inserir(Alunos aluno)
        {
            EntityManager em = fabricaEntidade.createEntityManager();
            try
              {
                 em.getTransaction().begin();
                 em.persist(aluno);
                 em.getTransaction().commit();
                 
                 JOptionPane.showMessageDialog(null, "Aluno inserido com sucesso!");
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
     
      public List<Alunos> listar()
            
     {
         EntityManager em = fabricaEntidade.createEntityManager();
         Persistence.createEntityManagerFactory("Escolas-PU");
         
         try 
         {
             return em.createQuery("SELECT e FROM Aluno e", Alunos.class).getResultList();
             
         } 
         finally 
         {
             em.close();
         }
     }
    

    
}
