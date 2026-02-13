package interfaz;

import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class UsuarioAdministrador_item extends Usuario_item {
	// private event _eliminarusuario;
	// private Button _banearUsuarioListaB;
	public UsuarioAdministrador _usuarioAdministrador;
	// public VerpostsAdministrador _verpostsAdministrador; Esta clase ya no existe
	public Banearusuario _banearusuario;
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;

	public UsuarioAdministrador_item(UsuarioAdministrador _usuarioAdministrador, basededatos.Usuario usu) {
		super(_usuarioAdministrador, usu);
		this._usuarioAdministrador = _usuarioAdministrador;
		this.usu = usu;		this.getUsuarioLayout().addClickListener(event -> VerperfildeusuarioAdministrador());
		this.getEliminarusuario().addClickListener(event -> Eliminarusuario());
		this.getBanearUsuarioListaB().addClickListener(event -> Banearusuario());
	}
	
	public void Eliminarusuario() {
		this.getUsuario().as(VerticalLayout.class).removeAll();
		this._usuarioAdministrador._item.remove(this);
		this._usuarioAdministrador._verusuariosAdministrador._administrador._iAdministrador.eliminarUsuario(this.usu.getId_autenticado());
	}

	public void VerperfildeusuarioAdministrador() {
		_verperfildeusuarioAdministrador = new VerperfildeusuarioAdministrador(this);
		this._usuarioAdministrador._verusuariosAdministrador._administrador.getHueco().removeAll();
		this._usuarioAdministrador._verusuariosAdministrador._administrador.getHueco().add(_verperfildeusuarioAdministrador);
	}

	public void Banearusuario() {
		this._banearusuario = new Banearusuario(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._banearusuario);
	}
}