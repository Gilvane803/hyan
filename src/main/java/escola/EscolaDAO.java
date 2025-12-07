/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escola;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author paulo
 */
public class EscolaDAO {
    
            EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Escolas-PU");
           
    
     public void inserir(Escolas escola)
        {
             EntityManager em = fabricaEntidade.createEntityManager();
          try
              {
                 em.getTransaction().begin();
                 em.persist(escola);
                 em.getTransaction().commit();
              }
        catch (Exception e)
              {
                if (em.getTransaction().isActive()) 
                {
                em.getTransaction().rollback();
                }
                  JOptionPane.showMessageDialog(null,"Erro ao cadastrar escola:" + e.getMessage());
              }
        }
     
     public List<Escolas> listar()
     {
         EntityManager em = fabricaEntidade.createEntityManager();
         
         try 
         {
             return em.createQuery("SELECT e FROM Escolas e").getResultList();
             
         } 
         finally 
         {
             em.close();
         }
     }
     
     public void excluir(int id)
      {
        EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Escolas-PU");
        EntityManager manager = fabricaEntidade.createEntityManager();
        
          try
            {
              
                Escolas f = manager.find(Escolas.class, id);
              if( f != null)
                {
                  manager.getTransaction().begin();
                  manager.remove(f);
                  manager.getTransaction().commit();
                }
            }
          catch (Exception e)
            {
              manager.getTransaction().rollback();
              throw  e;
                      
            }
      }
     
     public Escolas atualizar(Escolas f)
      {
        EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Escolass-PU");
        EntityManager manager = fabricaEntidade.createEntityManager();
        
          try
            {
              manager.getTransaction().begin();
              manager.merge(f);
              manager.getTransaction().commit();
            
            } 
          catch (Exception e)
            {
              manager.getTransaction().rollback();
              throw e;
            }
         return null;
      }
     
     
    
}
