/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jasperproyect;

import java.awt.Desktop;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

/**
 *
 * @author yoeld
 */
public class PedidosAnio {

    public static Connection conexion = null;
    String baseDatos = "jdbc:mysql://localhost/fabrica";
    String driver = "com.mysql.jdbc.Driver";
    String usuario = "root";
    String clave = "";

    public PedidosAnio() {
        try {
            Class.forName(driver);
            conexion = DriverManager.getConnection(baseDatos, usuario, clave);

        } catch (ClassNotFoundException cnfe) {
            System.err.println("Fallo al cargar el JDBC");
            System.exit(1);
        } catch (SQLException sqle) {
            System.err.println("No se pudo conectar a BD");
            System.exit(1);
        } catch (Exception ex) {
            System.err.println("Imposible conectar");
            System.exit(1);
        }
    }
    //El método ejecutar recibe el parametro del informe

    public void ejecutar(String anio) {

        //Ruta del informe respecto del proyecto NetBeans
        try {
            String archivoJasper = "Informes/05PedidosCiudadParametro.jasper";
            //Cargamos los parametros del informe en una tabla Hash
            Map parametros = new HashMap();
            parametros.put("ParameterAnio", anio);
            //Generamos el informe en memoria
            JasperPrint print = JasperFillManager.fillReport(archivoJasper, parametros, conexion);
            //Exporta el informe a PDF
            JasperExportManager.exportReportToPdfFile(print, "Informes/05PedidosCiudadAniol.pdf");

            //Abre el archivo PDF generado
            File path = new File("Informes/05PedidosCiudadAniol.pdf");
            Desktop.getDesktop().open(path);

        } catch (Exception e) {
            System.err.println("Error en el método ejecutar");
            e.printStackTrace();
        }
    }
}
