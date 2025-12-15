// Generated from c:/xampp/htdocs/WebLang-Compilator/src/WebPage.g by ANTLR 4.13.1

package compiladorhtml;
import org.antlr.runtime.*;
import java.io.FileWriter;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class WebPageParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, STRING=22, IDENT=23, NL=24, WS=25, 
		SL_COMMENT=26;
	public static final int
		RULE_page = 0, RULE_block = 1, RULE_linea_simple = 2, RULE_titulo = 3, 
		RULE_menu = 4, RULE_seccion = 5, RULE_imagenList = 6, RULE_atributo = 7, 
		RULE_texto = 8, RULE_crud_block = 9, RULE_campo = 10, RULE_tabla_def = 11, 
		RULE_estilos = 12, RULE_regla = 13, RULE_propiedad = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"page", "block", "linea_simple", "titulo", "menu", "seccion", "imagenList", 
			"atributo", "texto", "crud_block", "campo", "tabla_def", "estilos", "regla", 
			"propiedad"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'inicio'", "'pagina'", "'fin'", "'linea'", "'simple'", "'titulo'", 
			"'estilo'", "'menu'", "'opciones'", "'seccion'", "':'", "'texto'", "'crud'", 
			"'bdd'", "'campo'", "'tabla'", "'fintabla'", "'css'", "'{'", "'}'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, "STRING", 
			"IDENT", "NL", "WS", "SL_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "WebPage.g"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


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

	public WebPageParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PageContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(WebPageParser.EOF, 0); }
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public PageContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_page; }
	}

	public final PageContext page() throws RecognitionException {
		PageContext _localctx = new PageContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_page);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			match(T__0);
			setState(31);
			match(T__1);
			setState(33);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(32);
				match(NL);
				}
			}

			setState(38);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 275792L) != 0)) {
				{
				{
				setState(35);
				block();
				}
				}
				setState(40);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(41);
			match(T__2);
			setState(42);
			match(T__1);
			setState(43);
			match(EOF);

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
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public Linea_simpleContext linea_simple() {
			return getRuleContext(Linea_simpleContext.class,0);
		}
		public TituloContext titulo() {
			return getRuleContext(TituloContext.class,0);
		}
		public MenuContext menu() {
			return getRuleContext(MenuContext.class,0);
		}
		public SeccionContext seccion() {
			return getRuleContext(SeccionContext.class,0);
		}
		public TextoContext texto() {
			return getRuleContext(TextoContext.class,0);
		}
		public Crud_blockContext crud_block() {
			return getRuleContext(Crud_blockContext.class,0);
		}
		public EstilosContext estilos() {
			return getRuleContext(EstilosContext.class,0);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_block);
		try {
			setState(53);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
				enterOuterAlt(_localctx, 1);
				{
				setState(46);
				linea_simple();
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 2);
				{
				setState(47);
				titulo();
				}
				break;
			case T__7:
				enterOuterAlt(_localctx, 3);
				{
				setState(48);
				menu();
				}
				break;
			case T__9:
				enterOuterAlt(_localctx, 4);
				{
				setState(49);
				seccion();
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 5);
				{
				setState(50);
				texto();
				}
				break;
			case T__12:
				enterOuterAlt(_localctx, 6);
				{
				setState(51);
				crud_block();
				}
				break;
			case T__17:
				enterOuterAlt(_localctx, 7);
				{
				setState(52);
				estilos();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Linea_simpleContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public Linea_simpleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_linea_simple; }
	}

	public final Linea_simpleContext linea_simple() throws RecognitionException {
		Linea_simpleContext _localctx = new Linea_simpleContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_linea_simple);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(55);
			match(T__3);
			setState(56);
			match(T__4);
			setState(58);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(57);
				match(NL);
				}
			}


			         html.append("<hr/>\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TituloContext extends ParserRuleContext {
		public Token s;
		public Token st;
		public List<TerminalNode> STRING() { return getTokens(WebPageParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(WebPageParser.STRING, i);
		}
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public TituloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_titulo; }
	}

	public final TituloContext titulo() throws RecognitionException {
		TituloContext _localctx = new TituloContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_titulo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(T__5);
			setState(63);
			((TituloContext)_localctx).s = match(STRING);
			setState(66);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__6) {
				{
				setState(64);
				match(T__6);
				setState(65);
				((TituloContext)_localctx).st = match(STRING);
				}
			}

			setState(69);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(68);
				match(NL);
				}
			}


			         String content = strip(((TituloContext)_localctx).s.getText());
			         String styleAttr = "";
			         if (((TituloContext)_localctx).st != null) styleAttr = " style=\"" + strip(((TituloContext)_localctx).st.getText()) + "\"";
			         html.append("<h1" + styleAttr + ">" + escapeHtml(content) + "</h1>\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MenuContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public MenuContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_menu; }
	}

	public final MenuContext menu() throws RecognitionException {
		MenuContext _localctx = new MenuContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_menu);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(T__7);
			setState(74);
			match(T__8);
			setState(76);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(75);
				match(NL);
				}
			}


			         html.append("<nav><ul><li>Inicio</li><li>Productos</li><li>Contacto</li></ul></nav>\n");
			         // ejemplo css por defecto
			         css.append("nav ul { list-style:none; padding:6px; background:#f2f2f2; }\n");
			         css.append("nav li { display:inline; margin-right:10px; }\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionContext extends ParserRuleContext {
		public ImagenListContext il;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public List<AtributoContext> atributo() {
			return getRuleContexts(AtributoContext.class);
		}
		public AtributoContext atributo(int i) {
			return getRuleContext(AtributoContext.class,i);
		}
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public ImagenListContext imagenList() {
			return getRuleContext(ImagenListContext.class,0);
		}
		public SeccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccion; }
	}

	public final SeccionContext seccion() throws RecognitionException {
		SeccionContext _localctx = new SeccionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_seccion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(80);
			match(T__9);
			setState(81);
			match(IDENT);
			setState(83);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(82);
				((SeccionContext)_localctx).il = imagenList();
				}
				break;
			}
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENT) {
				{
				{
				setState(85);
				atributo();
				}
				}
				setState(90);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(91);
				match(NL);
				}
			}


			         String id = ((SeccionContext)_localctx).IDENT.getText();
			         html.append("<section id=\"" + escapeHtml(id) + "\">\n");
			         if (il != null) {
			             html.append(il); // usamos la variable local "il"
			         }
			         html.append("</section>\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImagenListContext extends ParserRuleContext {
		public String text;
		public Token first;
		public Token IDENT;
		public List<Token> rest = new ArrayList<Token>();
		public List<TerminalNode> IDENT() { return getTokens(WebPageParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(WebPageParser.IDENT, i);
		}
		public ImagenListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_imagenList; }
	}

	public final ImagenListContext imagenList() throws RecognitionException {
		ImagenListContext _localctx = new ImagenListContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_imagenList);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(96);
			((ImagenListContext)_localctx).first = match(IDENT);
			setState(100);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(97);
					((ImagenListContext)_localctx).IDENT = match(IDENT);
					((ImagenListContext)_localctx).rest.add(((ImagenListContext)_localctx).IDENT);
					}
					} 
				}
				setState(102);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}

			          StringBuilder sb = new StringBuilder();
			          // primer ident
			          sb.append("<img src=\"" + escapeHtml(((ImagenListContext)_localctx).first.getText()) + "\" alt=\"" + escapeHtml(((ImagenListContext)_localctx).first.getText()) + "\"/>\n");
			          // resto (lista)
			          if (((ImagenListContext)_localctx).rest != null) {
			              for (int i=0;i<((ImagenListContext)_localctx).rest.size();i++) {
			                  org.antlr.runtime.Token t = (org.antlr.runtime.Token)((ImagenListContext)_localctx).rest.get(i);
			                  String name = t.getText();
			                  sb.append("<img src=\"" + escapeHtml(name) + "\" alt=\"" + escapeHtml(name) + "\"/>\n");
			              }
			          }
			          ((ImagenListContext)_localctx).text =  sb.toString();
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtributoContext extends ParserRuleContext {
		public Token key;
		public Token val;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public TerminalNode STRING() { return getToken(WebPageParser.STRING, 0); }
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public AtributoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atributo; }
	}

	public final AtributoContext atributo() throws RecognitionException {
		AtributoContext _localctx = new AtributoContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_atributo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			((AtributoContext)_localctx).key = match(IDENT);
			setState(106);
			match(T__10);
			setState(107);
			((AtributoContext)_localctx).val = match(STRING);
			setState(109);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				{
				setState(108);
				match(NL);
				}
				break;
			}

			         html.append("<p><strong>" + escapeHtml(((AtributoContext)_localctx).key.getText()) + ":</strong> " + escapeHtml(strip(((AtributoContext)_localctx).val.getText())) + "</p>\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextoContext extends ParserRuleContext {
		public Token s;
		public Token st;
		public List<TerminalNode> STRING() { return getTokens(WebPageParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(WebPageParser.STRING, i);
		}
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public TextoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_texto; }
	}

	public final TextoContext texto() throws RecognitionException {
		TextoContext _localctx = new TextoContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_texto);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			match(T__11);
			setState(114);
			((TextoContext)_localctx).s = match(STRING);
			setState(117);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__6) {
				{
				setState(115);
				match(T__6);
				setState(116);
				((TextoContext)_localctx).st = match(STRING);
				}
			}

			setState(120);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(119);
				match(NL);
				}
			}


			         String content = strip(((TextoContext)_localctx).s.getText());
			         String styleAttr = "";
			         if (((TextoContext)_localctx).st != null) styleAttr = " style=\"" + strip(((TextoContext)_localctx).st.getText()) + "\"";
			         html.append("<p" + styleAttr + ">" + escapeHtml(content) + "</p>\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Crud_blockContext extends ParserRuleContext {
		public Token db;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public List<TerminalNode> NL() { return getTokens(WebPageParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(WebPageParser.NL, i);
		}
		public List<Tabla_defContext> tabla_def() {
			return getRuleContexts(Tabla_defContext.class);
		}
		public Tabla_defContext tabla_def(int i) {
			return getRuleContext(Tabla_defContext.class,i);
		}
		public Crud_blockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_crud_block; }
	}

	public final Crud_blockContext crud_block() throws RecognitionException {
		Crud_blockContext _localctx = new Crud_blockContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_crud_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(T__12);
			setState(125);
			match(T__0);
			setState(127);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(126);
				match(NL);
				}
			}

			setState(129);
			match(T__13);
			setState(130);
			((Crud_blockContext)_localctx).db = match(IDENT);
			setState(132);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(131);
				match(NL);
				}
			}


			          currentCrudDB = ((Crud_blockContext)_localctx).db.getText();
			        
			setState(136); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(135);
				tabla_def();
				}
				}
				setState(138); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__15 );
			setState(140);
			match(T__12);
			setState(141);
			match(T__2);
			setState(143);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(142);
				match(NL);
				}
			}



			          
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CampoContext extends ParserRuleContext {
		public Token name;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public CampoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_campo; }
	}

	public final CampoContext campo() throws RecognitionException {
		CampoContext _localctx = new CampoContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_campo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			match(T__14);
			setState(148);
			((CampoContext)_localctx).name = match(IDENT);
			setState(150);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(149);
				match(NL);
				}
			}


			         crudFields.add(((CampoContext)_localctx).name.getText());
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Tabla_defContext extends ParserRuleContext {
		public Token tab;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public List<TerminalNode> NL() { return getTokens(WebPageParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(WebPageParser.NL, i);
		}
		public List<CampoContext> campo() {
			return getRuleContexts(CampoContext.class);
		}
		public CampoContext campo(int i) {
			return getRuleContext(CampoContext.class,i);
		}
		public Tabla_defContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tabla_def; }
	}

	public final Tabla_defContext tabla_def() throws RecognitionException {
		Tabla_defContext _localctx = new Tabla_defContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_tabla_def);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			match(T__15);
			setState(155);
			((Tabla_defContext)_localctx).tab = match(IDENT);
			setState(157);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(156);
				match(NL);
				}
			}

			setState(160); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(159);
				campo();
				}
				}
				setState(162); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__14 );
			setState(164);
			match(T__16);
			setState(166);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(165);
				match(NL);
				}
			}


			          CrudDef def = new CrudDef();
			          def.database = currentCrudDB;
			          def.table = ((Tabla_defContext)_localctx).tab.getText();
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
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EstilosContext extends ParserRuleContext {
		public List<TerminalNode> NL() { return getTokens(WebPageParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(WebPageParser.NL, i);
		}
		public List<ReglaContext> regla() {
			return getRuleContexts(ReglaContext.class);
		}
		public ReglaContext regla(int i) {
			return getRuleContext(ReglaContext.class,i);
		}
		public EstilosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_estilos; }
	}

	public final EstilosContext estilos() throws RecognitionException {
		EstilosContext _localctx = new EstilosContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_estilos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(170);
			match(T__17);
			setState(171);
			match(T__0);
			setState(173);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(172);
				match(NL);
				}
			}

			setState(176); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(175);
				regla();
				}
				}
				setState(178); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==IDENT );
			setState(180);
			match(T__17);
			setState(181);
			match(T__2);
			setState(183);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(182);
				match(NL);
				}
			}


			         // link al css si no está ya agregado
			         if (html.indexOf("<link rel=\"stylesheet\"") == -1) {
			             html.insert(0, "<link rel=\"stylesheet\" href=\"styles.css\">\n");
			         }
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReglaContext extends ParserRuleContext {
		public Token selector;
		public PropiedadContext p1;
		public TerminalNode IDENT() { return getToken(WebPageParser.IDENT, 0); }
		public List<TerminalNode> NL() { return getTokens(WebPageParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(WebPageParser.NL, i);
		}
		public List<PropiedadContext> propiedad() {
			return getRuleContexts(PropiedadContext.class);
		}
		public PropiedadContext propiedad(int i) {
			return getRuleContext(PropiedadContext.class,i);
		}
		public ReglaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_regla; }
	}

	public final ReglaContext regla() throws RecognitionException {
		ReglaContext _localctx = new ReglaContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_regla);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			((ReglaContext)_localctx).selector = match(IDENT);
			setState(188);
			match(T__18);
			setState(190);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(189);
				match(NL);
				}
			}

			//if this does not work i don't know how to fix this | ayuda
			            java.util.List<String> props = new java.util.ArrayList<String>();
			        
			setState(198);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENT) {
				{
				{
				setState(193);
				((ReglaContext)_localctx).p1 = propiedad();
				 props.add(((ReglaContext)_localctx).p1.line); 
				}
				}
				setState(200);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(201);
			match(T__19);
			setState(203);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(202);
				match(NL);
				}
			}


			         css.append(((ReglaContext)_localctx).selector.getText() + " {\n");
			         for (String line : props) {
			             css.append(line);
			         }
			         css.append("}\n");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropiedadContext extends ParserRuleContext {
		public String line;
		public Token pname;
		public Token pval;
		public List<TerminalNode> IDENT() { return getTokens(WebPageParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(WebPageParser.IDENT, i);
		}
		public TerminalNode STRING() { return getToken(WebPageParser.STRING, 0); }
		public TerminalNode NL() { return getToken(WebPageParser.NL, 0); }
		public PropiedadContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propiedad; }
	}

	public final PropiedadContext propiedad() throws RecognitionException {
		PropiedadContext _localctx = new PropiedadContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_propiedad);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(207);
			((PropiedadContext)_localctx).pname = match(IDENT);
			setState(208);
			match(T__10);
			setState(209);
			((PropiedadContext)_localctx).pval = _input.LT(1);
			_la = _input.LA(1);
			if ( !(_la==STRING || _la==IDENT) ) {
				((PropiedadContext)_localctx).pval = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(210);
			match(T__20);
			setState(212);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(211);
				match(NL);
				}
			}


			         String v = ((PropiedadContext)_localctx).pval.getText();
			         v = strip(v);
			         ((PropiedadContext)_localctx).line =  "  " + ((PropiedadContext)_localctx).pname.getText() + ": " + v + ";\n";
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001a\u00d9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0003\u0000\"\b\u0000\u0001\u0000\u0005\u0000%\b\u0000"+
		"\n\u0000\f\u0000(\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u00016\b\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0003\u0002;\b\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003C\b\u0003\u0001\u0003"+
		"\u0003\u0003F\b\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004M\b\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005T\b\u0005\u0001\u0005\u0005\u0005"+
		"W\b\u0005\n\u0005\f\u0005Z\t\u0005\u0001\u0005\u0003\u0005]\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0005\u0006c\b\u0006\n\u0006"+
		"\f\u0006f\t\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007n\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0003\bv\b\b\u0001\b\u0003\by\b\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0003\t\u0080\b\t\u0001\t\u0001\t\u0001\t\u0003"+
		"\t\u0085\b\t\u0001\t\u0001\t\u0004\t\u0089\b\t\u000b\t\f\t\u008a\u0001"+
		"\t\u0001\t\u0001\t\u0003\t\u0090\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0003\n\u0097\b\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0003\u000b\u009e\b\u000b\u0001\u000b\u0004\u000b\u00a1\b\u000b\u000b"+
		"\u000b\f\u000b\u00a2\u0001\u000b\u0001\u000b\u0003\u000b\u00a7\b\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0003\f\u00ae\b\f\u0001"+
		"\f\u0004\f\u00b1\b\f\u000b\f\f\f\u00b2\u0001\f\u0001\f\u0001\f\u0003\f"+
		"\u00b8\b\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0003\r\u00bf\b\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0005\r\u00c5\b\r\n\r\f\r\u00c8\t\r\u0001\r"+
		"\u0001\r\u0003\r\u00cc\b\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00d5\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0000\u0000\u000f\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u0000\u0001\u0001\u0000\u0016"+
		"\u0017\u00eb\u0000\u001e\u0001\u0000\u0000\u0000\u00025\u0001\u0000\u0000"+
		"\u0000\u00047\u0001\u0000\u0000\u0000\u0006>\u0001\u0000\u0000\u0000\b"+
		"I\u0001\u0000\u0000\u0000\nP\u0001\u0000\u0000\u0000\f`\u0001\u0000\u0000"+
		"\u0000\u000ei\u0001\u0000\u0000\u0000\u0010q\u0001\u0000\u0000\u0000\u0012"+
		"|\u0001\u0000\u0000\u0000\u0014\u0093\u0001\u0000\u0000\u0000\u0016\u009a"+
		"\u0001\u0000\u0000\u0000\u0018\u00aa\u0001\u0000\u0000\u0000\u001a\u00bb"+
		"\u0001\u0000\u0000\u0000\u001c\u00cf\u0001\u0000\u0000\u0000\u001e\u001f"+
		"\u0005\u0001\u0000\u0000\u001f!\u0005\u0002\u0000\u0000 \"\u0005\u0018"+
		"\u0000\u0000! \u0001\u0000\u0000\u0000!\"\u0001\u0000\u0000\u0000\"&\u0001"+
		"\u0000\u0000\u0000#%\u0003\u0002\u0001\u0000$#\u0001\u0000\u0000\u0000"+
		"%(\u0001\u0000\u0000\u0000&$\u0001\u0000\u0000\u0000&\'\u0001\u0000\u0000"+
		"\u0000\')\u0001\u0000\u0000\u0000(&\u0001\u0000\u0000\u0000)*\u0005\u0003"+
		"\u0000\u0000*+\u0005\u0002\u0000\u0000+,\u0005\u0000\u0000\u0001,-\u0006"+
		"\u0000\uffff\uffff\u0000-\u0001\u0001\u0000\u0000\u0000.6\u0003\u0004"+
		"\u0002\u0000/6\u0003\u0006\u0003\u000006\u0003\b\u0004\u000016\u0003\n"+
		"\u0005\u000026\u0003\u0010\b\u000036\u0003\u0012\t\u000046\u0003\u0018"+
		"\f\u00005.\u0001\u0000\u0000\u00005/\u0001\u0000\u0000\u000050\u0001\u0000"+
		"\u0000\u000051\u0001\u0000\u0000\u000052\u0001\u0000\u0000\u000053\u0001"+
		"\u0000\u0000\u000054\u0001\u0000\u0000\u00006\u0003\u0001\u0000\u0000"+
		"\u000078\u0005\u0004\u0000\u00008:\u0005\u0005\u0000\u00009;\u0005\u0018"+
		"\u0000\u0000:9\u0001\u0000\u0000\u0000:;\u0001\u0000\u0000\u0000;<\u0001"+
		"\u0000\u0000\u0000<=\u0006\u0002\uffff\uffff\u0000=\u0005\u0001\u0000"+
		"\u0000\u0000>?\u0005\u0006\u0000\u0000?B\u0005\u0016\u0000\u0000@A\u0005"+
		"\u0007\u0000\u0000AC\u0005\u0016\u0000\u0000B@\u0001\u0000\u0000\u0000"+
		"BC\u0001\u0000\u0000\u0000CE\u0001\u0000\u0000\u0000DF\u0005\u0018\u0000"+
		"\u0000ED\u0001\u0000\u0000\u0000EF\u0001\u0000\u0000\u0000FG\u0001\u0000"+
		"\u0000\u0000GH\u0006\u0003\uffff\uffff\u0000H\u0007\u0001\u0000\u0000"+
		"\u0000IJ\u0005\b\u0000\u0000JL\u0005\t\u0000\u0000KM\u0005\u0018\u0000"+
		"\u0000LK\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0001\u0000"+
		"\u0000\u0000NO\u0006\u0004\uffff\uffff\u0000O\t\u0001\u0000\u0000\u0000"+
		"PQ\u0005\n\u0000\u0000QS\u0005\u0017\u0000\u0000RT\u0003\f\u0006\u0000"+
		"SR\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TX\u0001\u0000\u0000"+
		"\u0000UW\u0003\u000e\u0007\u0000VU\u0001\u0000\u0000\u0000WZ\u0001\u0000"+
		"\u0000\u0000XV\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000Y\\\u0001"+
		"\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000[]\u0005\u0018\u0000\u0000"+
		"\\[\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000]^\u0001\u0000\u0000"+
		"\u0000^_\u0006\u0005\uffff\uffff\u0000_\u000b\u0001\u0000\u0000\u0000"+
		"`d\u0005\u0017\u0000\u0000ac\u0005\u0017\u0000\u0000ba\u0001\u0000\u0000"+
		"\u0000cf\u0001\u0000\u0000\u0000db\u0001\u0000\u0000\u0000de\u0001\u0000"+
		"\u0000\u0000eg\u0001\u0000\u0000\u0000fd\u0001\u0000\u0000\u0000gh\u0006"+
		"\u0006\uffff\uffff\u0000h\r\u0001\u0000\u0000\u0000ij\u0005\u0017\u0000"+
		"\u0000jk\u0005\u000b\u0000\u0000km\u0005\u0016\u0000\u0000ln\u0005\u0018"+
		"\u0000\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000no\u0001"+
		"\u0000\u0000\u0000op\u0006\u0007\uffff\uffff\u0000p\u000f\u0001\u0000"+
		"\u0000\u0000qr\u0005\f\u0000\u0000ru\u0005\u0016\u0000\u0000st\u0005\u0007"+
		"\u0000\u0000tv\u0005\u0016\u0000\u0000us\u0001\u0000\u0000\u0000uv\u0001"+
		"\u0000\u0000\u0000vx\u0001\u0000\u0000\u0000wy\u0005\u0018\u0000\u0000"+
		"xw\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000yz\u0001\u0000\u0000"+
		"\u0000z{\u0006\b\uffff\uffff\u0000{\u0011\u0001\u0000\u0000\u0000|}\u0005"+
		"\r\u0000\u0000}\u007f\u0005\u0001\u0000\u0000~\u0080\u0005\u0018\u0000"+
		"\u0000\u007f~\u0001\u0000\u0000\u0000\u007f\u0080\u0001\u0000\u0000\u0000"+
		"\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0082\u0005\u000e\u0000\u0000"+
		"\u0082\u0084\u0005\u0017\u0000\u0000\u0083\u0085\u0005\u0018\u0000\u0000"+
		"\u0084\u0083\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000"+
		"\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0088\u0006\t\uffff\uffff\u0000"+
		"\u0087\u0089\u0003\u0016\u000b\u0000\u0088\u0087\u0001\u0000\u0000\u0000"+
		"\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000"+
		"\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000"+
		"\u008c\u008d\u0005\r\u0000\u0000\u008d\u008f\u0005\u0003\u0000\u0000\u008e"+
		"\u0090\u0005\u0018\u0000\u0000\u008f\u008e\u0001\u0000\u0000\u0000\u008f"+
		"\u0090\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000\u0000\u0000\u0091"+
		"\u0092\u0006\t\uffff\uffff\u0000\u0092\u0013\u0001\u0000\u0000\u0000\u0093"+
		"\u0094\u0005\u000f\u0000\u0000\u0094\u0096\u0005\u0017\u0000\u0000\u0095"+
		"\u0097\u0005\u0018\u0000\u0000\u0096\u0095\u0001\u0000\u0000\u0000\u0096"+
		"\u0097\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098"+
		"\u0099\u0006\n\uffff\uffff\u0000\u0099\u0015\u0001\u0000\u0000\u0000\u009a"+
		"\u009b\u0005\u0010\u0000\u0000\u009b\u009d\u0005\u0017\u0000\u0000\u009c"+
		"\u009e\u0005\u0018\u0000\u0000\u009d\u009c\u0001\u0000\u0000\u0000\u009d"+
		"\u009e\u0001\u0000\u0000\u0000\u009e\u00a0\u0001\u0000\u0000\u0000\u009f"+
		"\u00a1\u0003\u0014\n\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a1\u00a2"+
		"\u0001\u0000\u0000\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a3"+
		"\u0001\u0000\u0000\u0000\u00a3\u00a4\u0001\u0000\u0000\u0000\u00a4\u00a6"+
		"\u0005\u0011\u0000\u0000\u00a5\u00a7\u0005\u0018\u0000\u0000\u00a6\u00a5"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000\u00a7\u00a8"+
		"\u0001\u0000\u0000\u0000\u00a8\u00a9\u0006\u000b\uffff\uffff\u0000\u00a9"+
		"\u0017\u0001\u0000\u0000\u0000\u00aa\u00ab\u0005\u0012\u0000\u0000\u00ab"+
		"\u00ad\u0005\u0001\u0000\u0000\u00ac\u00ae\u0005\u0018\u0000\u0000\u00ad"+
		"\u00ac\u0001\u0000\u0000\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000\u00ae"+
		"\u00b0\u0001\u0000\u0000\u0000\u00af\u00b1\u0003\u001a\r\u0000\u00b0\u00af"+
		"\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000\u0000\u0000\u00b2\u00b0"+
		"\u0001\u0000\u0000\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u00b4"+
		"\u0001\u0000\u0000\u0000\u00b4\u00b5\u0005\u0012\u0000\u0000\u00b5\u00b7"+
		"\u0005\u0003\u0000\u0000\u00b6\u00b8\u0005\u0018\u0000\u0000\u00b7\u00b6"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b8\u0001\u0000\u0000\u0000\u00b8\u00b9"+
		"\u0001\u0000\u0000\u0000\u00b9\u00ba\u0006\f\uffff\uffff\u0000\u00ba\u0019"+
		"\u0001\u0000\u0000\u0000\u00bb\u00bc\u0005\u0017\u0000\u0000\u00bc\u00be"+
		"\u0005\u0013\u0000\u0000\u00bd\u00bf\u0005\u0018\u0000\u0000\u00be\u00bd"+
		"\u0001\u0000\u0000\u0000\u00be\u00bf\u0001\u0000\u0000\u0000\u00bf\u00c0"+
		"\u0001\u0000\u0000\u0000\u00c0\u00c6\u0006\r\uffff\uffff\u0000\u00c1\u00c2"+
		"\u0003\u001c\u000e\u0000\u00c2\u00c3\u0006\r\uffff\uffff\u0000\u00c3\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c1\u0001\u0000\u0000\u0000\u00c5\u00c8"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c4\u0001\u0000\u0000\u0000\u00c6\u00c7"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c9\u0001\u0000\u0000\u0000\u00c8\u00c6"+
		"\u0001\u0000\u0000\u0000\u00c9\u00cb\u0005\u0014\u0000\u0000\u00ca\u00cc"+
		"\u0005\u0018\u0000\u0000\u00cb\u00ca\u0001\u0000\u0000\u0000\u00cb\u00cc"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u00ce"+
		"\u0006\r\uffff\uffff\u0000\u00ce\u001b\u0001\u0000\u0000\u0000\u00cf\u00d0"+
		"\u0005\u0017\u0000\u0000\u00d0\u00d1\u0005\u000b\u0000\u0000\u00d1\u00d2"+
		"\u0007\u0000\u0000\u0000\u00d2\u00d4\u0005\u0015\u0000\u0000\u00d3\u00d5"+
		"\u0005\u0018\u0000\u0000\u00d4\u00d3\u0001\u0000\u0000\u0000\u00d4\u00d5"+
		"\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6\u00d7"+
		"\u0006\u000e\uffff\uffff\u0000\u00d7\u001d\u0001\u0000\u0000\u0000\u001d"+
		"!&5:BELSX\\dmux\u007f\u0084\u008a\u008f\u0096\u009d\u00a2\u00a6\u00ad"+
		"\u00b2\u00b7\u00be\u00c6\u00cb\u00d4";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}