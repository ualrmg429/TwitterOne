package interfaz;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.SecureRandom;

import interfaz.Correo;
import vistas.VistaIntroducircodigoconfirmacion;

public class Introducircodigoconfirmacion extends VistaIntroducircodigoconfirmacion{
	// private TextField _codigoTF;
	public Correo _correo;
	
	protected String codigoGenerado;
	protected String correoDestino;

	public boolean Validarcodigo(String codigoIngresado) {
		return codigoIngresado != null && codigoIngresado.equals(codigoGenerado);
	}

	public void Enviarcodigo() {
		if (correoDestino == null || codigoGenerado == null) {
			System.err.println("Faltan datos para enviar el código.");
			return;
		}
		
		Correo correo = new Correo();
		
		try {
			correo.Enviarcodigo(correoDestino, codigoGenerado);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String generarCodigoAleatorio() {
		StringBuilder codigo = new StringBuilder();
		SecureRandom random = new SecureRandom();
		
		for(int i = 0; i < 6; i++) {
			int digito = random.nextInt(10);
			codigo.append(digito);
		}
		
		return codigo.toString();
	}
}
