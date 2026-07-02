package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;

//Tambien conocida como Task 
//y esta calse se crea para ejecucion de una tarea especifica
public class MailServiceTarea implements Runnable {
   // @Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService mailService) {
        this.mail = mail;
        this.mailService= mailService;

    }

    // el metodo run se ejecutara en un hilo en especifico
    @Override
    public void run() {
                System.out.println("Hilo Mail ");

        this.mailService.guardar(mail);

    }

}
