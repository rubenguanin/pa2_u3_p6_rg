package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

//Tambien conocida como Task 
//y esta calse se crea para ejecucion de una tarea especifica
@Dependent
public class MailServiceTarea implements Runnable {
     @Inject
    private MailService mailService;

    private Mail mail;

     

    

    public MailService getMailService() {
        return mailService;
    }



    public void setMailService(MailService mailService) {
        this.mailService = mailService;
    }



    public Mail getMail() {
        return mail;
    }



    public void setMail(Mail mail) {
        this.mail = mail;
    }



    // el metodo run se ejecutara en un hilo en especifico
    @Override
    public void run() {
        System.out.println("Hilo Mail ");

        this.mailService.guardar(mail);

    }

}
