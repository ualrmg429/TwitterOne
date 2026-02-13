package interfaz;

import vistas.VistaVermuro;

public class Vermuro extends VistaVermuro{
	// private Label _tituloMuroL;
	public Administrador _administrador; 
	public Usuarioregistrado _usuarioregistrado;
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;
	
	public Vermuro(Administrador _administrador) {
		this._administrador = _administrador;
	}
	public Vermuro(VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador) {
		this._verperfildeusuarioAdministrador = _verperfildeusuarioAdministrador;
	}
	
	public Vermuro(Usuarioregistrado _usuarioregistrado) {
		this._usuarioregistrado = _usuarioregistrado;
	}
}