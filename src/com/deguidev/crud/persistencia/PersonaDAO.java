
package com.deguidev.crud.persistencia;

import com.deguidev.crud.db.ConexionOracle;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;

public class PersonaDAO {
    
    private Connection connection;
    
    public PersonaDAO(){
        this.connection=ConexionOracle.getConnection();
    }
    
    public String insertarPersona(){
        String comandoSql = """
                            INSERT INTO PERSONA(
                            ID_PERSONA,
                            NOMBRES,
                            APELLIDOS,
                            FECHA_NACIMIENTO,
                            DIRECCION,
                            NUMERO_DOCUMENTO
                            ) VALUES (
                            seq_persona.NEXTVAL,?,?,?,?,?
                            )
                            """;
        try(PreparedStatement ps = connection.prepareStatement(comandoSql)){
            ps.setString(1, "Raul Frank");
            ps.setString(2, "Lipa Choque");
            ps.setString(3, "12-12-2025");
            ps.setString(4, "Jiron sin Dirección");
            ps.setInt(5, 12345673);
            //ejecutar
            ps.execute();
            connection.commit();
            return "Persona Creada con Éxito";
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (Exception ex) {
            }
            return "Persona no Creada: " + e.getMessage();
        }
    }
    
    
    
    
    
}
