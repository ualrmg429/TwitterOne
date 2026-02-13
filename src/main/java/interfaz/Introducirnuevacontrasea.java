package interfaz;

import basededatos.iUsuarioregistrado;
import basededatos.BDPrincipal;

public class Introducirnuevacontrasea extends Introducircodigoconfirmacion {
	/*
	private TextField _nuevaContrasenaTF;
	private Button _siguienteNuevaContrasena;
	private Label _introduzcaContrasenia;
	private Button _haciaAtrasB_IntroducirNuevaContrasea;
	*/
	public Recuperarcontrasea _recuperarcontrasea;
	private iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public boolean Validarcontrasea() {
		String password = this.getNuevaContraseniaTF().getValue();
		if (password == null || password.length() < 8 || password.length() > 14) {
            return false;
        }

        boolean tieneMayuscula = password.matches(".*[A-Z].*");
        boolean tieneMinuscula = password.matches(".*[a-z].*");
        boolean tieneEspecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");

        return tieneMayuscula && tieneMinuscula && tieneEspecial;
	}
	
	public Introducirnuevacontrasea(Recuperarcontrasea _recuperarcontrasea) {
		this._recuperarcontrasea = _recuperarcontrasea;
		this.getVerificarIdentidadLayout().setVisible(false);
		
		this.correoDestino = this._recuperarcontrasea.getCorreoRecuperarContTF().getValue();
		this.codigoGenerado = generarCodigoAleatorio();
		Enviarcodigo();
		
		this.getHaciaAtrasB().addClickListener(event -> {
			this._recuperarcontrasea._iniciarsesion._nologueado.MainView.removeAll();
			this._recuperarcontrasea._iniciarsesion._nologueado.MainView.add(this._recuperarcontrasea);
		});
		this.getSiguienteNuevaContraseniaB().addClickListener(event -> {
			
			if(Validarcodigo(codigoGenerado)) {
				if(Validarcontrasea()) {
					this._iUsuarioregistrado.editarPerfil
					("", "", "", "", "",this._recuperarcontrasea.usu.getId_autenticado(), 
							this.getNuevaContraseniaTF().getValue());
					this._recuperarcontrasea._iniciarsesion._nologueado.MainView.removeAll();
					this._recuperarcontrasea._iniciarsesion._nologueado.MainView.add
					(new Usuarionoregistrado(this._recuperarcontrasea._iniciarsesion._nologueado.MainView));
				} else {
					this.getNuevaContraseniaTF().setErrorMessage("Contraseña no válida");
				}
			} else {
				this.getCodigoContraseniaTF().setErrorMessage("CÓDIGO INCORRECTO");
			}
			
		});

	}
}