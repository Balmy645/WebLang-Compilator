
grammar WebPage;

options {
  language = Java;
}

@header {
package compiladorhtml;
import org.antlr.runtime.*;
import java.io.FileWriter;
}


/* -------------------------
   Parser members (Java)
   ------------------------- */
@parser::members {
    // Salidas
    public StringBuilder html = new StringBuilder();
    public StringBuilder css = new StringBuilder();

    // CRUD
    String currentCrudDB = null;
    public String crudDatabase = "";
    public String crudTable = "";
    public java.util.List<String> crudFields = new java.util.ArrayList<String>();

// ==============================
// GENERACIÓN SQL + PHP CRUD
// ==============================

static class CrudDef {
    String database;
    String table;
    List<String> fields = new ArrayList<>();
}

List<CrudDef> crudDefs = new ArrayList<>();

private void generateAllCRUD() {
    try {
        FileWriter sql = new FileWriter("schema.sql");

        String currentDB = null;

        for (CrudDef def : crudDefs) {

            if (!def.database.equals(currentDB)) {
                sql.write("CREATE DATABASE IF NOT EXISTS " + def.database + ";\n");
                sql.write("USE " + def.database + ";\n\n");
                currentDB = def.database;
            }

            sql.write("CREATE TABLE " + def.table + " (\n");
            sql.write("  id SERIAL PRIMARY KEY");

            for (String f : def.fields) {
                sql.write(",\n  " + f + " VARCHAR(255)");
            }

            sql.write("\n);\n\n");

            generateCrudPHP(def);
        }

        sql.close();

    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}

private void generateCrudPHP(CrudDef def) throws Exception {
        generateDBPHP(def);
    generateCreate(def);
    generateRead(def);
    generateUpdate(def);
    generateDelete(def);
}
private void generateDBPHP(CrudDef def) throws Exception {

java.io.FileWriter db = new java.io.FileWriter("db.php");
        db.write("<?php\n");
        db.write("$" + "host = \"localhost\";\n");
        db.write("$" + "db   = \"" + currentCrudDB + "\";\n");
        db.write("$" + "user = \"root\";\n");
        db.write("$" + "pass = \"\";\n");
        db.write("$" + "pdo = new PDO(\"mysql:host="+"$"+"host;dbname="+"$"+"db\", "+"$"+"user, "+"$"+"pass);\n");
        db.write("$" + "pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);\n");
        db.write("?>\n");
        db.close();

}

//No longer in use
private void generateSQLAndPHP() {
    try {
        // -------- SQL --------
        java.io.FileWriter sql = new java.io.FileWriter("schema.sql");

        sql.write("CREATE DATABASE IF NOT EXISTS " + crudDatabase + ";\n");
        sql.write("USE " + crudDatabase + ";\n\n");

        sql.write("CREATE TABLE " + crudTable + " (\n");
        sql.write("  id SERIAL PRIMARY KEY,\n");

        for (int i = 0; i < crudFields.size(); i++) {
            sql.write("  " + crudFields.get(i) + " VARCHAR(255)");
            if (i < crudFields.size() - 1) sql.write(",");
            sql.write("\n");
        }

        sql.write(");\n");
        sql.close();

        // -------- PHP DB --------
        java.io.FileWriter db = new java.io.FileWriter("db.php");
        db.write("<?php\n");
        db.write("$" + "host = \"localhost\";\n");
        db.write("$" + "db   = \"" + crudDatabase + "\";\n");
        db.write("$" + "user = \"root\";\n");
        db.write("$" + "pass = \"\";\n");
        db.write("$" + "pdo = new PDO(\"mysql:host="+"$"+"host;dbname="+"$"+"db\", "+"$"+"user, "+"$"+"pass);\n");
        db.write("$" + "pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);\n");
        db.write("?>\n");
        db.close();

        

        //Limpiar despues de generar
        crudFields.clear();


    } catch (Exception e) {
        System.err.println("Error generando CRUD PHP/SQL: " + e.getMessage());
    }
}
//-----------------------------------
//----------CREATE-------------------
//---+-------------------------------

private void generateCreate(CrudDef def) throws Exception {
    FileWriter fw = new FileWriter("create_" + def.table + ".php");

    fw.write("<?php\ninclude 'db.php';\n");

    for (String f : def.fields) {
        fw.write("$" + f + " = "+"$"+"_POST['" + f + "'];\n");
    }

    fw.write("\n"+"$"+"sql = \"INSERT INTO " + def.table + " (");
    fw.write(String.join(",", def.fields));
    fw.write(") VALUES (");

    for (int i = 0; i < def.fields.size(); i++) {
        fw.write("?");
        if (i < def.fields.size() - 1) fw.write(",");
    }
    fw.write(")\";\n");

    fw.write("$"+"stmt = "+"$"+"pdo->prepare("+"$"+"sql);\n");
    int idx = 1;
    for (String f : def.fields) {
        fw.write("$" + "stmt->bindValue(" + idx++ + ", $" + f + ");\n");

    }

    fw.write("$"+"stmt->execute();\n");
    fw.write("echo \"Registro insertado\";\n");
    fw.write("?>");
    fw.close();
}

//------------------------------------
//+-------------READ------------------
//------------------------------------

private void generateRead(CrudDef def) throws Exception {
    FileWriter fw = new FileWriter("read_" + def.table + ".php");

    fw.write("<?php\ninclude 'db.php';\n");
    fw.write("echo \"<table border='1'>\";\n");
    fw.write("echo \"<tr>\";\n");

    fw.write("echo \"<th>ID</th>\";\n");
    for (String f : def.fields) {
        fw.write("echo \"<th>" + f + "</th>\";\n");
    }

    fw.write("echo \"</tr>\";\n");

    fw.write("$"+"stmt = "+"$"+"pdo->query(\"SELECT * FROM " + def.table + "\");\n");
    fw.write("while ("+"$"+"row = "+"$"+"stmt->fetch(PDO::FETCH_ASSOC)) {\n");
    fw.write("  echo \"<tr>\";\n");
    fw.write("  echo \"<td>{"+"$"+"row['id']}</td>\";\n");

    for (String f : def.fields) {
        fw.write("  echo \"<td>{"+"$"+"row['" + f + "']}</td>\";\n");
    }

    fw.write("  echo \"</tr>\";\n");
    fw.write("}\n");

    fw.write("echo \"</table>\";\n");
    fw.write("?>");

    fw.close();
}




//------------------------------------------
//-----------UPDATE-------------------------
//------------------------------------------

private void generateUpdate(CrudDef def) throws Exception {
    FileWriter fw = new FileWriter("update_" + def.table + ".php");

    fw.write("<?php\ninclude 'db.php';\n");
    fw.write("$"+"id = "+"$"+"_POST['id'];\n");

    for (String f : def.fields) {
        fw.write("$" + f + " = $" + "_POST['" + f + "'];\n");

    }

    fw.write("$"+"sql = \"UPDATE " + def.table + " SET ");

    for (int i = 0; i < def.fields.size(); i++) {
        fw.write(def.fields.get(i) + "=?");
        if (i < def.fields.size() - 1) fw.write(", ");
    }

    fw.write(" WHERE id=?\";\n");
    fw.write("$"+"stmt = "+"$"+"pdo->prepare("+"$"+"sql);\n");

    int idx = 1;
    for (String f : def.fields) {
        fw.write("$" + "stmt->bindValue(" + idx++ + ", $" + f + ");\n");

    }

    fw.write("$"+"stmt->bindValue(" + idx + ", "+"$"+"id);\n");
    fw.write("$"+"stmt->execute();\n");
    fw.write("echo \"Actualizado\";\n?>");

    fw.close();
}

//-----------------------------------------------------------
//---------------DELETE-------------------------------------
//------------------------------------------------------------

private void generateDelete(CrudDef def) throws Exception {
    FileWriter fw = new FileWriter("delete_" + def.table + ".php");

    fw.write("<?php\ninclude 'db.php';\n");
    fw.write("$"+"id = "+"$"+"_GET['id'];\n");
    fw.write("$"+"stmt = "+"$"+"pdo->prepare(\"DELETE FROM " + def.table + " WHERE id=?\");\n");
    fw.write("$"+"stmt->execute(["+"$"+"id]);\n");
    fw.write("echo \"Eliminado\";\n?>");

    fw.close();
}


        public String getCrudJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"database\": \"" + (crudDatabase==null?"":crudDatabase) + "\",\n");
        sb.append("  \"table\": \"" + (crudTable==null?"":crudTable) + "\",\n");
        sb.append("  \"fields\": [");
        for (int i=0;i<crudFields.size();i++) {
            sb.append("\"" + crudFields.get(i) + "\"");
            if (i < crudFields.size()-1) sb.append(", ");
        }
        sb.append("]\n}");
        return sb.toString();
    }


    // Helpers
    private String strip(String s) {
        if (s == null) return "";
        s = s.trim();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) return s.substring(1, s.length()-1);
        return s;
    }
    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // Metodo final para escribir archivos (se puede llamar esto desde la regla page | no olvidar corregir cuando no hay css)
    private void writeFiles() {
        try {
            // output.html (si ya tiene css, link se agregó en la regla)
            java.io.FileWriter fw = new java.io.FileWriter("output.html");
            fw.write(html.toString());
            fw.close();

            // styles.css (si hay css)
            if (css.length() > 0) {
                java.io.FileWriter fw2 = new java.io.FileWriter("styles.css");
                fw2.write(css.toString());
                fw2.close();
            }

            // crud_spec.json simple
            java.io.FileWriter fw3 = new java.io.FileWriter("crud_spec.json");
            fw3.write("{\n");
            fw3.write("  \"database\": \"" + (crudDatabase==null?"":crudDatabase) + "\",\n");
            fw3.write("  \"table\": \"" + (crudTable==null?"":crudTable) + "\",\n");
            fw3.write("  \"fields\": [");
            for (int i=0;i<crudFields.size();i++) {
                fw3.write("\"" + crudFields.get(i) + "\"");
                if (i < crudFields.size()-1) fw3.write(", ");
            }
            fw3.write("]\n}\n");
            fw3.close();
        } catch(Exception e) {
            System.err.println("Error al escribir archivos: " + e.getMessage());
        }
    }
}

