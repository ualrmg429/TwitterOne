import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/password-field/src/vaadin-password-field.js';

@customElement('vista-iniciarsesion')
export class VistaIniciarsesion extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 15%; justify-content: center;">
  <h1 id="iniciarSesionTituloL" style="align-self: center;">Inicia sesión</h1>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 85%;">
  <vaadin-vertical-layout theme="spacing" style="width: 100%; align-items: center; height: 35%; margin-bottom: var(--lumo-space-l);">
   <vaadin-text-field label="Nombre de usuario o correo electrónico" id="nickInicioSesionTF" style="width: 50%;" type="text"></vaadin-text-field>
   <vaadin-password-field label="Contraseña" value="secret1" id="contrasenaInicioSesionTF" style="width: 50%;" type="password"></vaadin-password-field>
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; justify-content: center;">
    <vaadin-button id="haciaAtrasB_IniciaSesion" style="width: 20%; align-self: center; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
      Cancelar 
     <iron-icon icon="lumo:arrow-left" slot="prefix"></iron-icon>
    </vaadin-button>
    <vaadin-button id="siguienteB_IniciarSesion" style="width: 20%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
     <iron-icon icon="lumo:arrow-right" slot="suffix"></iron-icon>Siguiente 
    </vaadin-button>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="height: 65%; width: 60%; border-top: 1px solid #1DA1F2; align-self: center; align-items: center; margin-top: var(--lumo-space-m);">
   <label style="align-self: center; margin-top: var(--lumo-space-m);">¿Olvidaste tu contraseña? </label>
   <vaadin-button id="recuperarContrasenaB" style="width: 35%; color: white; background-color: #FF9500; flex-shrink: 1; border-radius: 15px;" tabindex="0">
     Recuper contraseña 
   </vaadin-button>
  </vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="recuperarContrasenaLayout" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
