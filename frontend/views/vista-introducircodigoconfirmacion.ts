import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/password-field/src/vaadin-password-field.js';

@customElement('vista-introducircodigoconfirmacion')
export class VistaIntroducircodigoconfirmacion extends LitElement {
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
 <vaadin-vertical-layout theme="spacing-l" id="introducirNuevacontrasenaLayout" style="width: 100%; height: 80%;">
  <h1 id="introduzcaContrasenia" style="align-self: center;">Introduzca la nueva contraseña</h1>
  <vaadin-text-field id="codigoContraseniaTF" style="align-self: center; width: 50%;" type="text" label="Código recibido"></vaadin-text-field>
  <vaadin-password-field label="Nueva contraseña" id="nuevaContraseniaTF" style="width: 50%; align-self: center;" type="password"></vaadin-password-field>
  <vaadin-button id="siguienteNuevaContraseniaB" style="width: 30%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
   <iron-icon icon="lumo:arrow-right" slot="suffix"></iron-icon>Siguiente 
  </vaadin-button>
 </vaadin-vertical-layout>
 <vaadin-horizontal-layout theme="spacing" id="verificarIdentidadLayout" style="width: 100%; height: 80%; align-items: center; justify-content: center;">
  <vaadin-vertical-layout theme="spacing" style="width: 80%; background-color: #F5F8FA; height: 80%; justify-content: center; align-items: center;">
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%;"></vaadin-horizontal-layout>
   <vaadin-vertical-layout theme="spacing" style="align-items: center; width: 100%; height: 40%;">
    <label id="avisoEnvioCodL">Se ha enviado un código de verificación a tu correo electrónico</label>
    <label id="introduzcaCodL" style="font-weight: bold; font-size: 24px;">Introduzca el código</label>
    <vaadin-text-field label="" id="codigoIdentidadTF" style="width: 50%;" type="text"></vaadin-text-field>
   </vaadin-vertical-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 40%; justify-content: center;">
    <vaadin-button id="reenviarCodigoB" style="width: 25%; color: white; background-color: #FF9500" tabindex="0">
      Reenviar código 
    </vaadin-button>
    <vaadin-button id="verificarRegistroB" style="width: 25%; background-color: #1DA1F2; color: white;" tabindex="0">
      Verificar 
    </vaadin-button>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%; align-self: center; align-items: center; justify-content: center;">
  <vaadin-button id="haciaAtrasB" style="width: 30%; align-self: center; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
    Cancelar 
  </vaadin-button>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
