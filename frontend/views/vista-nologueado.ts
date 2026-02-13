import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/list-box/src/vaadin-list-box.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vaadin-icons'; const icon = document.createElement('vaadin-icon'); icon.setAttribute('icon', 'icons/home-icon.svg');

@customElement('vista-nologueado')
export class VistaNologueado extends LitElement {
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
<vaadin-horizontal-layout class="content" style="width: 100%; height: 100%; position: absolute;">
 <vaadin-vertical-layout theme="spacing" style="width: 20%; align-self: center; height: 100%;">
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 100%;">
   <vaadin-vertical-layout style="width: 100%; flex-direction: column; align-self: center; align-items: center; height: 100%; justify-content: flex-start; padding-top: var(--lumo-space-l);" theme="spacing-s" id="panelIzquierdoInvitado">
    <img style="height: 10%;" src="img/MiLogo.jpg">
    <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="inicioInvitadoB">
     <iron-icon slot="prefix" icon="vaadin:home">
       import '@vaadin/vaadin-icons'; const icon = document.createElement('vaadin-icon'); icon.setAttribute('icon', 'icons/home-icon.svg'); // Ruta del archivo SVG en la carpeta frontend/icons 
     </iron-icon>Inicio 
    </vaadin-button>
    <vaadin-button style="background-color: white; color: black; width: 100%; justify-content: left;" tabindex="0" id="iniciarSesionB_UsuarioInvitado">
     <iron-icon icon="lumo:arrow-right" slot="prefix"></iron-icon>Iniciar sesión 
    </vaadin-button>
    <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="registrarseB">
     <iron-icon icon="lumo:plus" slot="prefix"></iron-icon>Registrarse 
    </vaadin-button>
    <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="verUsuariosB">
     <iron-icon icon="lumo:user" slot="prefix"></iron-icon>Usuarios 
    </vaadin-button>
    <vaadin-button style="background-color: white; color: black; width: 100%;" tabindex="0" id="verHashtagsB">
     <iron-icon icon="lumo:arrow-up" slot="prefix"></iron-icon>Tendencia 
    </vaadin-button>
    <label id="invitadoL">Invitado</label>
    <vaadin-list-box></vaadin-list-box>
   </vaadin-vertical-layout>
  </vaadin-horizontal-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout style="width: 60%; height: 100%; flex-grow: 1; flex-shrink: 0;">
  <vaadin-vertical-layout id="hueco" style="width: 100%; height: 100%; flex-shrink: 0; flex-grow: 1; position: relative;">
   <vaadin-horizontal-layout style="width: 100%; height: 100%; flex-shrink: 0; flex-grow: 1; align-self: stretch; justify-content: center; align-items: center;">
    <vaadin-vertical-layout theme="spacing-s" style="width: 100%; justify-content: center; height: 100%; align-self: center; align-items: center;" id="presentacionInvitadoLayout">
     <h1 id="inicioInvitadoL">Sumergete en T</h1>
     <vaadin-horizontal-layout theme="spacing">
      <vaadin-button style="background-color: #dddddd; /* gris claro */
  color: black;
  border: none;
  border-radius: 8px;
  padding: 0.5em 1.2em;
  cursor: pointer;
  transition: background-color 0.3s ease;" tabindex="0" id="verUsuariosB2">
        Usuarios 
      </vaadin-button>
      <vaadin-button style="background-color: #dddddd; /* gris claro */
  color: black;
  border: none;
  border-radius: 8px;
  padding: 0.5em 1.2em;
  cursor: pointer;
  transition: background-color 0.3s ease;" tabindex="0" id="verHashtagsB2">
        Tendencia 
      </vaadin-button>
     </vaadin-horizontal-layout>
    </vaadin-vertical-layout>
    <vaadin-vertical-layout theme="spacing" style="width: 50%; justify-content: center; height: 100%;" id="iconoPajaroLayout">
     <img src="img/MiLogo.jpg" style="width: 70%; align-self: center;">
    </vaadin-vertical-layout>
    <vaadin-vertical-layout theme="spacing" style="width: 50%; height: 100%; justify-content: center;" id="menuNoRegistradoLayout">
     <h1 id="presentacionL" style="font-size: 30px; margin: var(--lumo-space-s); width: 100%; align-self: center;">Lo que ocurre en este momento</h1>
     <label id="uneteL" style="color: black; margin: var(--lumo-space-s); font-size: 17px; width: 100%; align-self: center;">Únete ya</label>
     <vaadin-button id="crearCuentaB" style="width: 50%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
       Crear Cuenta 
     </vaadin-button>
     <vaadin-button id="iniciarSesionB_UsuarioNoRegistrado" style="width: 50%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
       Iniciar sesión 
     </vaadin-button>
     <vaadin-button id="iniciarGoogleB_UsuarioNoRegistrado" style="width: 50%; align-self: center; border-radius: 15px; color: white; background-color: #FF9800;" tabindex="0">
       Iniciar con Google 
     </vaadin-button>
     <vaadin-button id="iniciarInvitadoB" style="width: 40%; border-radius: 15px; font-size: 10px; color: black; background-color: white; border: 2px solid; align-self: center;" tabindex="0">
       Continuar como Invitado 
     </vaadin-button>
     <vaadin-horizontal-layout theme="spacing" style="width: 100%;"></vaadin-horizontal-layout>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="huecoDerecho" style="width: 20%; height: 100%; flex-shrink: 0; flex-grow: 1;"></vaadin-vertical-layout>
</vaadin-horizontal-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
