
package com.mycompany.mavenproject3;

import java.util.LinkedHashMap;
import java.util.Map;

public class Mavenproject3 {

    public static void main(String[] args) {
        //1.	Crear un Diccionario con informacion personal
        
        Map<String, Object> informacionPersonal = new LinkedHashMap<>();
        
        informacionPersonal.put ("nombre","Jennifer Saltos");
        informacionPersonal.put("edad",27);
        informacionPersonal.put("ciudad","Quito");
        informacionPersonal.put("profesion","tnlga. Ambiental");
        //2.	Acceder y Modificar Valores ( ciudad nueva)
        
        String ciudadNueva= (String)informacionPersonal.get("cuidad");
         System.out.println("ciudadNueva"+ciudadNueva);
        informacionPersonal.put("ciudad","Cuenca");
        
      //3. verificar existencia de clave
       if (!informacionPersonal.containsKey("telefono")){
           informacionPersonal.put("telefono", "099999999910");
           System.out.println("se agrego la clave telefono al diccionario.");
       }
        //4. eliminar clave "edad"
        informacionPersonal.remove("edad");
        System.out.println("clave edad eliminada");
        
        //imprimir 
        System.out.println("\nInformacion personal completa: " + informacionPersonal);
    }
}
