import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/password-field/src/vaadin-password-field.js';

@customElement('vista-registrarse')
export class VistaRegistrarse extends LitElement {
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
 <vaadin-horizontal-layout theme="spacing" style="height: 10%; width: 100%; justify-content: center; flex-grow: 1; flex-shrink: 0;">
  <h1 id="crearCuentaTituloL" style="align-self: center;">Crea tu cuenta</h1>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 50%;">
  <vaadin-vertical-layout style="height: 100%; width: 50%; align-items: center; margin-left: var(--lumo-space-m);">
   <vaadin-text-field label="Nick" id="nickRegistrarseTF" style="width: 100%; height: 25%;" type="text" required></vaadin-text-field>
   <vaadin-text-field label="Correo electrónico" id="correoRegistrarseTF" style="width: 100%; height: 25%;" type="text" required invalid></vaadin-text-field>
   <vaadin-text-area label="Descripción" placeholder="Esta descripción aparecerá en la página de tu cuenta" id="descripcionRegistrarseTF" style="width: 100%; height: 50%;"></vaadin-text-area>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout style="width: 50%; height: 100%; margin-right: var(--lumo-space-m);">
   <vaadin-text-field label="Usuario" placeholder="@nombre_usuario" id="nombreUsuarioRegistrarse" style="width: 100%; height: 25%;" type="text" required></vaadin-text-field>
   <vaadin-text-field label="Imagen de perfil" placeholder="URL de la imagen" id="imagenPerfilRegistrarseTF" style="height: 25%; width: 100%;" type="text"></vaadin-text-field>
   <vaadin-text-field label="Imagen de fondo" placeholder="URL de la imagen" id="imagenFondoRegistrarseTF" style="height: 50%; width: 100%;" type="text"></vaadin-text-field>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing-s" style="height: 20%; width: 100%; padding-right: var(--lumo-space-m); padding-left: var(--lumo-space-m);">
  <vaadin-password-field label="Contraseña" placeholder="Enter password" value="secret1" id="contrasenaRegistrarseTF" style="height: 100%; width: 100%;" type="password" required helper-text="Entre 8-14 caracteres. Incluya mayúsculas, minusculas y carácteres especiales"></vaadin-password-field>
  <vaadin-password-field label="Contraseña" placeholder="Enter password" value="secret1" id="repContrasenaRegistrarseTF" style="height: 100%; width: 100%;" type="password" required></vaadin-password-field>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="height: 20%; width: 100%; flex-grow: 0; justify-content: center; align-items: center; ">
  <vaadin-button id="haciaAtrasB_Registrarse" style="width: 40%; align-self: center; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
    Cancelar 
   <iron-icon icon="lumo:arrow-left" slot="prefix"></iron-icon>
  </vaadin-button>
  <vaadin-button id="siguienteRegistrarseB" style="width: 40%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
   <iron-icon icon="lumo:arrow-right" slot="suffix"></iron-icon>Siguiente 
  </vaadin-button>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" id="verificarIdentidadLayout" style="width: 100%; height: 90%;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
