import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/vaadin-icons';
import '@vaadin/vaadin-icons';  const icon = document.createElement('vaadin-icon'); icon.setAttribute('icon', 'icons/home-icon.svg');
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-usuarioregistrado')
export class VistaUsuarioregistrado extends LitElement {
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
<vaadin-horizontal-layout style="width: 100%; height: 100%; position: absolute; ">
 <vaadin-vertical-layout theme="spacing" style="width: 20%; height: 100%; flex-shrink: 0; flex-grow: 1;">
  <vaadin-vertical-layout style="align-items: center; width: 100%; height: 100%; flex-shrink: 1; flex-grow: 0; justify-content: flex-start;" theme="spacing-s" id="panelIzquierdoUsuarioRegistrado">
   <img style="height: 10%;" src="img/MiLogo.jpg" id="logoI">
   <vaadin-button style="background-color: white; color: black; width: 100%; flex-shrink: 0;" tabindex="0" id="muroUsuarioB">
    <iron-icon slot="prefix" icon="vaadin:home"></iron-icon>Muro 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; flex-shrink: 0;" tabindex="0" id="verUsuariosB">
    <iron-icon icon="lumo:user" slot="prefix"></iron-icon>Usuarios 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; flex-shrink: 0;" tabindex="0" id="verHashtagsB">
    <iron-icon icon="lumo:arrow-up" slot="prefix"></iron-icon>Tendencia 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; flex-shrink: 0;" tabindex="0" id="verNotificacionesB">
    <iron-icon icon="lumo:bell" slot="prefix"></iron-icon>Notificaciones 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; flex-shrink: 0;" tabindex="0" id="verPerfilB">
    <iron-icon icon="lumo:photo" slot="prefix"></iron-icon>Perfil 
   </vaadin-button>
   <vaadin-vertical-layout theme="spacing" style="height: 5%; width: 100%; flex-shrink: 0;"></vaadin-vertical-layout>
   <vaadin-button id="postearB" tabindex="0" style="align-self: center; border-radius: 15px; color: white; background-color: #4da6ff; flex-shrink: 0;">
     Postear 
   </vaadin-button>
   <vaadin-button style="background-color: white; color: black; width: 100%; justify-content: left; flex-shrink: 0;" tabindex="0" id="cerrarSesionB_Usuario">
    <iron-icon icon="lumo:arrow-left" slot="prefix"></iron-icon>Cerrar sesión 
   </vaadin-button>
   <vaadin-horizontal-layout style="align-self: stretch; width: 100%; height: 8%; align-items: center; flex-direction: row; margin-left: var(--lumo-space-xl); justify-content: center;" id="usuarioL">
    <vaadin-vertical-layout id="fotoPerfil" style="width: 25%; height: 100%; justify-content: center;"></vaadin-vertical-layout>
    <label style="flex-shrink: 0; width: 75%; height: 100%; margin-top: var(--lumo-space-m);" id="nombreUsuario">nombre_usuario</label>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" style="width: 60%; height: 100%; flex-shrink: 0; flex-grow: 1;">
  <vaadin-vertical-layout id="otroCasoLayout" style="width: 100%; height: 100%; flex-shrink: 0; flex-grow: 1; align-items: stretch; align-self: stretch; position: relative;"></vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout style="width: 20%; height: 100%; margin-right: var(--lumo-space-l); flex-shrink: 0; flex-grow: 1;"></vaadin-vertical-layout>
</vaadin-horizontal-layout>
`;
  }
  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
