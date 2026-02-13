package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-vernotificaciones")
@JsModule("./views/vista-vernotificaciones.ts")
public class VistaVernotificaciones extends LitTemplate {

    @Id("listaNotificaciones")
	private Element listaNotificaciones;
	@Id("panelNotificaciones")
	private Element panelNotificaciones;
	@Id("notificacionesTitulo")
	private H1 notificacionesTitulo;

	public VistaVernotificaciones() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getListaNotificaciones() {
		return listaNotificaciones;
	}

	public void setListaNotificaciones(Element listaNotificaciones) {
		this.listaNotificaciones = listaNotificaciones;
	}

	public Element getPanelNotificaciones() {
		return panelNotificaciones;
	}

	public void setPanelNotificaciones(Element panelNotificaciones) {
		this.panelNotificaciones = panelNotificaciones;
	}

	public H1 getNotificacionesTitulo() {
		return notificacionesTitulo;
	}

	public void setNotificacionesTitulo(H1 notificacionesTitulo) {
		this.notificacionesTitulo = notificacionesTitulo;
	}

}