/* -------------------------
   Parser rules (lowercase)
   ------------------------- */

page
    : 'inicio' 'pagina' NL? block* 'fin' 'pagina' EOF
      {
          // Si hay estilos css y no se agregó el link aún, se añade al inicio del html
          if (css.length() > 0 && html.indexOf("<link rel=\"stylesheet\"") == -1) {
              html.insert(0, "<link rel=\"stylesheet\" href=\"styles.css\">\n");
          }
          // envolver con estructura HTML básica si el usuario no la agregó
          String body = html.toString();
          if (!body.trim().startsWith("<!doctype")) {
              String head = "<!doctype html>\n<html>\n<head>\n<meta charset=\"utf-8\">\n<title>Página generada</title>\n";
              if (css.length() > 0) head += "<link rel=\"stylesheet\" href=\"styles.css\">\n";
              head += "</head>\n<body>\n";
              String foot = "\n</body>\n</html>";
              html.insert(0, head);
              html.append(foot);
          }
          // escribe archivos finales
          generateAllCRUD();
          writeFiles();
      }
    ;

block
    : linea_simple
    | titulo
    | menu
    | seccion
    | texto
    | crud_block
    | estilos
    ;

/* ---------------------------
   Elementos simples
   --------------------------- */

linea_simple
    : 'linea' 'simple' NL?
      {
         html.append("<hr/>\n");
      }
    ;

