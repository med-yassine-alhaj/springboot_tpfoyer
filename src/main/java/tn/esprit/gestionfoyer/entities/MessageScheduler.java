package tn.esprit.gestionfoyer.entities;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MessageScheduler {
    @Scheduled(cron = "*/10 * * * * *")   
    public void afficherMessage() {
        System.out.println("Message affiché toutes les 10 secondes !");
    }
    @Scheduled(cron = "*/15 * 8-11 * * MON-FRI")
    public void taskEvery15Seconds() {
        System.out.println("Tâche 15s exécutée !");
    }


    @Scheduled(cron = "0 */10 9-17 * * MON-FRI")
    public void taskEvery10Minutes() {
        System.out.println("Tâche 10min exécutée !");
    }


    @Scheduled(cron = "0 15 8 * * MON")
    public void mondayTask() {
        System.out.println("Tâche du lundi 8h15 exécutée !");
    }
}
