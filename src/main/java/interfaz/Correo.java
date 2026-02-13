package interfaz;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Correo {
	public Introducircodigoconfirmacion _introducircodigoconfirmacion;

	public void Enviarcodigo(String correo, String codigo) throws FileNotFoundException, IOException {
		Properties config = new Properties();
		try (InputStream input = new FileInputStream("src/main/resources/config.properties")) {
		    config.load(input);
		}
		
		final String remitente = config.getProperty("email.user"); // tu dirección de Gmail
		final String password = config.getProperty("email.pass"); // tu contraseña de aplicación

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props,
			new Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(remitente, password);
				}
			}
		);

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(remitente));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(correo));
			message.setSubject("Código de verificación");
			message.setText("Tu código de verificación es: " + codigo);

			Transport.send(message);
			System.out.println("Correo enviado a " + correo);
		} catch (MessagingException e) {
			throw new RuntimeException("Error al enviar el correo: " + e.getMessage(), e);
		}
	}
	
}