// titulo puede tener estilo inline opcional
titulo
    : 'titulo' s=STRING ( 'estilo' st=STRING )? NL?
      {
         String content = strip($s.getText());
         String styleAttr = "";
         if ($st != null) styleAttr = " style=\"" + strip($st.getText()) + "\"";
         html.append("<h1" + styleAttr + ">" + escapeHtml(content) + "</h1>\n");
      }
    ;

menu
    : 'menu' 'opciones' NL?
      {
         html.append("<nav><ul><li>Inicio</li><li>Productos</li><li>Contacto</li></ul></nav>\n");
         // ejemplo css por defecto
         css.append("nav ul { list-style:none; padding:6px; background:#f2f2f2; }\n");
         css.append("nav li { display:inline; margin-right:10px; }\n");
      }
    ;



/* ---------------------------
   Secciones e imágenes
   --------------------------- */

seccion
    : 'seccion' IDENT (il=imagenList)? (atributo)* NL?
      {
         String id = $IDENT.getText();
         html.append("<section id=\"" + escapeHtml(id) + "\">\n");
         if (il != null) {
             html.append(il); // usamos la variable local "il"
         }
         html.append("</section>\n");
      }
    ;

// imagenList devuelve un String con tags <img>
imagenList
    returns [String text]
    : first=IDENT ( rest+=IDENT )*
      {
          StringBuilder sb = new StringBuilder();
          // primer ident
          sb.append("<img src=\"" + escapeHtml($first.getText()) + "\" alt=\"" + escapeHtml($first.getText()) + "\"/>\n");
          // resto (lista)
          if ($rest != null) {
              for (int i=0;i<$rest.size();i++) {
                  org.antlr.runtime.Token t = (org.antlr.runtime.Token)$rest.get(i);
                  String name = t.getText();
                  sb.append("<img src=\"" + escapeHtml(name) + "\" alt=\"" + escapeHtml(name) + "\"/>\n");
              }
          }
          $text = sb.toString();
      }
    ;

