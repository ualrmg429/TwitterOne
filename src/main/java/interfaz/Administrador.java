package interfaz;

import vistas.VistaAdministrador;
import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import basededatos.BDPrincipal;
import basededatos.iAdministrador;


// import basededatos.iAdministrador;

public class Administrador extends VistaAdministrador{
	
	
	/*
	private event _cerrarsesionAdministrador;
	private Button _verUsuariosB;
	private Button _verHashtagsB;
	private Button _verMuroB;
	private Button _verMuro2B;
	private Button _verUsuarios2B;
	private Button _verTendencia2B;
	private Imagen _iconoAppI_Administrador;
	private Label _administradorL;
	private Label _comienceLaRevisionL;
	*/
	
	public iAdministrador _iAdministrador = new BDPrincipal();
	
	public VerhashtagsAdministrador _verhashtagsAdministrador;
	public VermuroAdministrador _vermuroAdministrador;
	public VerusuariosAdministrador _verusuariosAdministrador;
	public basededatos.Administrador a;
	
	MainView MainView;
	public Administrador(MainView MainView, basededatos.Administrador a) {
		this.MainView = MainView;
		this.a = a; // bd
		huecoAdministrador.Hueco = this.getHueco();
		
		// componentes dinámicos
		this.getMuroAdministradorB().addClickListener(event -> VermuroAdministrador());
		this.getVerMuroB2().addClickListener(event -> VermuroAdministrador());
		this.getVerUsuariosB().addClickListener(event -> VerusuariosAdministrador());
		this.getVerUsuariosB2().addClickListener(event -> VerusuariosAdministrador());
		this.getVerHashtagsB().addClickListener(event -> VerhashtagsAdministrador());
		this.getVerHashtagsB2().addClickListener(event -> VerhashtagsAdministrador());
		this.getCerrarSesionB_Administrador().addClickListener(event -> CerrarsesinAdministrador());
		
	}
	
	public void VerhashtagsAdministrador() {
		this._verhashtagsAdministrador = new VerhashtagsAdministrador(this);
		this.getHueco().removeAll();
		this.getHueco().add(this._verhashtagsAdministrador);
	}

	public void VermuroAdministrador() {
		this._vermuroAdministrador = new VermuroAdministrador(this);
		this.getHueco().removeAll();
		this.getHueco().add(this._vermuroAdministrador);
	}

	public void CerrarsesinAdministrador() {
		MainView.removeAll();
		MainView.add(new Usuarionoregistrado(MainView));
	}

	public void VerusuariosAdministrador() {
		this._verusuariosAdministrador = new VerusuariosAdministrador(this);
		this.getHueco().removeAll();
		this.getHueco().add(this._verusuariosAdministrador);
	}
	public static class huecoAdministrador{
		public static HorizontalLayout Hueco;
		public static Component Anterior;
		
	}
}