import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/vaadin-icons';
import '@vaadin/vaadin-icons';  const icon = document.createElement('vaadin-icon'); icon.setAttribute('icon', 'icons/home-icon.svg');
import '@vaadin/vaadin-ordered-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-administrador')
export class VistaAdministrador extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html`
<vaadin-horizontal-layout class="content" style="width: 100%; height: 100%; position:absolute; align-items: stretch;">
 <vaadin-vertical-layout theme="spacing" style="width: 20%; align-self: center; height: 100%;" id="vaadinVerticalLayout">
  <vaadin-vertical-layout style="width: 100%; flex-direction: column; align-self: center; align-items: center; justify-content: flex-start; padding-top: var(--lumo-space-l); height: 100%;" theme="spacing-s" id="panelIzquierdoAdministrador">
   <img style="height: 10%;" src="img/MiLogo.jpg" id="logoI">
   <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="muroAdministradorB">
    <iron-icon slot="prefix" icon="vaadin:home"></iron-icon>Muro 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="verUsuariosB">
    <iron-icon icon="lumo:user" slot="prefix"></iron-icon>Usuarios 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="verHashtagsB">
    <iron-icon icon="lumo:arrow-up" slot="prefix"></iron-icon>Tendencia 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; justify-content: left;" tabindex="0" id="cerrarSesionB_Administrador">
    <iron-icon icon="lumo:arrow-left" slot="prefix"></iron-icon>Cerrar sesión 
   </vaadin-button>
   <label id="AdministradorL">Administrador</label>
  </vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-horizontal-layout id="hueco" style="flex-grow: 0; height: 100%; width: 60%; flex-shrink: 1; position: relative;">
  <vaadin-vertical-layout theme="spacing" style="width: 100%; align-items: center; margin-top: var(--lumo-space-xl); flex-grow: 0; flex-shrink: 1; height: 100%;" id="presentacionAdministradorLayout">
   <h1 id="inicioAdministradorL">Comience la revisión</h1>
   <vaadin-horizontal-layout theme="spacing">
    <vaadin-button style="color: black;" tabindex="0" id="verUsuariosB2">
     <iron-icon icon="lumo:user"></iron-icon> Usuarios 
    </vaadin-button>
    <vaadin-button style="color:black;" tabindex="0" id="verHashtagsB2">
     <iron-icon icon="lumo:arrow-up"></iron-icon> Tendencia 
    </vaadin-button>
   </vaadin-horizontal-layout>
   <vaadin-button style="color: black;" tabindex="0" id="verMuroB2">
    <iron-icon icon="vaadin:home"></iron-icon>Muro 
   </vaadin-button>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout style="width: 20%; height: 100%;"></vaadin-vertical-layout>
</vaadin-horizontal-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
