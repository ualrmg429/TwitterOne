package interfaz;

import org.vaadin.twitterone.MainView;

import basededatos.BDPrincipal;
import basededatos.iNologueado;
import vistas.VistaNologueado;

// import basededatos.iNologueado;

public class Nologueado extends VistaNologueado{
	public iNologueado _iNologueado = new BDPrincipal();
	public Iniciarsesion _iniciarsesion;
	public Registrarse _registrarse;
	MainView MainView;
	
	
	public Nologueado(MainView MainView) {
		this.MainView = MainView;
		this.getCrearCuentaB().addClickListener(event -> Registrarse());
		this.getIniciarSesionB_UsuarioNoRegistrado().addClickListener(event -> Iniciarsesion());
	}
	
	public void Iniciarsesion() {
		this._iniciarsesion = new Iniciarsesion(this);
		MainView.removeAll();
		MainView.add(this._iniciarsesion);
	}

	public void Registrarse() {
		this._registrarse = new Registrarse(this);
		MainView.removeAll();
		MainView.add(this._registrarse);
	}
}