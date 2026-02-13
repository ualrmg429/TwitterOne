package interfaz;

import com.vaadin.flow.component.notification.Notification;

import basededatos.BDPrincipal;
import basededatos.iNologueado;
import basededatos.Usuario;

public class Verificaridentidad extends Introducircodigoconfirmacion {
	/*
	private Label _introduzcaCodL;
	private Label _avisoEnvioCodL;
	private Button _reenviarCodigo;
	private Button _verificarRegistro;
	private Button _haciaAtrasB_VerificarIdentidad;
	private Label _crearCuentaTituloL_VerificarIdentidad;
	*/
	public Registrarse _registrarse;
	
	public Verificaridentidad(Registrarse _registrarse) {
		this._registrarse = _registrarse;
		
		this.correoDestino = this._registrarse._correo;
		this.codigoGenerado = generarCodigoAleatorio();
		
		Enviarcodigo(); // manda al correoDestino el codigoGenerado
		
		this.getIntroducirNuevacontrasenaLayout().setVisible(false);
				
		this.getHaciaAtrasB().addClickListener(event -> {
			this._registrarse._nologueado.MainView.removeAll();
			this._registrarse._nologueado.MainView.add(this._registrarse);
		});	
		
		this.getReenviarCodigoB().addClickListener(event -> {
			this.codigoGenerado = generarCodigoAleatorio();
			Enviarcodigo(); // Vuelve a enviar al mismo correo con un nuevo código
			Notification.show("Se ha enviado un nuevo código");
			
		});
		
		
		this.getVerificarRegistroB().addClickListener(event -> {
			String codigoIngresado = this.getCodigoIdentidadTF().getValue(); // codigo introducido
			
			iNologueado _iNologueado = new BDPrincipal();
			if(Validarcodigo(codigoIngresado)) { // registra al usuario si el codigo es correcto
				Usuario nuevoUsuario = _iNologueado.registrar(_registrarse._nick, 
						_registrarse._usuario, _registrarse._imagenPerfil, _registrarse._fondoPerfil, 
						_registrarse._correo, _registrarse._contrasena, _registrarse._contrasena2, _registrarse._descripcion);
				
				if(nuevoUsuario != null) {
					this._registrarse._nologueado.MainView.removeAll();
					this._registrarse._nologueado.MainView.add(new Usuarioregistrado(this._registrarse._nologueado.MainView, nuevoUsuario));
				} else {
					Notification.show("No se pudo registrar al usuario");
				}
				
				
			} else {
				this.getCodigoIdentidadTF().setErrorMessage("Código incorrecto");
			}
			
			
		});
	}
	
	
}