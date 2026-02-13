package interfaz;

import vistas.VistaCerrarsesion;

public class Cerrarsesion extends VistaCerrarsesion{
	
	/*
	private Label _deseaCerrarL;
	private Label _volverIniciarL;
	private Button _cerrarSesionB;
	private Button _cancelarCerrarB;
	*/
	public Usuarioregistrado _usuarioregistrado;
	public Cerrarsesion(Usuarioregistrado usuarioregistrado){
		_usuarioregistrado = usuarioregistrado;
		
		// componentes dinámicos
		this.getCancelarB().addClickListener(event -> {
			this._usuarioregistrado.MainView.removeAll();
			this._usuarioregistrado.MainView.add(this._usuarioregistrado);
		});
		
		this.getCerrarSesionB().addClickListener(event -> {
			this._usuarioregistrado.MainView.removeAll();
			Usuarionoregistrado unr = new Usuarionoregistrado(this._usuarioregistrado.MainView);
			this._usuarioregistrado.MainView.add(unr);
		});
	}
	
}