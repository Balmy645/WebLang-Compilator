// Generated from c:/xampp/htdocs/WebLang-Compilator/src/WebPage.g by ANTLR 4.13.1

package compiladorhtml;
import org.antlr.runtime.*;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link WebPageParser}.
 */
public interface WebPageListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link WebPageParser#page}.
	 * @param ctx the parse tree
	 */
	void enterPage(WebPageParser.PageContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#page}.
	 * @param ctx the parse tree
	 */
	void exitPage(WebPageParser.PageContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(WebPageParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(WebPageParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#linea_simple}.
	 * @param ctx the parse tree
	 */
	void enterLinea_simple(WebPageParser.Linea_simpleContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#linea_simple}.
	 * @param ctx the parse tree
	 */
	void exitLinea_simple(WebPageParser.Linea_simpleContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#titulo}.
	 * @param ctx the parse tree
	 */
	void enterTitulo(WebPageParser.TituloContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#titulo}.
	 * @param ctx the parse tree
	 */
	void exitTitulo(WebPageParser.TituloContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#menu}.
	 * @param ctx the parse tree
	 */
	void enterMenu(WebPageParser.MenuContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#menu}.
	 * @param ctx the parse tree
	 */
	void exitMenu(WebPageParser.MenuContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#texto}.
	 * @param ctx the parse tree
	 */
	void enterTexto(WebPageParser.TextoContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#texto}.
	 * @param ctx the parse tree
	 */
	void exitTexto(WebPageParser.TextoContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#seccion}.
	 * @param ctx the parse tree
	 */
	void enterSeccion(WebPageParser.SeccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#seccion}.
	 * @param ctx the parse tree
	 */
	void exitSeccion(WebPageParser.SeccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#imagenList}.
	 * @param ctx the parse tree
	 */
	void enterImagenList(WebPageParser.ImagenListContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#imagenList}.
	 * @param ctx the parse tree
	 */
	void exitImagenList(WebPageParser.ImagenListContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#atributo}.
	 * @param ctx the parse tree
	 */
	void enterAtributo(WebPageParser.AtributoContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#atributo}.
	 * @param ctx the parse tree
	 */
	void exitAtributo(WebPageParser.AtributoContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#crud_block}.
	 * @param ctx the parse tree
	 */
	void enterCrud_block(WebPageParser.Crud_blockContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#crud_block}.
	 * @param ctx the parse tree
	 */
	void exitCrud_block(WebPageParser.Crud_blockContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#campo}.
	 * @param ctx the parse tree
	 */
	void enterCampo(WebPageParser.CampoContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#campo}.
	 * @param ctx the parse tree
	 */
	void exitCampo(WebPageParser.CampoContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#estilos}.
	 * @param ctx the parse tree
	 */
	void enterEstilos(WebPageParser.EstilosContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#estilos}.
	 * @param ctx the parse tree
	 */
	void exitEstilos(WebPageParser.EstilosContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#regla}.
	 * @param ctx the parse tree
	 */
	void enterRegla(WebPageParser.ReglaContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#regla}.
	 * @param ctx the parse tree
	 */
	void exitRegla(WebPageParser.ReglaContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebPageParser#propiedad}.
	 * @param ctx the parse tree
	 */
	void enterPropiedad(WebPageParser.PropiedadContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebPageParser#propiedad}.
	 * @param ctx the parse tree
	 */
	void exitPropiedad(WebPageParser.PropiedadContext ctx);
}