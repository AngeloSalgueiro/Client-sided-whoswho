package quiestcegame.controller

import Vue
import io.ktor.client.plugins.convertLongTimeoutToLongWithInfiniteAsZero
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.Button
import javafx.scene.control.ButtonType
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import quiestcegame.model.Modele


class ControleurDevinerPersoBouton (vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var j2 = modele.etatPartie()!!.idJoueurReponseCourante

        if (j2 != null){
            var grillej2 = modele.grilleJoueur(j2)
            if (grillej2 != null) {


                var ligne = vue.contLignL.text.toInt()
                var colonne = vue.contColL.text.toInt()

                var lab = vue.grille.children[colonne + ligne * 6] as Button

                var img = lab.graphic as ImageView
                var imgCopy = ImageView(img.image)

                var dialog = Alert(Alert.AlertType.CONFIRMATION)
                dialog.headerText =
                    "Le personnage que vous souhaitez trouver est bien en ligne $ligne et en colonne $colonne ?"

                /*
                var image_dialogue = ImageView(Image(img.image.url))
                dialog.graphic = image_dialogue
                dialog.headerText = 100.0
                dialog.graphic.maxHeight(107.0)*/

                dialog.graphic = imgCopy

                var res = dialog.showAndWait()

                if (res.isPresent) {

                    if (res.get() == ButtonType.OK) {

                        var trouv = modele.trouve(ligne, colonne)

                        if (trouv == true) {

                            dialog = Alert(Alert.AlertType.INFORMATION)
                            dialog.headerText =
                                "Vous avez trouvé le personnage de l'adversaire !! Bravo, vous avez gagné !!"
                            dialog.showAndWait()
                        } else if (trouv == false) {

                            dialog = Alert(Alert.AlertType.INFORMATION)
                            dialog.headerText = "Le personnage deviné n'était pas le bon. Dommage !"
                            dialog.showAndWait()
                        }
                    }
                }


                vue.setGrille(grillej2, colonne, ligne, modele.listePersoGrises)
                var controleurGP = ControleurGriserPerso(vue, modele)
                vue.abonneImagePersonnage(controleurGP)
            }
        }
    }
}