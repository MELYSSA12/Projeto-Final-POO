package DAO;


import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConectarBanco {
    static final private String URL = "jdbc:mysql://localhost:3306/seu_db";
    static final private String USUARIO = "root";
    static final private String SENHA = "senhaDoBanco";
    static private Connection conexao;


    public static Connection conectar(){
        boolean result = true;
        try{
            conexao = (Connection) DriverManager.getConnection(URL,USUARIO,SENHA);
            JOptionPane.showMessageDialog(null, "Conectado com sucesso!");
        }
        catch (SQLException ex){
            JOptionPane.showMessageDialog(null, "Erro ao conectar no banco de dados!"+ex.getMessage());
            result = false;
        }
        return (Connection) conexao;
    }
}
