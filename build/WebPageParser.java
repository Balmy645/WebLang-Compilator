// $ANTLR 3.5.2 src/WebPage.g 2025-12-14 09:28:15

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

	    fw.write("\n"+"$"+"sql = \"INSERT INTO " + crudTable + " (");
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
	    FileWriter fw = new FileWriter("create_" + def.table + ".php");

	    fw.write("<?php\ninclude 'db.php';\n");
	    fw.write("$"+"stmt = "+"$"+"pdo->query(\"SELECT * FROM " + def.table + "\");\n");
	    fw.write("while ("+"$"+"row = "+"$"+"stmt->fetch()) {\n");
	    fw.write("  print_r("+"$"+"row);\n");
	    fw.write("}\n?>");

	    fw.close();
	}

	//------------------------------------------
	//-----------UPDATE-------------------------
	//------------------------------------------

	private void generateUpdate(CrudDef def) throws Exception {
	    FileWriter fw = new FileWriter("create_" + def.table + ".php");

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
	    FileWriter fw = new FileWriter("create_" + def.table + ".php");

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
	// src/WebPage.g:295:1: page : 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF ;
	public final void page() throws RecognitionException {
		try {
			// src/WebPage.g:296:5: ( 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF )
			// src/WebPage.g:296:7: 'inicio' 'pagina' ( NL )? ( block )* 'fin' 'pagina' EOF
			{
			match(input,18,FOLLOW_18_in_page50); 
			match(input,22,FOLLOW_22_in_page52); 
			// src/WebPage.g:296:25: ( NL )?
			int alt1=2;
			int LA1_0 = input.LA(1);
			if ( (LA1_0==NL) ) {
				alt1=1;
			}
			switch (alt1) {
				case 1 :
					// src/WebPage.g:296:25: NL
					{
					match(input,NL,FOLLOW_NL_in_page54); 
					}
					break;

			}

			// src/WebPage.g:296:29: ( block )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= 13 && LA2_0 <= 14)||(LA2_0 >= 19 && LA2_0 <= 20)||LA2_0==23||(LA2_0 >= 26 && LA2_0 <= 27)) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// src/WebPage.g:296:29: block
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
	// src/WebPage.g:318:1: block : ( linea_simple | titulo | menu | seccion | texto | crud_block | estilos );
	public final void block() throws RecognitionException {
		try {
			// src/WebPage.g:319:5: ( linea_simple | titulo | menu | seccion | texto | crud_block | estilos )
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
					// src/WebPage.g:319:7: linea_simple
					{
					pushFollow(FOLLOW_linea_simple_in_block89);
					linea_simple();
					state._fsp--;

					}
					break;
				case 2 :
					// src/WebPage.g:320:7: titulo
					{
					pushFollow(FOLLOW_titulo_in_block97);
					titulo();
					state._fsp--;

					}
					break;
				case 3 :
					// src/WebPage.g:321:7: menu
					{
					pushFollow(FOLLOW_menu_in_block105);
					menu();
					state._fsp--;

					}
					break;
				case 4 :
					// src/WebPage.g:322:7: seccion
					{
					pushFollow(FOLLOW_seccion_in_block113);
					seccion();
					state._fsp--;

					}
					break;
				case 5 :
					// src/WebPage.g:323:7: texto
					{
					pushFollow(FOLLOW_texto_in_block121);
					texto();
					state._fsp--;

					}
					break;
				case 6 :
					// src/WebPage.g:324:7: crud_block
					{
					pushFollow(FOLLOW_crud_block_in_block129);
					crud_block();
					state._fsp--;


					    
					}
					break;
				case 7 :
					// src/WebPage.g:326:7: estilos
					{
					pushFollow(FOLLOW_estilos_in_block139);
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
	// src/WebPage.g:333:1: linea_simple : 'linea' 'simple' ( NL )? ;
	public final void linea_simple() throws RecognitionException {
		try {
			// src/WebPage.g:334:5: ( 'linea' 'simple' ( NL )? )
			// src/WebPage.g:334:7: 'linea' 'simple' ( NL )?
			{
			match(input,19,FOLLOW_19_in_linea_simple159); 
			match(input,24,FOLLOW_24_in_linea_simple161); 
			// src/WebPage.g:334:24: ( NL )?
			int alt4=2;
			int LA4_0 = input.LA(1);
			if ( (LA4_0==NL) ) {
				alt4=1;
			}
			switch (alt4) {
				case 1 :
					// src/WebPage.g:334:24: NL
					{
					match(input,NL,FOLLOW_NL_in_linea_simple163); 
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
	// src/WebPage.g:341:1: titulo : 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )? ;
	public final WebPageParser.titulo_return titulo() throws RecognitionException {
		WebPageParser.titulo_return retval = new WebPageParser.titulo_return();
		retval.start = input.LT(1);

		Token s=null;
		Token st=null;

		try {
			// src/WebPage.g:342:5: ( 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )? )
			// src/WebPage.g:342:7: 'titulo' s= STRING ( 'estilo' st= STRING )? ( NL )?
			{
			match(input,27,FOLLOW_27_in_titulo190); 
			s=(Token)match(input,STRING,FOLLOW_STRING_in_titulo194); 
			// src/WebPage.g:342:25: ( 'estilo' st= STRING )?
			int alt5=2;
			int LA5_0 = input.LA(1);
			if ( (LA5_0==15) ) {
				alt5=1;
			}
			switch (alt5) {
				case 1 :
					// src/WebPage.g:342:27: 'estilo' st= STRING
					{
					match(input,15,FOLLOW_15_in_titulo198); 
					st=(Token)match(input,STRING,FOLLOW_STRING_in_titulo202); 
					}
					break;

			}

			// src/WebPage.g:342:49: ( NL )?
			int alt6=2;
			int LA6_0 = input.LA(1);
			if ( (LA6_0==NL) ) {
				alt6=1;
			}
			switch (alt6) {
				case 1 :
					// src/WebPage.g:342:49: NL
					{
					match(input,NL,FOLLOW_NL_in_titulo207); 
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
	// src/WebPage.g:351:1: menu : 'menu' 'opciones' ( NL )? ;
	public final void menu() throws RecognitionException {
		try {
			// src/WebPage.g:352:5: ( 'menu' 'opciones' ( NL )? )
			// src/WebPage.g:352:7: 'menu' 'opciones' ( NL )?
			{
			match(input,20,FOLLOW_20_in_menu233); 
			match(input,21,FOLLOW_21_in_menu235); 
			// src/WebPage.g:352:25: ( NL )?
			int alt7=2;
			int LA7_0 = input.LA(1);
			if ( (LA7_0==NL) ) {
				alt7=1;
			}
			switch (alt7) {
				case 1 :
					// src/WebPage.g:352:25: NL
					{
					match(input,NL,FOLLOW_NL_in_menu237); 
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


	public static class texto_return extends ParserRuleReturnScope {
	};


	// $ANTLR start "texto"
	// src/WebPage.g:361:1: texto : 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )? ;
	public final WebPageParser.texto_return texto() throws RecognitionException {
		WebPageParser.texto_return retval = new WebPageParser.texto_return();
		retval.start = input.LT(1);

		Token s=null;
		Token st=null;

		try {
			// src/WebPage.g:362:5: ( 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )? )
			// src/WebPage.g:362:7: 'texto' s= STRING ( 'estilo' st= STRING )? ( NL )?
			{
			match(input,26,FOLLOW_26_in_texto263); 
			s=(Token)match(input,STRING,FOLLOW_STRING_in_texto267); 
			// src/WebPage.g:362:24: ( 'estilo' st= STRING )?
			int alt8=2;
			int LA8_0 = input.LA(1);
			if ( (LA8_0==15) ) {
				alt8=1;
			}
			switch (alt8) {
				case 1 :
					// src/WebPage.g:362:26: 'estilo' st= STRING
					{
					match(input,15,FOLLOW_15_in_texto271); 
					st=(Token)match(input,STRING,FOLLOW_STRING_in_texto275); 
					}
					break;

			}

			// src/WebPage.g:362:48: ( NL )?
			int alt9=2;
			int LA9_0 = input.LA(1);
			if ( (LA9_0==NL) ) {
				alt9=1;
			}
			switch (alt9) {
				case 1 :
					// src/WebPage.g:362:48: NL
					{
					match(input,NL,FOLLOW_NL_in_texto280); 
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



	// $ANTLR start "seccion"
	// src/WebPage.g:375:1: seccion : 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )? ;
	public final void seccion() throws RecognitionException {
		Token IDENT1=null;
		String il =null;

		try {
			// src/WebPage.g:376:5: ( 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )? )
			// src/WebPage.g:376:7: 'seccion' IDENT (il= imagenList )? ( atributo )* ( NL )?
			{
			match(input,23,FOLLOW_23_in_seccion309); 
			IDENT1=(Token)match(input,IDENT,FOLLOW_IDENT_in_seccion311); 
			// src/WebPage.g:376:23: (il= imagenList )?
			int alt10=2;
			int LA10_0 = input.LA(1);
			if ( (LA10_0==IDENT) ) {
				int LA10_1 = input.LA(2);
				if ( ((LA10_1 >= IDENT && LA10_1 <= NL)||(LA10_1 >= 13 && LA10_1 <= 14)||LA10_1==16||(LA10_1 >= 19 && LA10_1 <= 20)||LA10_1==23||(LA10_1 >= 26 && LA10_1 <= 27)) ) {
					alt10=1;
				}
			}
			switch (alt10) {
				case 1 :
					// src/WebPage.g:376:24: il= imagenList
					{
					pushFollow(FOLLOW_imagenList_in_seccion316);
					il=imagenList();
					state._fsp--;

					}
					break;

			}

			// src/WebPage.g:376:40: ( atributo )*
			loop11:
			while (true) {
				int alt11=2;
				int LA11_0 = input.LA(1);
				if ( (LA11_0==IDENT) ) {
					alt11=1;
				}

				switch (alt11) {
				case 1 :
					// src/WebPage.g:376:41: atributo
					{
					pushFollow(FOLLOW_atributo_in_seccion321);
					atributo();
					state._fsp--;

					}
					break;

				default :
					break loop11;
				}
			}

			// src/WebPage.g:376:52: ( NL )?
			int alt12=2;
			int LA12_0 = input.LA(1);
			if ( (LA12_0==NL) ) {
				alt12=1;
			}
			switch (alt12) {
				case 1 :
					// src/WebPage.g:376:52: NL
					{
					match(input,NL,FOLLOW_NL_in_seccion325); 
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
	// src/WebPage.g:389:1: imagenList returns [String text] : first= IDENT (rest+= IDENT )* ;
	public final String imagenList() throws RecognitionException {
		String text = null;


		Token first=null;
		Token rest=null;
		List<Object> list_rest=null;

		try {
			// src/WebPage.g:391:5: (first= IDENT (rest+= IDENT )* )
			// src/WebPage.g:391:7: first= IDENT (rest+= IDENT )*
			{
			first=(Token)match(input,IDENT,FOLLOW_IDENT_in_imagenList363); 
			// src/WebPage.g:391:19: (rest+= IDENT )*
			loop13:
			while (true) {
				int alt13=2;
				int LA13_0 = input.LA(1);
				if ( (LA13_0==IDENT) ) {
					int LA13_1 = input.LA(2);
					if ( ((LA13_1 >= IDENT && LA13_1 <= NL)||(LA13_1 >= 13 && LA13_1 <= 14)||LA13_1==16||(LA13_1 >= 19 && LA13_1 <= 20)||LA13_1==23||(LA13_1 >= 26 && LA13_1 <= 27)) ) {
						alt13=1;
					}

				}

				switch (alt13) {
				case 1 :
					// src/WebPage.g:391:21: rest+= IDENT
					{
					rest=(Token)match(input,IDENT,FOLLOW_IDENT_in_imagenList369); 
					if (list_rest==null) list_rest=new ArrayList<Object>();
					list_rest.add(rest);
					}
					break;

				default :
					break loop13;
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
	// src/WebPage.g:409:1: atributo : key= IDENT ':' val= STRING ( NL )? ;
	public final void atributo() throws RecognitionException {
		Token key=null;
		Token val=null;

		try {
			// src/WebPage.g:410:5: (key= IDENT ':' val= STRING ( NL )? )
			// src/WebPage.g:410:7: key= IDENT ':' val= STRING ( NL )?
			{
			key=(Token)match(input,IDENT,FOLLOW_IDENT_in_atributo401); 
			match(input,9,FOLLOW_9_in_atributo403); 
			val=(Token)match(input,STRING,FOLLOW_STRING_in_atributo407); 
			// src/WebPage.g:410:32: ( NL )?
			int alt14=2;
			int LA14_0 = input.LA(1);
			if ( (LA14_0==NL) ) {
				alt14=1;
			}
			switch (alt14) {
				case 1 :
					// src/WebPage.g:410:32: NL
					{
					match(input,NL,FOLLOW_NL_in_atributo409); 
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



	// $ANTLR start "crud_block"
	// src/WebPage.g:420:1: crud_block : 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )? 'crud' 'fin' ( NL )? ;
	public final void crud_block() throws RecognitionException {
		Token db=null;
		Token tab=null;

		try {
			// src/WebPage.g:421:5: ( 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )? 'crud' 'fin' ( NL )? )
			// src/WebPage.g:421:7: 'crud' 'inicio' ( NL )? 'bdd' db= IDENT ( NL )? 'tabla' tab= IDENT ( NL )? ( campo )+ 'fintabla' ( NL )? 'crud' 'fin' ( NL )?
			{
			match(input,13,FOLLOW_13_in_crud_block438); 
			match(input,18,FOLLOW_18_in_crud_block440); 
			// src/WebPage.g:421:23: ( NL )?
			int alt15=2;
			int LA15_0 = input.LA(1);
			if ( (LA15_0==NL) ) {
				alt15=1;
			}
			switch (alt15) {
				case 1 :
					// src/WebPage.g:421:23: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block442); 
					}
					break;

			}

			match(input,11,FOLLOW_11_in_crud_block453); 
			db=(Token)match(input,IDENT,FOLLOW_IDENT_in_crud_block457); 
			// src/WebPage.g:422:24: ( NL )?
			int alt16=2;
			int LA16_0 = input.LA(1);
			if ( (LA16_0==NL) ) {
				alt16=1;
			}
			switch (alt16) {
				case 1 :
					// src/WebPage.g:422:24: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block459); 
					}
					break;

			}

			match(input,25,FOLLOW_25_in_crud_block470); 
			tab=(Token)match(input,IDENT,FOLLOW_IDENT_in_crud_block474); 
			// src/WebPage.g:423:27: ( NL )?
			int alt17=2;
			int LA17_0 = input.LA(1);
			if ( (LA17_0==NL) ) {
				alt17=1;
			}
			switch (alt17) {
				case 1 :
					// src/WebPage.g:423:27: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block476); 
					}
					break;

			}

			// src/WebPage.g:424:13: ( campo )+
			int cnt18=0;
			loop18:
			while (true) {
				int alt18=2;
				int LA18_0 = input.LA(1);
				if ( (LA18_0==12) ) {
					alt18=1;
				}

				switch (alt18) {
				case 1 :
					// src/WebPage.g:424:14: campo
					{
					pushFollow(FOLLOW_campo_in_crud_block492);
					campo();
					state._fsp--;

					}
					break;

				default :
					if ( cnt18 >= 1 ) break loop18;
					EarlyExitException eee = new EarlyExitException(18, input);
					throw eee;
				}
				cnt18++;
			}

			match(input,17,FOLLOW_17_in_crud_block504); 
			// src/WebPage.g:425:20: ( NL )?
			int alt19=2;
			int LA19_0 = input.LA(1);
			if ( (LA19_0==NL) ) {
				alt19=1;
			}
			switch (alt19) {
				case 1 :
					// src/WebPage.g:425:20: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block506); 
					}
					break;

			}

			match(input,13,FOLLOW_13_in_crud_block515); 
			match(input,16,FOLLOW_16_in_crud_block517); 
			// src/WebPage.g:426:20: ( NL )?
			int alt20=2;
			int LA20_0 = input.LA(1);
			if ( (LA20_0==NL) ) {
				alt20=1;
			}
			switch (alt20) {
				case 1 :
					// src/WebPage.g:426:20: NL
					{
					match(input,NL,FOLLOW_NL_in_crud_block519); 
					}
					break;

			}


			          CrudDef def = new CrudDef();
			          def.database = db.getText();
			          def.table = tab.getText();
			          def.fields.addAll(crudFields);

			          crudDefs.add(def);
			          crudFields.clear();

			          html.append("<section class=\"crud\">\n");
			          html.append("<h2>CRUD: " + escapeHtml(def.table) + "</h2>\n");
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
	// $ANTLR end "crud_block"



	// $ANTLR start "campo"
	// src/WebPage.g:445:1: campo : 'campo' name= IDENT ( NL )? ;
	public final void campo() throws RecognitionException {
		Token name=null;

		try {
			// src/WebPage.g:446:5: ( 'campo' name= IDENT ( NL )? )
			// src/WebPage.g:446:7: 'campo' name= IDENT ( NL )?
			{
			match(input,12,FOLLOW_12_in_campo548); 
			name=(Token)match(input,IDENT,FOLLOW_IDENT_in_campo552); 
			// src/WebPage.g:446:26: ( NL )?
			int alt21=2;
			int LA21_0 = input.LA(1);
			if ( (LA21_0==NL) ) {
				alt21=1;
			}
			switch (alt21) {
				case 1 :
					// src/WebPage.g:446:26: NL
					{
					match(input,NL,FOLLOW_NL_in_campo554); 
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



	// $ANTLR start "estilos"
	// src/WebPage.g:456:1: estilos : 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )? ;
	public final void estilos() throws RecognitionException {
		try {
			// src/WebPage.g:457:5: ( 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )? )
			// src/WebPage.g:457:7: 'css' 'inicio' ( NL )? ( regla )+ 'css' 'fin' ( NL )?
			{
			match(input,14,FOLLOW_14_in_estilos583); 
			match(input,18,FOLLOW_18_in_estilos585); 
			// src/WebPage.g:457:22: ( NL )?
			int alt22=2;
			int LA22_0 = input.LA(1);
			if ( (LA22_0==NL) ) {
				alt22=1;
			}
			switch (alt22) {
				case 1 :
					// src/WebPage.g:457:22: NL
					{
					match(input,NL,FOLLOW_NL_in_estilos587); 
					}
					break;

			}

			// src/WebPage.g:457:26: ( regla )+
			int cnt23=0;
			loop23:
			while (true) {
				int alt23=2;
				int LA23_0 = input.LA(1);
				if ( (LA23_0==IDENT) ) {
					alt23=1;
				}

				switch (alt23) {
				case 1 :
					// src/WebPage.g:457:26: regla
					{
					pushFollow(FOLLOW_regla_in_estilos590);
					regla();
					state._fsp--;

					}
					break;

				default :
					if ( cnt23 >= 1 ) break loop23;
					EarlyExitException eee = new EarlyExitException(23, input);
					throw eee;
				}
				cnt23++;
			}

			match(input,14,FOLLOW_14_in_estilos593); 
			match(input,16,FOLLOW_16_in_estilos595); 
			// src/WebPage.g:457:45: ( NL )?
			int alt24=2;
			int LA24_0 = input.LA(1);
			if ( (LA24_0==NL) ) {
				alt24=1;
			}
			switch (alt24) {
				case 1 :
					// src/WebPage.g:457:45: NL
					{
					match(input,NL,FOLLOW_NL_in_estilos597); 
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
	// src/WebPage.g:467:1: regla : selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )? ;
	public final void regla() throws RecognitionException {
		Token selector=null;
		String p1 =null;

		try {
			// src/WebPage.g:468:5: (selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )? )
			// src/WebPage.g:468:7: selector= IDENT '{' ( NL )? (p1= propiedad )* '}' ( NL )?
			{
			selector=(Token)match(input,IDENT,FOLLOW_IDENT_in_regla626); 
			match(input,28,FOLLOW_28_in_regla628); 
			// src/WebPage.g:468:26: ( NL )?
			int alt25=2;
			int LA25_0 = input.LA(1);
			if ( (LA25_0==NL) ) {
				alt25=1;
			}
			switch (alt25) {
				case 1 :
					// src/WebPage.g:468:26: NL
					{
					match(input,NL,FOLLOW_NL_in_regla630); 
					}
					break;

			}

			//if this does not work i don't know how to fix this | ayuda
			            java.util.List<String> props = new java.util.ArrayList<String>();
			        
			// src/WebPage.g:472:9: (p1= propiedad )*
			loop26:
			while (true) {
				int alt26=2;
				int LA26_0 = input.LA(1);
				if ( (LA26_0==IDENT) ) {
					alt26=1;
				}

				switch (alt26) {
				case 1 :
					// src/WebPage.g:472:10: p1= propiedad
					{
					pushFollow(FOLLOW_propiedad_in_regla654);
					p1=propiedad();
					state._fsp--;

					 props.add(p1); 
					}
					break;

				default :
					break loop26;
				}
			}

			match(input,29,FOLLOW_29_in_regla666); 
			// src/WebPage.g:473:11: ( NL )?
			int alt27=2;
			int LA27_0 = input.LA(1);
			if ( (LA27_0==NL) ) {
				alt27=1;
			}
			switch (alt27) {
				case 1 :
					// src/WebPage.g:473:11: NL
					{
					match(input,NL,FOLLOW_NL_in_regla668); 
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
	// src/WebPage.g:486:1: propiedad returns [String line] : pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )? ;
	public final String propiedad() throws RecognitionException {
		String line = null;


		Token pname=null;
		Token pval=null;

		try {
			// src/WebPage.g:488:5: (pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )? )
			// src/WebPage.g:488:7: pname= IDENT ':' pval= ( IDENT | STRING ) ';' ( NL )?
			{
			pname=(Token)match(input,IDENT,FOLLOW_IDENT_in_propiedad708); 
			match(input,9,FOLLOW_9_in_propiedad710); 
			pval=input.LT(1);
			if ( input.LA(1)==IDENT||input.LA(1)==STRING ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			match(input,10,FOLLOW_10_in_propiedad720); 
			// src/WebPage.g:488:47: ( NL )?
			int alt28=2;
			int LA28_0 = input.LA(1);
			if ( (LA28_0==NL) ) {
				alt28=1;
			}
			switch (alt28) {
				case 1 :
					// src/WebPage.g:488:47: NL
					{
					match(input,NL,FOLLOW_NL_in_propiedad722); 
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
	public static final BitSet FOLLOW_estilos_in_block139 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_19_in_linea_simple159 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_24_in_linea_simple161 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_linea_simple163 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_27_in_titulo190 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_titulo194 = new BitSet(new long[]{0x0000000000008022L});
	public static final BitSet FOLLOW_15_in_titulo198 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_titulo202 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_titulo207 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_20_in_menu233 = new BitSet(new long[]{0x0000000000200000L});
	public static final BitSet FOLLOW_21_in_menu235 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_menu237 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_26_in_texto263 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_texto267 = new BitSet(new long[]{0x0000000000008022L});
	public static final BitSet FOLLOW_15_in_texto271 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_texto275 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_texto280 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_23_in_seccion309 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_seccion311 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_imagenList_in_seccion316 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_atributo_in_seccion321 = new BitSet(new long[]{0x0000000000000032L});
	public static final BitSet FOLLOW_NL_in_seccion325 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_imagenList363 = new BitSet(new long[]{0x0000000000000012L});
	public static final BitSet FOLLOW_IDENT_in_imagenList369 = new BitSet(new long[]{0x0000000000000012L});
	public static final BitSet FOLLOW_IDENT_in_atributo401 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_9_in_atributo403 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_STRING_in_atributo407 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_atributo409 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_13_in_crud_block438 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_crud_block440 = new BitSet(new long[]{0x0000000000000820L});
	public static final BitSet FOLLOW_NL_in_crud_block442 = new BitSet(new long[]{0x0000000000000800L});
	public static final BitSet FOLLOW_11_in_crud_block453 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_crud_block457 = new BitSet(new long[]{0x0000000002000020L});
	public static final BitSet FOLLOW_NL_in_crud_block459 = new BitSet(new long[]{0x0000000002000000L});
	public static final BitSet FOLLOW_25_in_crud_block470 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_crud_block474 = new BitSet(new long[]{0x0000000000001020L});
	public static final BitSet FOLLOW_NL_in_crud_block476 = new BitSet(new long[]{0x0000000000001000L});
	public static final BitSet FOLLOW_campo_in_crud_block492 = new BitSet(new long[]{0x0000000000021000L});
	public static final BitSet FOLLOW_17_in_crud_block504 = new BitSet(new long[]{0x0000000000002020L});
	public static final BitSet FOLLOW_NL_in_crud_block506 = new BitSet(new long[]{0x0000000000002000L});
	public static final BitSet FOLLOW_13_in_crud_block515 = new BitSet(new long[]{0x0000000000010000L});
	public static final BitSet FOLLOW_16_in_crud_block517 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_crud_block519 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_12_in_campo548 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_IDENT_in_campo552 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_campo554 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_14_in_estilos583 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_estilos585 = new BitSet(new long[]{0x0000000000000030L});
	public static final BitSet FOLLOW_NL_in_estilos587 = new BitSet(new long[]{0x0000000000000010L});
	public static final BitSet FOLLOW_regla_in_estilos590 = new BitSet(new long[]{0x0000000000004010L});
	public static final BitSet FOLLOW_14_in_estilos593 = new BitSet(new long[]{0x0000000000010000L});
	public static final BitSet FOLLOW_16_in_estilos595 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_estilos597 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_regla626 = new BitSet(new long[]{0x0000000010000000L});
	public static final BitSet FOLLOW_28_in_regla628 = new BitSet(new long[]{0x0000000020000030L});
	public static final BitSet FOLLOW_NL_in_regla630 = new BitSet(new long[]{0x0000000020000010L});
	public static final BitSet FOLLOW_propiedad_in_regla654 = new BitSet(new long[]{0x0000000020000010L});
	public static final BitSet FOLLOW_29_in_regla666 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_regla668 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_IDENT_in_propiedad708 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_9_in_propiedad710 = new BitSet(new long[]{0x0000000000000090L});
	public static final BitSet FOLLOW_set_in_propiedad714 = new BitSet(new long[]{0x0000000000000400L});
	public static final BitSet FOLLOW_10_in_propiedad720 = new BitSet(new long[]{0x0000000000000022L});
	public static final BitSet FOLLOW_NL_in_propiedad722 = new BitSet(new long[]{0x0000000000000002L});
}
