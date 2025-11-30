package quiestcegame.controller

import Vue
import info.but1.sae2025.data.ETAPE
import javafx.event.ActionEvent
import javafx.event.EventHandler
import quiestcegame.model.Modele

class ControleurGrilleMoiBouton (vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var my_grille = modele.grilleJoueur(modele.getIdJoueur()!!.id)

        if (my_grille != null) {

            vue.setGrille(my_grille, vue.contColL.text.toInt(), vue.contLignL.text.toInt())

            vue.passGrilleRB.isDisable = true
            vue.passGrilleLB.isDisable = false

            vue.nomGrilleL.text = "Votre Grille"

            if (modele.etatPartie()!!.etape != ETAPE.INITIALISATION) {

                vue.devPersB.isDisable = true
            }
        }
    }
}
