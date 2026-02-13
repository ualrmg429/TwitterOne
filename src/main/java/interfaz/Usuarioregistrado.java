package interfaz;

import org.vaadin.twitterone.AppConstants;
import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import basededatos.iUsuarioregistrado;
import vistas.VistaUsuarioregistrado;
import basededatos.iInvitado;
import basededatos.BDPrincipal;


public class Usuarioregistrado extends VistaUsuarioregistrado{
	/*
	private Button _inicioRegistradoB;
	private Button _verUsuariosRegistradoB;
	private Button _verHashtagsRegistradoB;
	private Button _verNotificacionesB;
	private Bu_tton _verPerfilB;
	private Label _nickInicioRegistradoL;
	private Label _nombreIncioRegistradoL;
	private Button _cerrarSesionRegistradoB;
	private Button _enviarTweetB;
	private Imagen _iconoI_UsuarioRegistrado;
	*/
	
	public iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public VermuroUsuarioregistrado _vermuroUsuarioregistrado;
	public Verpaneldenotificaciones _verpaneldenotificaciones;
	// public Verpostpropios _verpostpropios; Esta clase ya no existe
	public Cerrarsesion _cerrarsesion;
	public VerusuariosUsuarioregistrado _verusuariosUsuarioregistrado;
	public VerhashtagsUsuarioregistrado _verhashtagsUsuarioregistrado;
	public Enviartweet _enviartweet;
	public Verperfilpropio _verperfilpropio;
	public basededatos.Usuario u = new basededatos.Usuario();
	
	protected iInvitado _iInvitado = new BDPrincipal();
	
	MainView MainView;
	public Usuarioregistrado(MainView MainView, basededatos.Usuario u) {
		huecoUsuarioRegistrado.instancia = this;
		this.MainView = MainView;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(u.getId_autenticado()); 
		
		// base de datos
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		img.setWidth("100%");
		img.setHeight("auto");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
		
			
		this.getNombreUsuario().setText("@" + u.getNombre_usuario());
		
		// componente fijo
		VermuroUsuarioregistrado(); 
		
		// componentes dinámicos
		this.getMuroUsuarioB().addClickListener(event -> VermuroUsuarioregistrado()); 
		this.getVerNotificacionesB().addClickListener(event -> Verpaneldenotificaciones()); 
		this.getCerrarSesionB_Usuario().addClickListener(event -> Cerrarsesion()); 
		this.getVerUsuariosB().addClickListener(event -> VerusuariosUsuarioregistrado());
		this.getVerHashtagsB().addClickListener(event -> VerhashtagsUsuarioregistrado());
		this.getPostearB().addClickListener(event -> Enviartweet());
		this.getVerPerfilB().addClickListener(event -> Verperfilpropio());
		this.getUsuarioL().addClickListener(event -> Verperfilpropio());
	}
	
	public void VermuroUsuarioregistrado() {
		this._vermuroUsuarioregistrado = new VermuroUsuarioregistrado(this);
		this.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this.getOtroCasoLayout().as(VerticalLayout.class).add(this._vermuroUsuarioregistrado);
	}

	public void Verpaneldenotificaciones() {
		this._verpaneldenotificaciones = new Verpaneldenotificaciones(this);
		this.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this.getOtroCasoLayout().as(VerticalLayout.class).add(this._verpaneldenotificaciones);
	}

	public void Cerrarsesion() {
		this._cerrarsesion = new Cerrarsesion(this);
		this.MainView.removeAll();
		MainView.add(this._cerrarsesion);
	}

	public void VerusuariosUsuarioregistrado() {
		this._verusuariosUsuarioregistrado = new VerusuariosUsuarioregistrado(this);
		this.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this.getOtroCasoLayout().as(VerticalLayout.class).add(this._verusuariosUsuarioregistrado);
	}

	public void VerhashtagsUsuarioregistrado() {
		this._verhashtagsUsuarioregistrado = new VerhashtagsUsuarioregistrado(this);
		this.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this.getOtroCasoLayout().as(VerticalLayout.class).add(this._verhashtagsUsuarioregistrado);
	}

	public void Enviartweet() {
		this._enviartweet = new Enviartweet(this);
		this.MainView.removeAll();
		MainView.add(this._enviartweet);
	}

	public void Verperfilpropio() {
		this._verperfilpropio = new Verperfilpropio(this);
		this.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this.getOtroCasoLayout().as(VerticalLayout.class).add(this._verperfilpropio);
	}
	
	/**
	 * La clase huecoUsuarioRegistrado
	 * 
	 * Esta clase sirve como generalización a la solución que se realiza
	 * solo sobre el MainView. Proporcionada por Jesús tras preguntar
	 * por el caso.
	 */
	public static class huecoUsuarioRegistrado{
		   public static Usuarioregistrado instancia;
		   public static Component Anterior; //Hace falta siempre para volver a donde estoy
	}
	
}