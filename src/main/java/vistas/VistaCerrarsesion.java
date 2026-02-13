package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.button.Button;

@Tag("vista-cerrarsesion")
@JsModule("./views/vista-cerrarsesion.ts")
public class VistaCerrarsesion extends LitTemplate {

	@Id("cerrarSesionB")
	private Button cerrarSesionB;
	@Id("cancelarB ")
	private Button cancelarB;
	public VistaCerrarsesion() {
        // You can initialise any data required for the connected UI components here.
    }

	public Button getCancelarB() {
		return cancelarB;
	}

	public void setCancelarB(Button cancelarB) {
		this.cancelarB = cancelarB;
	}

	public Button getCerrarSesionB() {
		return cerrarSesionB;
	}
	public void setCerrarSesionB(Button cerrarSesionB) {
		this.cerrarSesionB = cerrarSesionB;
	}
	

}