/* atributo clave: "domicilio: "..."", agrega HTML dentro de sección */
atributo
    : key=IDENT ':' val=STRING NL?
      {
         html.append("<p><strong>" + escapeHtml($key.getText()) + ":</strong> " + escapeHtml(strip($val.getText())) + "</p>\n");
      }
    ;

texto
    : 'texto' s=STRING ( 'estilo' st=STRING )? NL?
      {
         String content = strip($s.getText());
         String styleAttr = "";
         if ($st != null) styleAttr = " style=\"" + strip($st.getText()) + "\"";
         html.append("<p" + styleAttr + ">" + escapeHtml(content) + "</p>\n");
      }
    ;

/* ---------------------------
   CRUD block
   --------------------------- */

crud_block
    : 'crud' 'inicio' NL?
        'bdd' db=IDENT NL?
        {
          currentCrudDB = $db.getText();
        }
            ( tabla_def )+
      'crud' 'fin' NL?
      {

          
      }
    ;

// versión alternativa para capturar campos: regla campo que agrega directamente a la lista
// sin repetir aquí
// Nota: ANTLR v3 permite acciones en el bucle, así que definimos 'campo' abajo y en el bloque se invoca la producción (se usa el + anterior)
campo
    : 'campo' name=IDENT NL?
      {
         crudFields.add($name.getText());
      }
    ;
