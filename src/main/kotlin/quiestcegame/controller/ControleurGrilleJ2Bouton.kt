package quiestcegame.controller

import Vue
import info.but1.sae2025.data.ETAPE
import javafx.event.ActionEvent
import javafx.event.EventHandler
import quiestcegame.model.Modele

class ControleurGrilleJ2Bouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var id_adverse : Int = -1

        var etat = modele.etatPartie()

        if (etat != null) {

            if (etat.idJoueur1 != modele.getIdJoueur()!!.id) {

                id_adverse = etat.idJoueur1
            }
            else {

                id_adverse = etat.idJoueur2
            }
        }


        if (id_adverse >= 0) {

            var autre_grille = modele.grilleJoueur(id_adverse)

            if (autre_grille != null) {

                vue.setGrille(autre_grille, vue.contColL.text.toInt(), vue.contLignL.text.toInt(), modele.listePersoGrises)

                vue.passGrilleRB.isDisable = false
                vue.passGrilleLB.isDisable = true

                vue.nomGrilleL.text = "Grille Adverse"

                var controleurGP = ControleurGriserPerso(vue, modele)
                vue.abonneImagePersonnage(controleurGP)

                var etat = modele.etatPartie()

                if (etat != null) {

                    if (etat.etape == ETAPE.ATTENTE_REFLEXION && etat.idJoueurQuestionCourante == modele.getIdJoueur()!!.id) {

                        vue.devPersB.isDisable = false
                    }
                }
            }
        }
    }
}