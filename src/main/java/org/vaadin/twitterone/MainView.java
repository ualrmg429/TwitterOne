package org.vaadin.twitterone;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import interfaz.Administrador;
import interfaz.Banearusuario;
import interfaz.Cerrarsesion;
import interfaz.Comentario;
import interfaz.ComentarioAdministrador;
import interfaz.ComentarioAdministrador_item;
import interfaz.Comentario_item;
import interfaz.Comentarioajeno;
import interfaz.Comentarioajeno_item;
import interfaz.Compartirtweet;
import interfaz.Editarperfil;
import interfaz.Eliminarcuenta;
import interfaz.Enviartweet;
import interfaz.Hashtag;
import interfaz.HashtagAdministrador;
import interfaz.HashtagAdministrador_item;
import interfaz.HashtagUsuarioregistrado;
import interfaz.HashtagUsuarioregistrado_item;
import interfaz.Hashtag_item;
import interfaz.IniciarconGoogle;
import interfaz.Iniciarsesion;
import interfaz.Introducircodigoconfirmacion;
import interfaz.Introducirnuevacontrasea;
import interfaz.Invitado;
import interfaz.Nologueado;
import interfaz.Notificacion;
import interfaz.Notificacion_item;
import interfaz.Recuperarcontrasea;
import interfaz.Registrarse;
import interfaz.Tweet;
import interfaz.TweetAdministrador;
import interfaz.TweetAdministrador_item;
import interfaz.Tweet_item;
import interfaz.Tweetajeno;
import interfaz.Tweetajeno_item;
import interfaz.Tweetpropio;
import interfaz.Tweetpropio_item;
import interfaz.Usuario;
import interfaz.UsuarioAdministrador;
import interfaz.UsuarioAdministrador_item;
import interfaz.UsuarioUsuarioregistrado;
import interfaz.UsuarioUsuarioregistrado_item;
import interfaz.Usuario_item;
import interfaz.Usuarionoregistrado;
import interfaz.Usuarioregistrado;
import interfaz.Vercomentarios;
import interfaz.VercomentariosAdministrador;
import interfaz.VercomentariosUsuarioregistrado;
import interfaz.Verhashtags;
import interfaz.Verificaridentidad;
import interfaz.Vermuro;
import interfaz.VermuroAdministrador;
import interfaz.Verpaneldenotificaciones;
import interfaz.Verperfil;
import interfaz.Verperfilajeno;
import interfaz.VerperfildeusuarioAdministrador;
import interfaz.Verperfilpropio;
import interfaz.Vertweetsdeunhashtag;
import interfaz.VertweetsdeunhashtagAdministrador;
import interfaz.Verusuarios;

/**
 * A sample Vaadin view class.
 * <p>
 * To implement a Vaadin view just extend any Vaadin component and use @Route
 * annotation to announce it in a URL as a Spring managed bean.
 * <p>
 * A new instance of this class is created for every new user and every browser
 * tab/window.
 * <p>
 * The main view contains a text field for getting the user name and a button
 * that shows a greeting message in a notification.
 */
@Route
@CssImport("./styles/shared-styles.css")
@CssImport(value = "./styles/vaadin-text-field-styles.css", themeFor = "vaadin-text-field")
public class MainView extends VerticalLayout {

