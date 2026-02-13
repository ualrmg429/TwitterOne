package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-administrador")
@JsModule("./views/vista-administrador.ts")
public class VistaAdministrador extends LitTemplate {

    @Id("logoI")
	private Image logoI;
    @Id("muroAdministradorB")
	private Button muroAdministradorB;
	@Id("verUsuariosB")
	private Button verUsuariosB;
	@Id("verHashtagsB")
	private Button verHashtagsB;
	@Id("cerrarSesionB_Administrador")
	private Button cerrarSesionB_Administrador;
	@Id("verUsuariosB2")
	private Button verUsuariosB2;
	@Id("verHashtagsB2")
	private Button verHashtagsB2;
	@Id("verMuroB2")
	private Button verMuroB2;
	@Id("panelIzquierdoAdministrador")
	private VerticalLayout panelIzquierdoAdministrador;
	@Id("presentacionAdministradorLayout")
	private VerticalLayout presentacionAdministradorLayout;
	@Id("hueco")
	private HorizontalLayout hueco;
	public VistaAdministrador() {
        // You can initialise any data required for the connected UI components here.
    }
	public Image getLogoI() {
		return logoI;
	}
	public void setLogoI(Image logoI) {
		this.logoI = logoI;
	}
	public Button getMuroAdministradorB() {
		return muroAdministradorB;
	}
	public void setMuroAdministradorB(Button muroAdministradorB) {
		this.muroAdministradorB = muroAdministradorB;
	}
	public Button getVerUsuariosB() {
		return verUsuariosB;
	}
	public void setVerUsuariosB(Button verUsuariosB) {
		this.verUsuariosB = verUsuariosB;
	}
	public Button getVerHashtagsB() {
		return verHashtagsB;
	}
	public void setVerHashtagsB(Button verHashtagsB) {
		this.verHashtagsB = verHashtagsB;
	}
	public Button getCerrarSesionB_Administrador() {
		return cerrarSesionB_Administrador;
	}
	public void setCerrarSesionB_Administrador(Button cerrarSesionB_Administrador) {
		this.cerrarSesionB_Administrador = cerrarSesionB_Administrador;
	}
	public Button getVerUsuariosB2() {
		return verUsuariosB2;
	}
	public void setVerUsuariosB2(Button verUsuariosB2) {
		this.verUsuariosB2 = verUsuariosB2;
	}
	public Button getVerHashtagsB2() {
		return verHashtagsB2;
	}
	public void setVerHashtagsB2(Button verHashtagsB2) {
		this.verHashtagsB2 = verHashtagsB2;
	}
	public Button getVerMuroB2() {
		return verMuroB2;
	}
	public void setVerMuroB2(Button verMuroB2) {
		this.verMuroB2 = verMuroB2;
	}
	public VerticalLayout getPanelIzquierdoAdministrador() {
		return panelIzquierdoAdministrador;
	}
	public void setPanelIzquierdoAdministrador(VerticalLayout panelIzquierdoAdministrador) {
		this.panelIzquierdoAdministrador = panelIzquierdoAdministrador;
	}
	public VerticalLayout getPresentacionAdministradorLayout() {
		return presentacionAdministradorLayout;
	}
	public void setPresentacionAdministradorLayout(VerticalLayout presentacionAdministradorLayout) {
		this.presentacionAdministradorLayout = presentacionAdministradorLayout;
	}
	public HorizontalLayout getHueco() {
		return hueco;
	}
	public void setHueco(HorizontalLayout hueco) {
		this.hueco = hueco;
	}

	
	

}