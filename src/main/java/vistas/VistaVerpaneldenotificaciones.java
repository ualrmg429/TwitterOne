package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-verpaneldenotificaciones")
@JsModule("./views/vista-verpaneldenotificaciones.ts")
public class VistaVerpaneldenotificaciones extends LitTemplate {

    @Id("seguidoresB")
	private Button seguidoresB;
	@Id("mencionesB")
	private Button mencionesB;
	@Id("retweetsB")
	private Button retweetsB;
	@Id("todasB")
	private Button todasB;
	@Id("notificacionesTitulo")
	private H1 notificacionesTitulo;
	@Id("listaNotificaciones")
	private Element listaNotificaciones;

	public VistaVerpaneldenotificaciones() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getSeguidoresB() {
		return seguidoresB;
	}

	public void setSeguidoresB(Button seguidoresB) {
		this.seguidoresB = seguidoresB;
	}

	public Button getMencionesB() {
		return mencionesB;
	}

	public void setMencionesB(Button mencionesB) {
		this.mencionesB = mencionesB;
	}

	public Button getRetweetsB() {
		return retweetsB;
	}

	public void setRetweetsB(Button retweetsB) {
		this.retweetsB = retweetsB;
	}

	public Button getTodasB() {
		return todasB;
	}

	public void setTodasB(Button todasB) {
		this.todasB = todasB;
	}

	public H1 getNotificacionesTitulo() {
		return notificacionesTitulo;
	}

	public void setNotificacionesTitulo(H1 notificacionesTitulo) {
		this.notificacionesTitulo = notificacionesTitulo;
	}

	public Element getListaNotificaciones() {
		return listaNotificaciones;
	}

	public void setListaNotificaciones(Element listaNotificaciones) {
		this.listaNotificaciones = listaNotificaciones;
	}
	
	
	

}