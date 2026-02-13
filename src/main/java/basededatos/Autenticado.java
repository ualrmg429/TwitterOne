/**
 * "Visual Paradigm: DO NOT MODIFY THIS FILE!"
 * 
 * This is an automatic generated file. It will be regenerated every time 
 * you generate persistence class.
 * 
 * Modifying its content may cause the program not work, or your work may lost.
 */

/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package basededatos;

import java.io.Serializable;
import javax.persistence.*;
@Entity
@org.hibernate.annotations.Proxy(lazy=false)
@Table(name="Autenticado")
@Inheritance(strategy=InheritanceType.JOINED)
public class Autenticado implements Serializable {
	public Autenticado() {
	}
	
	@Column(name="Id_autenticado", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="BASEDEDATOS_AUTENTICADO_ID_AUTENTICADO_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="BASEDEDATOS_AUTENTICADO_ID_AUTENTICADO_GENERATOR", strategy="native")	
	private int id_autenticado;
	
	@Column(name="Contrasena", nullable=true, length=255)	
	private String contrasena;
	
	@Column(name="Correo", nullable=true, length=255)	
	private String correo;
	
	private void setId_autenticado(int value) {
		this.id_autenticado = value;
	}
	
	public int getId_autenticado() {
		return id_autenticado;
	}
	
	public int getORMID() {
		return getId_autenticado();
	}
	
	public void setContrasena(String value) {
		this.contrasena = value;
	}
	
	public String getContrasena() {
		return contrasena;
	}
	
	public void setCorreo(String value) {
		this.correo = value;
	}
	
	public String getCorreo() {
		return correo;
	}
	
	public String toString() {
		return String.valueOf(getId_autenticado());
	}
	
}
