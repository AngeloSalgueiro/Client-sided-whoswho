package quiestcegame.timer

import Vue
import info.but1.sae2025.data.ETAPE
import javafx.application.Platform
import javafx.scene.control.Alert
import quiestcegame.model.Modele
import java.util.TimerTask

class TimerTaskGame(vue: Vue, modele: Modele) : TimerTask() {

    var vue : Vue
    var modele : Modele
    var ancienne_etape : ETAPE

    init {

        this.vue = vue
        this.modele = modele
        ancienne_etape = ETAPE.CREEE
    }


    override fun run() {

        var etat = modele.etatPartie()

        if (etat != null){

            Platform.runLater {
                if (etat.etape == ETAPE.CREEE) {

                }

                else if (etat.etape == ETAPE.INITIALISATION && etat.etape != ancienne_etape) {

                    /*
                    println(etat.idJoueur2)
                    println(modele.joueur(230329972).nom)
                    println(modele.joueur(230329972).prenom)
                     */

                    ancienne_etape = etat.etape

                    vue.etat_partL.text = "Choisissez votre personnage"
                    vue.etat_partL.style = "-fx-background-color : #B1E267"

                    vue.devPersB.isDisable = false
                }


                else if (etat.etape == ETAPE.ATTENTE_QUESTION && etat.etape != ancienne_etape) {

                    ancienne_etape = etat.etape

                    if (etat.idJoueurQuestionCourante == modele.getIdJoueur()!!.id) {

                        vue.etat_partL.text = "Veuillez entrer une question"
                        vue.etat_partL.style = "-fx-background-color : #65D4C7"

                        vue.envQuesB.isDisable = false
                        vue.devPersB.isDisable = true
                        vue.ouiB.isDisable = true
                        vue.nonB.isDisable = true
                    }

                    else {

                        vue.etat_partL.text = "En attente de la question adverse"
                        vue.etat_partL.style = "-fx-background-color : #D4A8C9"

                        vue.envQuesB.isDisable = true
                        vue.devPersB.isDisable = true
                        vue.ouiB.isDisable = true
                        vue.nonB.isDisable = true
                    }

                }

                else if (etat.etape == ETAPE.ATTENTE_REPONSE && etat.etape != ancienne_etape) {

                    ancienne_etape = etat.etape

                    if (etat.idJoueurQuestionCourante != modele.getIdJoueur()!!.id) {

                        vue.etat_partL.text = "Veuillez répondre à la question"
                        vue.etat_partL.style = "-fx-background-color : #65D4C7"

                        vue.j2QestTF.text = etat.questionCourante

                        vue.envQuesB.isDisable = true
                        vue.devPersB.isDisable = true
                        vue.ouiB.isDisable = false
                        vue.nonB.isDisable = false
                    }

                    else {

                        vue.etat_partL.text = "En attente de la réponse adverse"
                        vue.etat_partL.style = "-fx-background-color : #D4A8C9"

                        vue.myQuestTF.text = etat.questionCourante

                        vue.envQuesB.isDisable = true
                        vue.devPersB.isDisable = true
                        vue.ouiB.isDisable = true
                        vue.nonB.isDisable = true
                    }

                }

                else if (etat.etape == ETAPE.ATTENTE_REFLEXION && etat.etape != ancienne_etape) {

                    ancienne_etape = etat.etape

                    if (etat.idJoueurQuestionCourante == modele.getIdJoueur()!!.id) {

                        vue.etat_partL.text = "Choisissez un personnage à deviner"
                        vue.etat_partL.style = "-fx-background-color : #65D4C7"

                        vue.j2RepL.text = etat.reponseCourante

                        vue.envQuesB.isDisable = true

                        if (!vue.passGrilleRB.isDisable) {

                            vue.devPersB.isDisable = false
                        }

                        vue.ouiB.isDisable = true
                        vue.nonB.isDisable = true
                    }

                    else {

                        vue.etat_partL.text = "En attente du devine personnage de l'autre joueur"
                        vue.etat_partL.style = "-fx-background-color : #D4A8C9"

                        vue.envQuesB.isDisable = true
                        vue.devPersB.isDisable = true
                        vue.ouiB.isDisable = true
                        vue.nonB.isDisable = true
                    }

                }

                else if (etat.etape == ETAPE.TERMINEE && etat.etape != ancienne_etape) {

                    ancienne_etape = etat.etape

                    vue.envQuesB.isDisable = true
                    vue.devPersB.isDisable = true
                    vue.ouiB.isDisable = true
                    vue.nonB.isDisable = true

                    var res = "perdu"
                    vue.etat_partL.style = "-fx-background-color : #D4A8C9"

                    if (etat.idJoueurQuestionCourante == modele.getIdJoueur()!!.id) {

                        res = "gagné !!!"
                        vue.etat_partL.style = "-fx-background-color : #65D4C7"
                    }

                    vue.etat_partL.text = "La partie est finie. Vous avez " + res

                    if (res == "perdu") {
                        var dialogue = Alert(Alert.AlertType.INFORMATION)
                        dialogue.headerText = "La partie est terminée. Vous avez " + res
                        dialogue.showAndWait()
                    }
                }
            }
        }
    }
}