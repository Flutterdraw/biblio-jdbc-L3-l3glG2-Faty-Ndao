package sn.isi.biblio.config;

import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DatabaseConnection {
    //pour la connexion à la db
    private Connection cnx;
    //pour la préparation des requêtes
    private PreparedStatement pstm;
    //pour le résultat des requêtes de type select
    private ResultSet rs;
    //pour le résultat des requêtes de type insert into, updates, delete etc.
    private int ok;

    private void connect() {
        try {
            // Pour charger les éléments du fichier en propriété lisible pour la classe
            Properties pro = new Properties();
            pro.load(
                    getClass().getClassLoader().getResourceAsStream("db.properties")
            );
            // Pour appeler le driver et se connecter à notre Database
            Class.forName("org.postgresql.Driver");
            cnx = DriverManager.getConnection(
                    pro.getProperty("db.url"),
                    pro.getProperty("db.user"),
                    pro.getProperty("db.password")
            );
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors du chargement de db.properties ",e);
        }
    }

    public void initPrepar(String sql) {
        connect();
        try {
            pstm = cnx.prepareStatement(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return  pstm;
    }

    public int ExecuteUpdate() {
        try {
            ok = pstm.executeUpdate();
        }  catch (SQLException e) {
            e.printStackTrace();
        }
        return ok;
    }

    public ResultSet executeQuery(){
        try {
            rs = pstm.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public void closeConnection() {
        try {
            if (rs != null) {
                rs.close();
            } else if (pstm != null) {
                pstm.close();
            } else if (cnx != null) {
                cnx.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
