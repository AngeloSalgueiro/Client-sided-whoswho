package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import quiestcegame.model.Modele
import quiestcegame.timer.TimerTaskGame
import java.util.Timer

class ControleurCreerPartieBouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {
        val party = modele.creationPartie()
        if (party >= 0) {
            val grille = modele.grilleJoueur(modele.getIdJoueur()!!.id)!!
            val state = modele.etatPartie()!!
            vue.initialisation_partie(party, grille, "Attente d'un autre joueur...")

            var controleurCPB = ControleurChoixPersonnageBouton(vue, modele)
            vue.abonneChoisirJoueurBouton(controleurCPB)

            //lance le timer pour actualiser l'état de la partie
            vue.timerGame = Timer()
            var updateTask = TimerTaskGame(vue, modele)

            //répète l'action toutes les demi seconde.
            //se lance àprès 1 seconde d'attente
            vue.timerGame.schedule(updateTask, 1000, 2000)
        }
        else {
            val fenetreDialogue = Alert(Alert.AlertType.INFORMATION)
            fenetreDialogue.title="Erreur de connexion"
            fenetreDialogue.headerText="Une erreur de connexion avec le serveur est survenue. Veuillez réessayer"
            val option = fenetreDialogue.showAndWait()
        }
    }
}