    /**
     * Construct a new Vaadin view.
     * <p>
     * Build the initial UI state for the user accessing the application.
     *
     * @param service
     *            The message service. Automatically injected Spring managed
     *            bean.
     */
    public MainView(@Autowired GreetService service) {
    	
    	Pantalla.MainView = this;
    	
//----------------------- PRUEBAS ACTORES ------------------------------------//
//    	Nologueado nl = new Nologueado(this);
//    	Invitado inv = new Invitado(this);
    	Usuarionoregistrado nr = new Usuarionoregistrado(this);
//    	
//    	Administrador adm = new Administrador(this);
//    	Usuarioregistrado ur = new Usuarioregistrado(this);
    	
//    	 add(nl);
//   	 inv.getHueco().removeAll();
   	 
//    	 inv.getHueco().add(new Verusuarios((Invitado)null));
//    	 add(inv);
//    	 add(inv);
    	 add(nr);
//    	 add(adm);
//    	 add(ur);
//----------------------- PRUEBAS ACTORES ------------------------------------//
//----------------------- PRUEBAS LISTAS ------------------------------------//    	   	 
//    	 Notificacion noti = new Notificacion(null);
//    	 Notificacion_item noti1 = new Notificacion_item(noti);
//    	 Notificacion_item noti2 = new Notificacion_item(noti);
//    	 noti.getPanel_notificacion().as(VerticalLayout.class).add(noti1);
//    	 noti.getPanel_notificacion().as(VerticalLayout.class).add(noti2);
//    	 add(noti);
    	
    	 
//    	 Comentario com = new Comentario(null);
//    	 Comentario_item com1 = new Comentario_item(com);
//    	 Comentario_item com2 = new Comentario_item(com);
//    	 com.getPanelComentario().as(VerticalLayout.class).add(com1);
//    	 com.getPanelComentario().as(VerticalLayout.class).add(com2);
//    	 add(com);
//    	
    	 
//    	 ComentarioAdministrador comA = new ComentarioAdministrador(null);
//    	 ComentarioAdministrador_item comA1 = new ComentarioAdministrador_item(comA);
//    	 ComentarioAdministrador_item comA2 = new ComentarioAdministrador_item(comA);
//    	 comA.getPanelComentario().as(VerticalLayout.class).add(comA1);
//    	 comA.getPanelComentario().as(VerticalLayout.class).add(comA2);
//    	 add(comA);
    	
    	 
//    	 Comentarioajeno comAj = new Comentarioajeno(null);
//    	 Comentarioajeno_item comAj1 = new Comentarioajeno_item(comAj);
//    	 Comentarioajeno_item comAj2 = new Comentarioajeno_item(comAj);
//    	 comAj.getPanelComentario().as(VerticalLayout.class).add(comAj1);
//    	 comAj.getPanelComentario().as(VerticalLayout.class).add(comAj2);
//    	 add(comAj);
    	 
//    	 Hashtag has = new Hashtag(null);
//    	 Hashtag_item has1 = new Hashtag_item(has);
//    	 Hashtag_item has2 = new Hashtag_item(has);
//    	 has.getPanel_hashtag().as(VerticalLayout.class).add(has1);
//    	 has.getPanel_hashtag().as(VerticalLayout.class).add(has2);
//    	 add(has);
//    	 
//    	 HashtagAdministrador hasA = new HashtagAdministrador(null);
//    	 HashtagAdministrador_item hasA1 = new HashtagAdministrador_item(hasA);
//    	 HashtagAdministrador_item hasA2 = new HashtagAdministrador_item(hasA);
//    	 hasA.getPanel_hashtag().as(VerticalLayout.class).add(hasA1);
//    	 hasA.getPanel_hashtag().as(VerticalLayout.class).add(hasA2);
//    	 add(hasA);
//    	 
//    	 HashtagUsuarioregistrado hasU = new HashtagUsuarioregistrado(null);
//    	 HashtagUsuarioregistrado_item hasU1 = new HashtagUsuarioregistrado_item(hasU);
//    	 HashtagUsuarioregistrado_item hasU2 = new HashtagUsuarioregistrado_item(hasU);
//    	 hasU.getPanel_hashtag().as(VerticalLayout.class).add(hasU1);
//    	 hasU.getPanel_hashtag().as(VerticalLayout.class).add(hasU2);
//    	 add(hasU);
//    	 
//    	 Tweet tw = new Tweet((Vertweetsdeunhashtag) null);
//    	 Tweet_item tw1 = new Tweet_item(tw);
//    	 Tweet_item tw2 = new Tweet_item(tw);
//    	 tw.getPanelTweet().as(VerticalLayout.class).add(tw1);
//    	 tw.getPanelTweet().as(VerticalLayout.class).add(tw2);
//    	 add(tw);
//
//    	 TweetAdministrador twA = new TweetAdministrador((VertweetsdeunhashtagAdministrador) null);
//    	 TweetAdministrador_item twA1 = new TweetAdministrador_item(twA);
//    	 TweetAdministrador_item twA2 = new TweetAdministrador_item(twA);
//    	 twA.getPanelTweet().as(VerticalLayout.class).add(twA1);
//    	 twA.getPanelTweet().as(VerticalLayout.class).add(twA2);
//    	 add(twA);
//
//    	 Tweetajeno twAj = new Tweetajeno(null);
//    	 Tweetajeno_item twAj1 = new Tweetajeno_item(twAj);
//    	 Tweetajeno_item twAj2 = new Tweetajeno_item(twAj);
//    	 twAj.getPanelTweet().as(VerticalLayout.class).add(twAj1);
//    	 twAj.getPanelTweet().as(VerticalLayout.class).add(twAj2);
//    	 add(twAj);
//    	 
//    	 Tweetpropio twP = new Tweetpropio(null);
//    	 Tweetpropio_item twP1 = new Tweetpropio_item(twP);
//    	 Tweetpropio_item twP2 = new Tweetpropio_item(twP);
//    	 twP.getPanelTweet().as(VerticalLayout.class).add(twP1);
//    	 twP.getPanelTweet().as(VerticalLayout.class).add(twP2);
//    	 add(twP);
//
//    	 Usuario usu = new Usuario(null);
//    	 Usuario_item usu1 = new Usuario_item(usu);
//    	 Usuario_item usu2 = new Usuario_item(usu);
//    	 usu.getPanelUsuario().as(VerticalLayout.class).add(usu1);
//    	 usu.getPanelUsuario().as(VerticalLayout.class).add(usu2);
//    	 add(usu);
////    	 
//    	 UsuarioAdministrador usuA = new UsuarioAdministrador(null);
//    	 UsuarioAdministrador_item usuA1 = new UsuarioAdministrador_item(usuA);
//    	 UsuarioAdministrador_item usuA2 = new UsuarioAdministrador_item(usuA);
//    	 usuA.getPanelUsuario().as(VerticalLayout.class).add(usuA1);
//    	 usuA.getPanelUsuario().as(VerticalLayout.class).add(usuA2);
//    	 add(usuA);
//    	 
//    	 UsuarioUsuarioregistrado usuR = new UsuarioUsuarioregistrado(null);
//    	 UsuarioUsuarioregistrado_item usuR1 = new UsuarioUsuarioregistrado_item(usuR);
//    	 UsuarioUsuarioregistrado_item usuR2 = new UsuarioUsuarioregistrado_item(usuR);
//    	 usuR.getPanelUsuario().as(VerticalLayout.class).add(usuR1);
//    	 usuR.getPanelUsuario().as(VerticalLayout.class).add(usuR2);
//    	 add(usuR);
//----------------------- PRUEBAS LISTAS ------------------------------------//  
//    	Banearusuario banU = new Banearusuario((VerperfildeusuarioAdministrador)null);
//    	add(banU);
//    	Cerrarsesion cer = new Cerrarsesion(null);
//    	add(cer);
//    	Compartirtweet com = new Compartirtweet(null);
//    	add(com);
//    	Editarperfil ed = new Editarperfil(null);
//    	add(ed);
//    	Eliminarcuenta eli = new Eliminarcuenta(null);
//    	add(eli);
//    	Enviartweet env = new Enviartweet(null);
//    	add(env);
//    	IniciarconGoogle ini = new IniciarconGoogle(null);
//    	add(ini);
//    	Iniciarsesion inS = new Iniciarsesion(null);
//    	add(inS);
//    	Introducirnuevacontrasea inCon = new Introducirnuevacontrasea(null);
//    	add(inCon);
//    	Recuperarcontrasea rec = new Recuperarcontrasea(null);
//    	add(rec);
//    	Registrarse reg = new Registrarse(null);
//    	add(reg);
//    	Vercomentarios verC = new Vercomentarios(null);
//    	add(verC);
//    	VercomentariosAdministrador verA = new VercomentariosAdministrador(null);
//    	add(verA);
//    	VercomentariosUsuarioregistrado verU = new VercomentariosUsuarioregistrado(null);
//    	add(verU);
//    	Verhashtags ver = new Verhashtags((Invitado)null);
//    	add(ver);
//    	Verificaridentidad verf = new Verificaridentidad(null);
//    	add(verf);
//    	Vermuro verM = new Vermuro((Administrador)null);
//    	add(verM);
//    	VermuroAdministrador verMa= new VermuroAdministrador(null);
//    	add(verMa);
//    	Verpaneldenotificaciones verP = new Verpaneldenotificaciones(null);
//    	add(verP);
//    	Verperfil verP = new Verperfil((Tweet_item)null);
//    	add(verP);
//    	Verperfilajeno verAj = new Verperfilajeno(null);
//    	add(verAj);
//    	VerperfildeusuarioAdministrador verAd = new VerperfildeusuarioAdministrador(null);
//    	add(verAd);
//    	Verperfilpropio verP = new Verperfilpropio(null);
//    	add(verP);
//    	Vertweetsdeunhashtag verH = new Vertweetsdeunhashtag((Hashtag_item)null);
//    	add(verH);
//    	Verusuarios verU = new Verusuarios((Invitado)null);
//    	add(verU);
    	
    	
    }
    
    public static class Pantalla {
    	public static VerticalLayout MainView;
    	public static Component Anterior;
    }

}
