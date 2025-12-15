// $ANTLR 3.5.2 src/WebPage.g 2025-12-15 10:50:21

package compiladorhtml;
import org.antlr.runtime.*;
import java.io.FileWriter;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class WebPageParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "IDENT", "NL", "SL_COMMENT", "STRING", 
		"WS", "':'", "';'", "'bdd'", "'campo'", "'crud'", "'css'", "'estilo'", 
		"'fin'", "'fintabla'", "'inicio'", "'linea'", "'menu'", "'opciones'", 
		"'pagina'", "'seccion'", "'simple'", "'tabla'", "'texto'", "'titulo'", 
		"'{'", "'}'"
	};
	public static final int EOF=-1;
	public static final int T__9=9;
	public static final int T__10=10;
	public static final int T__11=11;
	public static final int T__12=12;
	public static final int T__13=13;
	public static final int T__14=14;
	public static final int T__15=15;
	public static final int T__16=16;
	public static final int T__17=17;
	public static final int T__18=18;
	public static final int T__19=19;
	public static final int T__20=20;
	public static final int T__21=21;
	public static final int T__22=22;
	public static final int T__23=23;
	public static final int T__24=24;
	public static final int T__25=25;
	public static final int T__26=26;
	public static final int T__27=27;
	public static final int T__28=28;
	public static final int T__29=29;
	public static final int IDENT=4;
	public static final int NL=5;
	public static final int SL_COMMENT=6;
	public static final int STRING=7;
	public static final int WS=8;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public WebPageParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public WebPageParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return WebPageParser.tokenNames; }
	@Override public String getGrammarFileName() { return "src/WebPage.g"; }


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
	    generateCreate(def);
	    generateRead(def);
	    generateUpdate(def);
	    generateDelete(def);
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

	    fw.write("$"+"sql = \"UPDATE " + crudTable + " SET ");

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



	// $ANTLR start "page"
	// src/WebPage.g:317:1: page : 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF ;
	public final void page() throws RecognitionException {
		try {
			// src/WebPage.g:318:5: ( 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF )
			// src/WebPage.g:318:7: 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF
			{
			match(input,18,FOLLOW_18_in_page50); 
			match(input,22,FOLLOW_22_in_page52); 
			// src/WebPage.g:318:25: ( NL )?
			int alt1=2;
			int LA1_0 = input.LA(1);
			if ( (LA1_0==NL) ) {
				alt1=1;
			}
			switch (alt1) {
				case 1 :
					// src/WebPage.g:318:25: NL
					{
					match(input,NL,FOLLOW_NL_in_page54); 
					}
					break;

			}

			// src/WebPage.g:318:29: ( block )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= 13 && LA2_0 <= 14)||(LA2_0 >= 19 && LA2_0 <= 20)||LA2_0==23||(LA2_0 >= 26 && LA2_0 <= 27)) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// src/WebPage.g:318:29: block
					{
					pushFollow(FOLLOW_block_in_page57);
					block();
					state._fsp--;

					}
					break;

				default :
					break loop2;
				}
			}

			match(input,16,FOLLOW_16_in_page60); 
			match(input,22,FOLLOW_22_in_page62); 
			match(input,EOF,FOLLOW_EOF_in_page64); 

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

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "page"



	// $ANTLR start "block"
	// src/WebPage.g:340:1: block : ( linea_simple | titulo | menu | seccion | texto | crud_block | estilos );
	public final void block() throws RecognitionException {
		try {
			// src/WebPage.g:341:5: ( linea_simple | titulo | menu | seccion | texto | crud_block | estilos )
			int alt3=7;
			switch ( input.LA(1) ) {
			case 19:
				{
				alt3=1;
				}
				break;
			case 27:
				{
				alt3=2;
				}
				break;
			case 20:
				{
				alt3=3;
				}
				break;
			case 23:
				{
				alt3=4;
				}
				break;
			case 26:
				{
				alt3=5;
				}
				break;
			case 13:
				{
				alt3=6;
				}
				break;
			case 14:
				{
				alt3=7;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 3, 0, input);
				throw nvae;
			}
			switch (alt3) {
				case 1 :
					// src/WebPage.g:341:7: linea_simple
					{
					pushFollow(FOLLOW_linea_simple_in_block89);
					linea_simple();
					state._fsp--;

					}
					break;
				case 2 :
					// src/WebPage.g:342:7: titulo
					{
					pushFollow(FOLLOW_titulo_in_block97);
					titulo();
					state._fsp--;

					}
					break;
				case 3 :
					// src/WebPage.g:343:7: menu
					{
					pushFollow(FOLLOW_menu_in_block105);
					menu();
					state._fsp--;

					}
					break;
				case 4 :
					// src/WebPage.g:344:7: seccion
					{
					pushFollow(FOLLOW_seccion_in_block113);
					seccion();
					state._fsp--;

					}
					break;
				case 5 :
					// src/WebPage.g:345:7: texto
					{
					pushFollow(FOLLOW_texto_in_block121);
					texto();
					state._fsp--;

					}
					break;
				case 6 :
					// src/WebPage.g:346:7: crud_block
					{
					pushFollow(FOLLOW_crud_block_in_block129);
					crud_block();
					state._fsp--;

					}
					break;
				case 7 :
					// src/WebPage.g:347:7: estilos
					{
					pushFollow(FOLLOW_estilos_in_block137);
					estilos();
					state._fsp--;

					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "block"



	// $ANTLR start "linea_simple"
	// src/WebPage.g:354:1: linea_simple : 'linea' 'simple' ( NL )? ;
	public final void linea_simple() throws RecognitionException {
		try {
			// src/WebPage.g:355:5: ( 'linea' 'simple' ( NL )? )
			// src/WebPage.g:355:7: 'linea' 'simple' ( NL )?
			{
			match(input,19,FOLLOW_19_in_linea_simple157); 
			match(input,24,FOLLOW_24_in_linea_simple159); 
			// src/WebPage.g:355:24: ( NL )?
			int alt4=2;
			int LA4_0 = input.LA(1);
			if ( (LA4_0==NL) ) {
				alt4=1;
			}
			switch (alt4) {
				case 1 :
					// src/WebPage.g:355:24: NL
					{
					match(input,NL,FOLLOW_NL_in_linea_simple161); 
					}
					break;

			}


			         html.append("<hr/>\n");
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "linea_simple"


	public static class titulo_return extends ParserRuleReturnScope {
	};


	// $ANTLR start "titulo"
	// src/WebPage.g:362:1: titulo : 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )? ;
	public final WebPageParser.titulo_return titulo() throws RecognitionException {
		WebPageParser.titulo_return retval = new WebPageParser.titulo_return();
		retval.start = input.LT(1);

		Token s=null;
		Token st=null;

		try {
			// src/WebPage.g:363:5: ( 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )? )
			// src/WebPage.g:363:7: 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )?
			{
			match(input,27,FOLLOW_27_in_titulo188); 
			s=(Token)match(input,STRING,FOLLOW_STRING_in_titulo192); 
			// src/WebPage.g:363:25: ( 'estilo' st= STRING )?
			int alt5=2;
			int LA5_0 = input.LA(1);
			if ( (LA5_0==15) ) {
				alt5=1;
			}
			switch (alt5) {
				case 1 :
					// src/WebPage.g:363:27: 'estilo' st= STRING
					{
					match(input,15,FOLLOW_15_in_titulo196); 
					st=(Token)match(input,STRING,FOLLOW_STRING_in_titulo200); 
					}
					break;

			}

			// src/WebPage.g:363:49: ( NL )?
			int alt6=2;
			int LA6_0 = input.LA(1);
			if ( (LA6_0==NL) ) {
				alt6=1;
			}
			switch (alt6) {
				case 1 :
					// src/WebPage.g:363:49: NL
					{
					match(input,NL,FOLLOW_NL_in_titulo205); 
					}
					break;

			}


			         String content = strip(s.getText());
			         String styleAttr = "";
			         if (st != null) styleAttr = " style=\"" + strip(st.getText()) + "\"";
			         html.append("<h1" + styleAttr + ">" + escapeHtml(content) + "</h1>\n");
			      
			}

			retval.stop = input.LT(-1);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "titulo"



	// $ANTLR start "menu"
	// src/WebPage.g:372:1: menu : 'menu' 'opciones' ( NL )? ;
	public final void menu() throws RecognitionException {
		try {
			// src/WebPage.g:373:5: ( 'menu' 'opciones' ( NL )? )
			// src/WebPage.g:373:7: 'menu' 'opciones' ( NL )?
			{
			match(input,20,FOLLOW_20_in_menu231); 
			match(input,21,FOLLOW_21_in_menu233); 
			// src/WebPage.g:373:25: ( NL )?
			int alt7=2;
			int LA7_0 = input.LA(1);
			if ( (LA7_0==NL) ) {
				alt7=1;
			}
			switch (alt7) {
				case 1 :
					// src/WebPage.g:373:25: NL
					{
					match(input,NL,FOLLOW_NL_in_menu235); 
					}
					break;

			}


			         html.append("<nav><ul><li>Inicio</li><li>Productos</li><li>Contacto</li></ul></nav>\n");
			         // ejemplo css por defecto
			         css.append("nav ul { list-style:none; padding:6px; background:#f2f2f2; }\n");
			         css.append("nav li { display:inline; margin-right:10px; }\n");
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "menu"



	// $ANTLR start "seccion"
	// src/WebPage.g:388:1: seccion : 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )? ;
	public final void seccion() throws RecognitionException {
		Token IDENT1=null;
		String il =null;

		try {
			// src/WebPage.g:389:5: ( 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )? )
			// src/WebPage.g:389:7: 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )?
			{
			match(input,23,FOLLOW_23_in_seccion266); 
			IDENT1=(Token)match(input,IDENT,FOLLOW_IDENT_in_seccion268); 
			// src/WebPage.g:389:23: (il= imagenList )?
			int alt8=2;
			int LA8_0 = input.LA(1);
			if ( (LA8_0==IDENT) ) {
				int LA8_1 = input.LA(2);
				if ( ((LA8_1 >= IDENT && LA8_1 <= NL)||(LA8_1 >= 13 && LA8_1 <= 14)||LA8_1==16||(LA8_1 >= 19 && LA8_1 <= 20)||LA8_1==23||(LA8_1 >= 26 && LA8_1 <= 27)) ) {
					alt8=1;
				}
			}
			switch (alt8) {
				case 1 :
					// src/WebPage.g:389:24: il= imagenList
					{
					pushFollow(FOLLOW_imagenList_in_seccion273);
					il=imagenList();
					state._fsp--;

					}
					break;

			}

			// src/WebPage.g:389:40: ( atributo )*
			loop9:
			while (true) {
				int alt9=2;
				int LA9_0 = input.LA(1);
				if ( (LA9_0==IDENT) ) {
					alt9=1;
				}

				switch (alt9) {
				case 1 :
					// src/WebPage.g:389:41: atributo
					{
					pushFollow(FOLLOW_atributo_in_seccion278);
					atributo();
					state._fsp--;

					}
					break;

				default :
					break loop9;
				}
			}

			// src/WebPage.g:389:52: ( NL )?
			int alt10=2;
			int LA10_0 = input.LA(1);
			if ( (LA10_0==NL) ) {
				alt10=1;
			}
			switch (alt10) {
				case 1 :
					// src/WebPage.g:389:52: NL
					{
					match(input,NL,FOLLOW_NL_in_seccion282); 
					}
					break;

			}


			         String id = IDENT1.getText();
			         html.append("<section id=\"" + escapeHtml(id) + "\">\n");
			         if (il != null) {
			             html.append(il); // usamos la variable local "il"
			         }
			         html.append("</section>\n");
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "seccion"



	// $ANTLR start "imagenList"
	// src/WebPage.g:401:1: imagenList returns [String text] : first= IDENT (rest+= IDENT )* ;
	public final String imagenList() throws RecognitionException {
		String text = null;


		Token first=null;
		Token rest=null;
		List<Object> list_rest=null;

		try {
			// src/WebPage.g:403:5: (first= IDENT (rest+= IDENT )* )
			// src/WebPage.g:403:7: first= IDENT (rest+= IDENT )*
			{
			first=(Token)match(input,IDENT,FOLLOW_IDENT_in_imagenList319); 
			// src/WebPage.g:403:19: (rest+= IDENT )*
			loop11:
			while (true) {
				int alt11=2;
				int LA11_0 = input.LA(1);
				if ( (LA11_0==IDENT) ) {
					int LA11_1 = input.LA(2);
					if ( ((LA11_1 >= IDENT && LA11_1 <= NL)||(LA11_1 >= 13 && LA11_1 <= 14)||LA11_1==16||(LA11_1 >= 19 && LA11_1 <= 20)||LA11_1==23||(LA11_1 >= 26 && LA11_1 <= 27)) ) {
						alt11=1;
					}

				}

				switch (alt11) {
				case 1 :
					// src/WebPage.g:403:21: rest+= IDENT
					{
					rest=(Token)match(input,IDENT,FOLLOW_IDENT_in_imagenList325); 
					if (list_rest==null) list_rest=new ArrayList<Object>();
					list_rest.add(rest);
					}
					break;

				default :
					break loop11;
				}
			}


			          StringBuilder sb = new StringBuilder();
			          // primer ident
			          sb.append("<img src=\"" + escapeHtml(first.getText()) + "\" alt=\"" + escapeHtml(first.getText()) + "\"/>\n");
			          // resto (lista)
			          if (list_rest != null) {
			              for (int i=0;i<list_rest.size();i++) {
			                  org.antlr.runtime.Token t = (org.antlr.runtime.Token)list_rest.get(i);
			                  String name = t.getText();
			                  sb.append("<img src=\"" + escapeHtml(name) + "\" alt=\"" + escapeHtml(name) + "\"/>\n");
			              }
			          }
			          text = sb.toString();
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return text;
	}
	// $ANTLR end "imagenList"



	// $ANTLR start "atributo"
	// src/WebPage.g:421:1: atributo : key= IDENT ':' val= STRING ( NL )? ;
	public final void atributo() throws RecognitionException {
		Token key=null;
		Token val=null;

		try {
			// src/WebPage.g:422:5: (key= IDENT ':' val= STRING ( NL )? )
			// src/WebPage.g:422:7: key= IDENT ':' val= STRING ( NL )?
			{
			key=(Token)match(input,IDENT,FOLLOW_IDENT_in_atributo357); 
			match(input,9,FOLLOW_9_in_atributo359); 
			val=(Token)match(input,STRING,FOLLOW_STRING_in_atributo363); 
			// src/WebPage.g:422:32: ( NL )?
			int alt12=2;
			int LA12_0 = input.LA(1);
			if ( (LA12_0==NL) ) {
				alt12=1;
			}
			switch (alt12) {
				case 1 :
					// src/WebPage.g:422:32: NL
					{
					match(input,NL,FOLLOW_NL_in_atributo365); 
					}
					break;

			}


			         html.append("<p><strong>" + escapeHtml(key.getText()) + ":</strong> " + escapeHtml(strip(val.getText())) + "</p>\n");
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "atributo"


	public static class texto_return extends ParserRuleReturnScope {
	};


	// $ANTLR start "texto"
	// src/WebPage.g:428:1: texto : 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )? ;
	public final WebPageParser.texto_return texto() throws RecognitionException {
		WebPageParser.texto_return retval = new WebPageParser.texto_return();
		retval.start = input.LT(1);

		Token s=null;
		Token st=null;

		try {
			// src/WebPage.g:429:5: ( 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )? )
			// src/WebPage.g:429:7: 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )?
			{
			match(input,26,FOLLOW_26_in_texto391); 
			s=(Token)match(input,STRING,FOLLOW_STRING_in_texto395); 
			// src/WebPage.g:429:24: ( 'estilo' st= STRING )?
			int alt13=2;
			int LA13_0 = input.LA(1);
			if ( (LA13_0==15) ) {
				alt13=1;
			}
			switch (alt13) {
				case 1 :
					// src/WebPage.g:429:26: 'estilo' st= STRING
					{
					match(input,15,FOLLOW_15_in_texto399); 
					st=(Token)match(input,STRING,FOLLOW_STRING_in_texto403); 
					}
					break;

			}

			// src/WebPage.g:429:48: ( NL )?
			int alt14=2;
			int LA14_0 = input.LA(1);
			if ( (LA14_0==NL) ) {
				alt14=1;
			}
			switch (alt14) {
				case 1 :
					// src/WebPage.g:429:48: NL
					{
					match(input,NL,FOLLOW_NL_in_texto408); 
					}
					break;

			}


			         String content = strip(s.getText());
			         String styleAttr = "";
			         if (st != null) styleAttr = " style=\"" + strip(st.getText()) + "\"";
			         html.append("<p" + styleAttr + ">" + escapeHtml(content) + "</p>\n");
			      
			}

			retval.stop = input.LT(-1);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "texto"



	// $ANTLR start "crud_block"
	// src/WebPage.g:442:1: crud_block : 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? ( tabla_def )+ 'crud' 'fin' ( NL )? ;
	public final void crud_block() throws RecognitionException {
		Token db=null;

		try {
			// src/WebPage.g:443:5: ( 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? ( tabla_def )+ 'crud' 'fin' ( NL )? )
			// src/WebPage.g:443:7: 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? ( tabla_def )+ 'crud' 'fin' ( NL )?
			{
			match(input,13,FOLLOW_13_in_crud_block437); 
			match(input,18,FOLLOW_18_in_crud_block439); 
			// src/WebPage.g:443:23: ( NL )?
			int alt15=2;
			int LA15_0 = input.LA(1);
			if ( (LA15_0==NL) ) {
				alt15=1;
			}
			switch (alt15) {
				case 1 :
					// src/WebPage.g:443:23: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block441); 
					}
					break;

			}

			match(input,11,FOLLOW_11_in_crud_block452); 
			db=(Token)match(input,IDENT,FOLLOW_IDENT_in_crud_block456); 
			// src/WebPage.g:444:24: ( NL )?
			int alt16=2;
			int LA16_0 = input.LA(1);
			if ( (LA16_0==NL) ) {
				alt16=1;
			}
			switch (alt16) {
				case 1 :
					// src/WebPage.g:444:24: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block458); 
					}
					break;

			}


			          currentCrudDB = db.getText();
			        
			// src/WebPage.g:448:13: ( tabla_def )+
			int cnt17=0;
			loop17:
			while (true) {
				int alt17=2;
				int LA17_0 = input.LA(1);
				if ( (LA17_0==25) ) {
					alt17=1;
				}

				switch (alt17) {
				case 1 :
					// src/WebPage.g:448:15: tabla_def
					{
					pushFollow(FOLLOW_tabla_def_in_crud_block485);
					tabla_def();
					state._fsp--;

					}
					break;

				default :
					if ( cnt17 >= 1 ) break loop17;
					EarlyExitException eee = new EarlyExitException(17, input);
					throw eee;
				}
				cnt17++;
			}

			match(input,13,FOLLOW_13_in_crud_block496); 
			match(input,16,FOLLOW_16_in_crud_block498); 
			// src/WebPage.g:449:20: ( NL )?
			int alt18=2;
			int LA18_0 = input.LA(1);
			if ( (LA18_0==NL) ) {
				alt18=1;
			}
			switch (alt18) {
				case 1 :
					// src/WebPage.g:449:20: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block500); 
					}
					break;

			}



			          
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "crud_block"



	// $ANTLR start "campo"
	// src/WebPage.g:459:1: campo : 'campo' name= IDENT ( NL )? ;
	public final void campo() throws RecognitionException {
		Token name=null;

		try {
			// src/WebPage.g:460:5: ( 'campo' name= IDENT ( NL )? )
			// src/WebPage.g:460:7: 'campo' name= IDENT ( NL )?
			{
			match(input,12,FOLLOW_12_in_campo529); 
			name=(Token)match(input,IDENT,FOLLOW_IDENT_in_campo533); 
			// src/WebPage.g:460:26: ( NL )?
			int alt19=2;
			int LA19_0 = input.LA(1);
			if ( (LA19_0==NL) ) {
				alt19=1;
			}
			switch (alt19) {
				case 1 :
					// src/WebPage.g:460:26: NL
					{
					match(input,NL,FOLLOW_NL_in_campo535); 
					}
					break;

			}


			         crudFields.add(name.getText());
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "campo"



	// $ANTLR start "tabla_def"
	// src/WebPage.g:466:1: tabla_def : 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )? ;
	public final void tabla_def() throws RecognitionException {
		Token tab=null;

		try {
			// src/WebPage.g:467:5: ( 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )? )
			// src/WebPage.g:467:7: 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )?
			{
			match(input,25,FOLLOW_25_in_tabla_def561); 
			tab=(Token)match(input,IDENT,FOLLOW_IDENT_in_tabla_def565); 
			// src/WebPage.g:467:25: ( NL )?
			int alt20=2;
			int LA20_0 = input.LA(1);
			if ( (LA20_0==NL) ) {
				alt20=1;
			}
			switch (alt20) {
				case 1 :
					// src/WebPage.g:467:25: NL
					{
					match(input,NL,FOLLOW_NL_in_tabla_def567); 
					}
					break;

			}

			// src/WebPage.g:468:9: ( campo )+
			int cnt21=0;
			loop21:
			while (true) {
				int alt21=2;
				int LA21_0 = input.LA(1);
				if ( (LA21_0==12) ) {
					alt21=1;
				}

				switch (alt21) {
				case 1 :
					// src/WebPage.g:468:10: campo
					{
					pushFollow(FOLLOW_campo_in_tabla_def579);
					campo();
					state._fsp--;

					}
					break;

				default :
					if ( cnt21 >= 1 ) break loop21;
					EarlyExitException eee = new EarlyExitException(21, input);
					throw eee;
				}
				cnt21++;
			}

			match(input,17,FOLLOW_17_in_tabla_def589); 
			// src/WebPage.g:469:18: ( NL )?
			int alt22=2;
			int LA22_0 = input.LA(1);
			if ( (LA22_0==NL) ) {
				alt22=1;
			}
			switch (alt22) {
				case 1 :
					// src/WebPage.g:469:18: NL
					{
					match(input,NL,FOLLOW_NL_in_tabla_def591); 
					}
					break;

			}


			          CrudDef def = new CrudDef();
			          def.database = currentCrudDB;
			          def.table = tab.getText();
			          def.fields.addAll(crudFields);

			          crudDefs.add(def);
			          crudFields.clear();
			          
			          html.append("<section class=\"crud\">\n");
			          html.append("<h2>Tabla: " + escapeHtml(def.table) + "</h2>\n");
			          html.append("<iframe src=\"read_" + def.table + ".php\" ");
			          html.append("style=\"width:600px; height:300px; border:none;\"></iframe>\n");
			          html.append("</section>\n");

			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "tabla_def"



	// $ANTLR start "estilos"
	// src/WebPage.g:492:1: estilos : 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )? ;
	public final void estilos() throws RecognitionException {
		try {
			// src/WebPage.g:493:5: ( 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )? )
			// src/WebPage.g:493:7: 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )?
			{
			match(input,14,FOLLOW_14_in_estilos620); 
			match(input,18,FOLLOW_18_in_estilos622); 
			// src/WebPage.g:493:22: ( NL )?
			int alt23=2;
			int LA23_0 = input.LA(1);
			if ( (LA23_0==NL) ) {
				alt23=1;
			}
			switch (alt23) {
				case 1 :
					// src/WebPage.g:493:22: NL
					{
					match(input,NL,FOLLOW_NL_in_estilos624); 
					}
					break;

			}

			// src/WebPage.g:493:26: ( regla )+
			int cnt24=0;
			loop24:
			while (true) {
				int alt24=2;
				int LA24_0 = input.LA(1);
				if ( (LA24_0==IDENT) ) {
					alt24=1;
				}

				switch (alt24) {
				case 1 :
					// src/WebPage.g:493:26: regla
					{
					pushFollow(FOLLOW_regla_in_estilos627);
					regla();
					state._fsp--;

					}
					break;

				default :
					if ( cnt24 >= 1 ) break loop24;
					EarlyExitException eee = new EarlyExitException(24, input);
					throw eee;
				}
				cnt24++;
			}

			match(input,14,FOLLOW_14_in_estilos630); 
			match(input,16,FOLLOW_16_in_estilos632); 
			// src/WebPage.g:493:45: ( NL )?
			int alt25=2;
			int LA25_0 = input.LA(1);
			if ( (LA25_0==NL) ) {
				alt25=1;
			}
			switch (alt25) {
				case 1 :
					// src/WebPage.g:493:45: NL
					{
					match(input,NL,FOLLOW_NL_in_estilos634); 
					}
					break;

			}


			         // link al css si no está ya agregado
			         if (html.indexOf("<link rel=\"stylesheet\"") == -1) {
			             html.insert(0, "<link rel=\"stylesheet\" href=\"styles.css\">\n");
			         }
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "estilos"



	// $ANTLR start "regla"
	// src/WebPage.g:503:1: regla : selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )? ;
	public final void regla() throws RecognitionException {
		Token selector=null;
		String p1 =null;

		try {
			// src/WebPage.g:504:5: (selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )? )
			// src/WebPage.g:504:7: selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )?
			{
			selector=(Token)match(input,IDENT,FOLLOW_IDENT_in_regla663); 
			match(input,28,FOLLOW_28_in_regla665); 
			// src/WebPage.g:504:26: ( NL )?
			int alt26=2;
			int LA26_0 = input.LA(1);
			if ( (LA26_0==NL) ) {
				alt26=1;
			}
			switch (alt26) {
				case 1 :
					// src/WebPage.g:504:26: NL
					{
					match(input,NL,FOLLOW_NL_in_regla667); 
					}
					break;

			}

			//if this does not work i don't know how to fix this | ayuda
			            java.util.List<String> props = new java.util.ArrayList<String>();
			        
			// src/WebPage.g:508:9: (p1= propiedad )*
			loop27:
			while (true) {
				int alt27=2;
				int LA27_0 = input.LA(1);
				if ( (LA27_0==IDENT) ) {
					alt27=1;
				}

				switch (alt27) {
				case 1 :
					// src/WebPage.g:508:10: p1= propiedad
					{
					pushFollow(FOLLOW_propiedad_in_regla691);
					p1=propiedad();
					state._fsp--;

					 props.add(p1); 
					}
					break;

				default :
					break loop27;
				}
			}

			match(input,29,FOLLOW_29_in_regla703); 
			// src/WebPage.g:509:11: ( NL )?
			int alt28=2;
			int LA28_0 = input.LA(1);
			if ( (LA28_0==NL) ) {
				alt28=1;
			}
			switch (alt28) {
				case 1 :
					// src/WebPage.g:509:11: NL
					{
					match(input,NL,FOLLOW_NL_in_regla705); 
					}
					break;

			}


			         css.append(selector.getText() + " {\n");
			         for (String line : props) {
			             css.append(line);
			         }
			         css.append("}\n");
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "regla"



	// $ANTLR start "propiedad"
	// src/WebPage.g:522:1: propiedad returns [String line] : pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )? ;
	public final String propiedad() throws RecognitionException {
		String line = null;


		Token pname=null;
		Token pval=null;

		try {
			// src/WebPage.g:524:5: (pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )? )
			// src/WebPage.g:524:7: pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )?
			{
			pname=(Token)match(input,IDENT,FOLLOW_IDENT_in_propiedad745); 
			match(input,9,FOLLOW_9_in_propiedad747); 
			pval=input.LT(1);
			if ( input.LA(1)==IDENT||input.LA(1)==STRING ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			match(input,10,FOLLOW_10_in_propiedad757); 
			// src/WebPage.g:524:47: ( NL )?
			int alt29=2;
			int LA29_0 = input.LA(1);
			if ( (LA29_0==NL) ) {
				alt29=1;
			}
			switch (alt29) {
				case 1 :
					// src/WebPage.g:524:47: NL
					{
					match(input,NL,FOLLOW_NL_in_propiedad759); 
					}
					break;

			}


			         String v = pval.getText();
			         v = strip(v);
			         line = "  " + pname.getText() + ": " + v + ";\n";
			      
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return line;
	}
	// $ANTLR end "propiedad"

	// Delegated rules



	public static final BitSet FOLLOW_18_in_page50 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_22_in_page52 = new BitSet(new long[]{0x000000000C996020L});
	public static final BitSet FOLLOW_NL_in_page54 = new BitSet(new long[]{0x000000000C996000L});
	public static final BitSet FOLLOW_block_in_page57 = new BitSet(new long[]{0x000000000C996000L});
	public static final BitSet FOLLOW_16_in_page60 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_22_in_page62 = new BitSet(new long[]{0x0000000000000000L});
	public static final BitSet FOLLOW_EOF_in_page64 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_linea_simple_in_block89 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_titulo_in_block97 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_menu_in_block105 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_seccion_in_block113 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_texto_in_block121 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_crud_block_in_block129 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_estilos_in_block137 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_19_in_linea_simple157 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_24_in_linea_simple159 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_linea_simple161 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_27_in_titulo188 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_titulo192 = new BitSet(new long[]{0x0000000000008022L});
	public static final BitSet FOLLOW_15_in_titulo196 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_titulo200 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_titulo205 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_20_in_menu231 = new BitSet(new long[]{0x0000000000200000L});
	public static final BitSet FOLLOW_21_in_menu233 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_menu235 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_23_in_seccion266 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_seccion268 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_imagenList_in_seccion273 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_atributo_in_seccion278 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_NL_in_seccion282 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_imagenList319 = new BitSet(new long[]{0x0000000000000012L});
	public static final BitSet FOLLOW_IDENT_in_imagenList325 = new BitSet(new long[]{0x0000000000000012L});
	public static final BitSet FOLLOW_IDENT_in_atributo357 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_9_in_atributo359 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_atributo363 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_atributo365 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_26_in_texto391 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_texto395 = new BitSet(new long[]{0x0000000000008022L});
	public static final BitSet FOLLOW_15_in_texto399 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_texto403 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_texto408 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_13_in_crud_block437 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_crud_block439 = new BitSet(new long[]{0x0000000000000820L});
	public static final BitSet FOLLOW_NL_in_crud_block441 = new BitSet(new long[]{0x0000000000000800L});
	public static final BitSet FOLLOW_11_in_crud_block452 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_crud_block456 = new BitSet(new long[]{0x0000000002000020L});
	public static final BitSet FOLLOW_NL_in_crud_block458 = new BitSet(new long[]{0x0000000002000000L});
	public static final BitSet FOLLOW_tabla_def_in_crud_block485 = new BitSet(new long[]{0x0000000002002000L});
	public static final BitSet FOLLOW_13_in_crud_block496 = new BitSet(new long[]{0x0000000000010000L});
	public static final BitSet FOLLOW_16_in_crud_block498 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_crud_block500 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_12_in_campo529 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_campo533 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_campo535 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_25_in_tabla_def561 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_tabla_def565 = new BitSet(new long[]{0x0000000000001020L});
	public static final BitSet FOLLOW_NL_in_tabla_def567 = new BitSet(new long[]{0x0000000000001000L});
	public static final BitSet FOLLOW_campo_in_tabla_def579 = new BitSet(new long[]{0x0000000000021000L});
	public static final BitSet FOLLOW_17_in_tabla_def589 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_tabla_def591 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_14_in_estilos620 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_estilos622 = new BitSet(new long[]{0x0000000000000030L});
	public static final BitSet FOLLOW_NL_in_estilos624 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_regla_in_estilos627 = new BitSet(new long[]{0x0000000000004010L});
	public static final BitSet FOLLOW_14_in_estilos630 = new BitSet(new long[]{0x0000000000010000L});
	public static final BitSet FOLLOW_16_in_estilos632 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_estilos634 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_regla663 = new BitSet(new long[]{0x0000000010000000L});
	public static final BitSet FOLLOW_28_in_regla665 = new BitSet(new long[]{0x0000000020000030L});
	public static final BitSet FOLLOW_NL_in_regla667 = new BitSet(new long[]{0x0000000020000010L});
	public static final BitSet FOLLOW_propiedad_in_regla691 = new BitSet(new long[]{0x0000000020000010L});
	public static final BitSet FOLLOW_29_in_regla703 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_regla705 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_propiedad745 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_9_in_propiedad747 = new BitSet(new long[]{0x0000000000000090L});
	public static final BitSet FOLLOW_set_in_propiedad751 = new BitSet(new long[]{0x0000000000000400L});
	public static final BitSet FOLLOW_10_in_propiedad757 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_propiedad759 = new BitSet(new long[]{0x0000000000000002L});
}
