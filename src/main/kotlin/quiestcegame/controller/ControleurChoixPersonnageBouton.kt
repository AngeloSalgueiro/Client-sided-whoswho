package quiestcegame.controller

import Vue
import io.ktor.http.ContentType
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import quiestcegame.model.Modele
import java.awt.Button
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class ControleurChoixPersonnageBouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var colonne = vue.contColL.text.toInt()
        var ligne = vue.contLignL.text.toInt()

        var dialogue = Alert(Alert.AlertType.CONFIRMATION)
        dialogue.headerText = "C'est bien le personnage en colonne $colonne et ligne $ligne que vous voulez choisir ?"
        var res = dialogue.showAndWait()

        if (res.isPresent) {

            if (res.get() == ButtonType.OK) {

                var rep = modele.choixPersonnage(ligne, colonne)

                if (rep >= 0) {

                    vue.devPersB.text = " Deviner le \nPersonnage"
                    vue.devPersB.isDisable = true

                    val encodedPart = URLEncoder.encode(modele.getPersoChoisi()!!.url, StandardCharsets.UTF_8.toString());

                    var image_temp = Image("http://172.26.69.145:8080/resources/but1/" + encodedPart, 70.0,0.0, true,true)
                    vue.imgPersoChoixL.graphic = ImageView(image_temp)

                    vue.imgPersoChoixL.text = ""

                    vue.nomPerso_ChoixTF.text = "${modele.getPersoChoisi()!!.nom} ${modele.getPersoChoisi()!!.prenom}"

                    vue.passGrilleLB.isDisable = false

                    var controleurDPB = ControleurDevinerPersoBouton(vue, modele)
                    vue.abonneBoutonTrouve(controleurDPB)
                }

            }
        }
    }
}