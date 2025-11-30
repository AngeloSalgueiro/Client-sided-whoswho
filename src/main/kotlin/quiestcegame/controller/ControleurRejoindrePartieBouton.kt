package quiestcegame.controller

import Vue
import info.but1.sae2025.data.ETAPE
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import quiestcegame.model.Modele
import quiestcegame.timer.TimerTaskGame
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.util.Timer

class ControleurRejoindrePartieBouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {
        if (vue.id_partieTF.text=="") {
            val fenetreDialogue = Alert(Alert.AlertType.INFORMATION)
            fenetreDialogue.title="Id Invalide"
            fenetreDialogue.headerText="Absence d'identifiant. Veuillez remplir le champ"
            val option = fenetreDialogue.showAndWait()
        } else if (vue.id_partieTF.text.toIntOrNull() == null) {
            val fenetreDialogue = Alert(Alert.AlertType.INFORMATION)
            fenetreDialogue.title="Id Invalide"
            fenetreDialogue.headerText="Identifiant invalide. Veuillez réessayer"
            val option = fenetreDialogue.showAndWait()
        } else {
            modele.setIdPartie(vue.id_partieTF.text.toInt())
            var etat = modele.rejoindrePartie()
            if (etat.idJoueur1==-3) {
                val fenetreDialogue = Alert(Alert.AlertType.INFORMATION)
                fenetreDialogue.title="Partie Invalide"
                fenetreDialogue.headerText="La partie que vous essayez de rejoindre n'existe pas. Veuillez réessayer"
                val option = fenetreDialogue.showAndWait()
            } else if (etat.idJoueur1==-4) {
                val fenetreDialogue = Alert(Alert.AlertType.INFORMATION)
                fenetreDialogue.title="Partie Invalide"
                fenetreDialogue.headerText="Une erreur est survenue avec l'identifiant que vous avez inséré. Veuillez réessayer"
                val option = fenetreDialogue.showAndWait()
            }
            //permet de rejoindre la partie si vous l'avez quittez et qu'elle est toujour en cours
            else if (etat.idJoueur1 == -5) {

                var liste_perso = modele.grilleJoueur(modele.getIdJoueur()!!.id)

                if (liste_perso != null) {

                    vue.initialisation_partie(modele.getIdPartie(), liste_perso, "Choisissez votre personnage")

                    var etat = modele.etatPartie()

                    if (etat != null) {

                        if (etat.etape == ETAPE.INITIALISATION) {

                            var controleurCPB = ControleurChoixPersonnageBouton(vue, modele)
                            vue.abonneChoisirJoueurBouton(controleurCPB)
                        }
                        else {

                            if (modele.getPersoChoisi() != null) {

                                val encodedPart =
                                    URLEncoder.encode(modele.getPersoChoisi()!!.url, StandardCharsets.UTF_8.toString());

                                var image_temp = Image(
                                    "http://172.26.69.145:8080/resources/but1/" + encodedPart,
                                    70.0,
                                    0.0,
                                    true,
                                    true
                                )
                                vue.imgPersoChoixL.graphic = ImageView(image_temp)

                                vue.imgPersoChoixL.text = ""

                                vue.nomPerso_ChoixTF.text =
                                    "${modele.getPersoChoisi()!!.nom} ${modele.getPersoChoisi()!!.prenom}"

                                vue.passGrilleLB.isDisable = false

                                vue.devPersB.text = " Deviner le \nPersonnage"
                                var controleurDPB = ControleurDevinerPersoBouton(vue, modele)
                                vue.abonneChoisirJoueurBouton(controleurDPB)
                            }
                        }

                    }

                    //lance le timer pour actualiser l'état de la partie
                    vue.timerGame = Timer()
                    val updateTask = TimerTaskGame(vue, modele)

                    //répète l'action toutes les demi seconde.
                    //se lance àprès 1 seconde d'attente
                    vue.timerGame.schedule(updateTask, 1000, 2000)
                }
            }
            else {

                var liste_perso = modele.grilleJoueur(modele.getIdJoueur()!!.id)

                if (liste_perso != null) {

                    vue.initialisation_partie(modele.getIdPartie(), liste_perso, "Choisissez votre personnage")

                    var controleurCPB = ControleurChoixPersonnageBouton(vue, modele)
                    vue.abonneChoisirJoueurBouton(controleurCPB)

                    //lance le timer pour actualiser l'état de la partie
                    vue.timerGame = Timer()
                    val updateTask = TimerTaskGame(vue, modele)

                    //répète l'action toutes les demi seconde.
                    //se lance àprès 1 seconde d'attente
                    vue.timerGame.schedule(updateTask, 1000, 2000)

                }
            }
        }
    }
}