package sn.isi.biblio;

import sn.isi.biblio.config.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection dbc = new DatabaseConnection();
        dbc.connect();
    }
}
