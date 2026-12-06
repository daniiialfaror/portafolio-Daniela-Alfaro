package portafolio_DanielaA.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    @Autowired
    private JavaMailSender mailSender;

    // Envío de correo sencillo para la prueba
    public void enviarCorreo(String destinatario,
                             String asunto,
                             String mensaje) {

        SimpleMailMessage correo = new SimpleMailMessage();

        correo.setTo(destinatario);
        correo.setSubject(asunto);
        correo.setText(mensaje);

        mailSender.send(correo);
    }

    // Envío de correo HTML para activar usuarios
    public void enviarCorreoHtml(String para,
                                 String asunto,
                                 String contenido)
            throws MessagingException {

        MimeMessage mensaje = mailSender.createMimeMessage();

        MimeMessageHelper correo =
                new MimeMessageHelper(mensaje, true);

        correo.setTo(para);
        correo.setSubject(asunto);
        correo.setText(contenido, true);

        mailSender.send(mensaje);
    }
}