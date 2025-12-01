package org.uv.tcswpractica03.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author kuri
 */
public class ConexionDB {

    private static ConexionDB cx = null;

    public static ConexionDB getInstance() {
        if (cx == null) {
            cx = new ConexionDB();
        }
        return cx;
    }

    private String url = "jdbc:postgresql://localhost:5432/empleados2";
    private String usr = "postgres";
    private String pwd = "jkuri11";

    private Connection con = null;

    public ConexionDB() {
        try {
            con = DriverManager.getConnection(url, usr, pwd);
            Logger.getLogger(ConexionDB.class.getName()).log(Level.INFO, "Se concecto..");

        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ResultSet select(String sql) {
        Statement st = null;
        try {
            st = con.createStatement();
            return st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
//        finally {
//            try {
//                if (st != null) {
//                    st.close();
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
//        finally {
//            try {
//                if (st != null) {
//                    st.close();
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
    }

    public boolean execute(String sql) {
        Statement st = null;
        try {
            st = con.createStatement();
            st.execute(sql);
            return true;

        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class
                    .getName()).log(Level.SEVERE, null, ex);
            return false;
        } 
//        finally {
//            try {
//                if (st != null) {
//                    st.close();
//
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(ConexionDB.class
//                        .getName()).log(Level.SEVERE, null, ex);
//            }
//        } 
//        finally {
//            try {
//                if (st != null) {
//                    st.close();
//
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(ConexionDB.class
//                        .getName()).log(Level.SEVERE, null, ex);
//            }
//        }
    }
    
    public boolean execute(TransactionDB t){
        return t.execute(con);
    }
}
