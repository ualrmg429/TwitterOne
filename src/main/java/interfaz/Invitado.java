package interfaz;

import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Element;

import basededatos.iInvitado;
// import basededatos.iInvitado;


public class Invitado extends Nologueado {
	/*
	private Button _inicioInvitadoB;
	private Button _iniciarSesionB_UsuarioInvitado;
	private Button _registrarseB;
	private Button _verUsuariosB;
	private Button _verHashtagsB;
	private Label _inicioInvitadoL;
	private Button _verUsuarioB2;
	private Button _verHashtagsB2;
	private Label _invitadoL;
	private Imagen _iconoI_Invitado;
	*/
	
	public iInvitado _iInvitado;
	
	public Verusuarios _verusuarios;
	public Verhashtags _verhashtags;


	public Invitado(MainView MainView) {
		super(MainView);
		huecoInvitado.Hueco = this.getHueco();

		this.getHuecoDerecho().setVisible(true);
		this.getMenuNoRegistradoLayout().setVisible(false);
		this.getIconoPajaroLayout().setVisible(false);
		this.getIniciarSesionB_UsuarioInvitado().addClickListener(event -> Iniciarsesion());
		this.getRegistrarseB().addClickListener(event -> Registrarse());
		this.getVerUsuariosB().addClickListener(event -> Verusuarios());
		this.getVerUsuariosB2().addClickListener(event -> Verusuarios());
		this.getVerHashtagsB().addClickListener(event -> Verhashtags());
		this.getVerHashtagsB2().addClickListener(event -> Verhashtags());
		this.getInicioInvitadoB().addClickListener(event -> Inicio());

	}
	
	public void Verusuarios() {
		this._verusuarios = new Verusuarios(this);
		
		this.getHueco().as(VerticalLayout.class).removeAll();
//		this.getHuecoDerecho().setVisible(false);
		this.getHueco().as(VerticalLayout.class).add(this._verusuarios);;
//		MainView.removeAll();
//		MainView.add(this._verusuarios);
	}

	public void Verhashtags() {
		this._verhashtags = new Verhashtags(this);
		this.getHueco().as(VerticalLayout.class).removeAll();
		this.getHueco().as(VerticalLayout.class).add(this._verhashtags);
	}
	
	public void Inicio() {
		MainView.removeAll();
		MainView.add(new Invitado(MainView));
		
	}
	public static class huecoInvitado{
		public static Element Hueco;
		public static Component Anterior;
		
	}
}