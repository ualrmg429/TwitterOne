package interfaz;

import vistas.VistaRecuperarcontrasea;
import basededatos.iInvitado;
import basededatos.BDPrincipal;

public class Recuperarcontrasea extends VistaRecuperarcontrasea{
	/*
	private Label _recuperarContrasenaL;
	private TextField _correoRecuperarContTF;
	private Button _siguienteRecuperarContB;
	private Button _haciaAtrasB_Recuperarcontrasea;
	*/
	public Iniciarsesion _iniciarsesion;
	public Introducirnuevacontrasea _introducirnuevacontrasea;
	private iInvitado _iInvitado = new BDPrincipal();
	public basededatos.Usuario usu = null; 

	public Recuperarcontrasea(Iniciarsesion _iniciarsesion) {
		this._iniciarsesion = _iniciarsesion;
		this.getIntroducirNuevaContrasenaLayout().setVisible(false);
		this.getHaciaAtrasB_Recuperarcontrasea().addClickListener(event -> {
			this._iniciarsesion._nologueado.MainView.removeAll();
			this._iniciarsesion._nologueado.MainView.add(this._iniciarsesion);
		});
		this.getSiguienteRecuperarContB().addClickListener(event -> Introducirnuevacontrasea());
	}
	
	public void Introducirnuevacontrasea() {
		_introducirnuevacontrasea = new Introducirnuevacontrasea(this);
		this.usu = this._iInvitado.obtenerUsuarioPorCorreo(this.getCorreoRecuperarContTF().getValue());
		if(usu != null) {
			this._iniciarsesion._nologueado.MainView.removeAll();
			this._iniciarsesion._nologueado.MainView.add(_introducirnuevacontrasea);
		} else {
			this.getCorreoRecuperarContTF().setErrorMessage("No existe usuario con este correo");
		}
		
		
	}
	
	
}