//Se agregó table def para evitar error de generación de 1 php 
 tabla_def
    : 'tabla' tab=IDENT NL?
        (campo)+
      'fintabla' NL?
      {
          CrudDef def = new CrudDef();
          def.database = currentCrudDB;
          def.table = $tab.getText();
          def.fields.addAll(crudFields);

          crudDefs.add(def);
          crudFields.clear();
          
          html.append("<section class=\"crud\">\n");
          html.append("<h2>Tabla: " + escapeHtml(def.table) + "</h2>\n");
          html.append("<iframe src=\"read_" + def.table + ".php\" ");
          html.append("style=\"width:600px; height:300px; border:none;\"></iframe>\n");
          
                    // Formulario agregar
          html.append("<h3>Agregar registro</h3>\n");
            html.append("<form method=\"post\" action=\"create_" + escapeHtml(def.table) + ".php\" onsubmit=\"setTimeout(function(){ window.location.href='http://localhost/WebLang-Compilator/output.html'; }, 100);\">\n");
          for (String f : def.fields) {
              html.append("<label for=\"" + escapeHtml(f) + "\">" + escapeHtml(f) + ":</label>\n");
              html.append("<input type=\"text\" name=\"" + escapeHtml(f) + "\" id=\"" + escapeHtml(f) + "\" required />\n<br/>\n");
          }
          html.append("<button type=\"submit\">Agregar</button>\n");
          html.append("</form>\n");

          // Formulario eliminar
          html.append("<h3>Eliminar registro</h3>\n");
          html.append("<form method=\"get\" action=\"delete_" + escapeHtml(def.table) + ".php\">\n");
          html.append("<label for=\"id\">ID del registro:</label>\n");
          html.append("<input type=\"text\" name=\"id\" id=\"id\" required />\n<br/>\n");
          html.append("<button type=\"submit\">Eliminar</button>\n");
          html.append("</form>\n");

          // Formulario editar
          html.append("<h3>Editar registro</h3>\n");
          html.append("<form method=\"post\" action=\"update_" + escapeHtml(def.table) + ".php\">\n");
          html.append("<label for=\"id\">ID del registro:</label>\n");
          html.append("<input type=\"text\" name=\"id\" id=\"id\" required />\n<br/>\n");
          for (String f : def.fields) {
              html.append("<label for=\"" + escapeHtml(f) + "\">" + escapeHtml(f) + ":</label>\n");
              html.append("<input type=\"text\" name=\"" + escapeHtml(f) + "\" id=\"" + escapeHtml(f) + "\" />\n<br/>\n");
          }
          html.append("<button type=\"submit\">Actualizar</button>\n");
          html.append("</form>\n");

          html.append("</section>\n");

          // Limpiar lista de campos después de generar
          crudFields.clear();
      };

/* ---------------------------
   Bloque CSS
   --------------------------- */

estilos
    : 'css' 'inicio' NL? regla+ 'css' 'fin' NL?
      {
         // link al css si no está ya agregado
         if (html.indexOf("<link rel=\"stylesheet\"") == -1) {
             html.insert(0, "<link rel=\"stylesheet\" href=\"styles.css\">\n");
         }
      }
    ;

// regla: selector { propiedades } | No funciona de forma correcta devuelve el css sin anidar al respectivo padre, corregir.
regla
    : selector=IDENT '{' NL?
        {//if this does not work i don't know how to fix this | ayuda
            java.util.List<String> props = new java.util.ArrayList<String>();
        }
        (p1=propiedad { props.add($p1.line); })*
      '}' NL?
      {
         css.append($selector.getText() + " {\n");
         for (String line : props) {
             css.append(line);
         }
         css.append("}\n");
      }
    ;

 
// propiedad: nombre: valor;  (devuelve la línea, no escribe en css)

propiedad
    returns [String line]
    : pname=IDENT ':' pval=(IDENT|STRING) ';' NL?
      {
         String v = $pval.getText();
         v = strip(v);
         $line = "  " + $pname.getText() + ": " + v + ";\n";
      }
    ;



/* ---------------------------
   Lexer rules (mayúsculas)
   --------------------------- */

STRING
    : '"' (~'"')* '"'
    ;

IDENT
    : ('a'..'z'|'A'..'Z'|'0'..'9'|'_'|'-'|'.')+
    ;

NL
    : ('\r'? '\n')+ { $channel = HIDDEN; }
    ;

WS
    : (' '|'\t')+ { $channel = HIDDEN; }
    ;

// ignora comentarios de línea
SL_COMMENT
    : '//' ~('\n'|'\r')* { $channel = HIDDEN; }
    ;