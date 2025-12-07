/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author paulo
 */
public class Conexao {
    
     public Connection getconexao()
    {
        try
            {
              // URL do banco de dados: nome do banco é "atividade2"
            Connection conn= DriverManager.getConnection( "jdbc:mysql://localhost:3306/pgformaturas",
                   "root",//usuario do mysql
                   "Hyan4549"//senha do mysql
                   );
                   return conn;
            } 
        catch (Exception ex)
            {
           // Exibe mensagem de erro caso não consiga conectar
                System.out.println("Erro ao conectar no banco de dados" + ex.getMessage());
                return null;
            }

    }
    
}
