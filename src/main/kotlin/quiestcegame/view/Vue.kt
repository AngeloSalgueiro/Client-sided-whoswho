import info.but1.sae2025.data.Personnage
import io.ktor.websocket.Frame
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.ScrollPane
import javafx.scene.control.TextField
import javafx.scene.control.Tooltip
import javafx.scene.effect.ColorAdjust
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.input.MouseEvent
import javafx.scene.layout.Border
import javafx.scene.layout.BorderImage
import javafx.scene.layout.BorderPane
import javafx.scene.layout.GridPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.paint.Color
import kotlinx.coroutines.channels.Channel
import kotlinx.serialization.builtins.IntArraySerializer
import org.w3c.dom.Text
import java.io.FileInputStream
import java.io.InputStream
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.util.Timer

class Vue : BorderPane() {

    var timerGame : Timer
    var timerConnexion : Timer

    var haut : VBox
    var bas : HBox
    var centre : BorderPane

    var couleur1 : String
    var couleur2 : String

    //textfield pour la vue Partie
    var envQuestTF : TextField
    var nomPerso_ChoixTF : TextField
    var myQuestTF : TextField
    var j2QestTF : TextField

    //Label pour le vue Partie
    var etat_partL : Label
    var j2RepL : Label
    var nomGrilleL : Label
    var contColL : Label
    var contLignL : Label
    var imgPersoChoixL : Label //contiendra l'image du perso choisi


    //boutons pour la vue Partie
    var grille : GridPane
    var ouiB : Button
    var nonB : Button
    var envQuesB : Button
    var devPersB : Button
    var passGrilleRB : Button
    var passGrilleLB : Button
    var upContCB : Button
    var upContLB : Button
    var downContCB : Button
    var downContLB : Button
    var redoPartie : Button

    //boutons pour la vue Identification
    var identB : Button

    //textfield pour la vue Identification
    var text_nomTF : TextField
    var text_prenomTF : TextField

    //boutons pour la vue Connexion
    var creePartieB : Button
    var rejPartieB : Button

    //textfield pour la vue Connexion
    var id_partieTF : TextField


    init {

        timerGame = Timer()
        timerConnexion = Timer()

        haut = VBox()
        bas = HBox()
        centre = BorderPane()

        couleur1 = "#F3DDB4"
        couleur2 = "#D45F5B"

        //textfield pour la vue Partie
        envQuestTF = TextField()
        nomPerso_ChoixTF = TextField()
        myQuestTF = TextField()
        j2QestTF = TextField()

        //Label pour le vue Partie
        etat_partL = Label()
        j2RepL = Label()
        nomGrilleL = Label()
        contColL = Label()
        contLignL = Label()
        imgPersoChoixL = Label()

        //boutons pour la vue Partie
        grille = GridPane()
        ouiB = Button()
        nonB = Button()
        envQuesB = Button()
        devPersB = Button()
        passGrilleRB = Button()
        passGrilleLB = Button()
        upContCB = Button()
        upContLB = Button()
        downContCB = Button()
        downContLB = Button()
        redoPartie = Button()

        //boutons pour la vue Identification
        identB = Button()

        //textfield pour la vue Identification
        text_nomTF = TextField()
        text_prenomTF = TextField()

        //boutons pour la vue Connexion
        creePartieB = Button()
        rejPartieB = Button()

        //textfield pour la vue Connexion
        id_partieTF = TextField()

    }

    fun initialisation_ident() {

        this.top = null
        this.bottom = null
        this.center = null
        centre = BorderPane()

        var grid_ident = GridPane()

        var titre = Label("Identifiez-vous :")
        titre.style = "-fx-font-size: 40"
        titre.padding = Insets(0.0, 0.0, 20.0, 0.0)


        var nom = Label("Nom :")
        var prenom = Label("Prénom :")
        nom.style = "-fx-font-size: 25"
        prenom.style = "-fx-font-size: 25"

        text_nomTF.style = "-fx-font-size: 25"
        text_prenomTF.style = "-fx-font-size: 25"


        identB.text = "S'identifier"
        identB.style = "-fx-font-size: 35"
        identB.alignment = Pos.CENTER
        //bouton_ident.padding = Insets(0.0, 0.0, 0.0, 0.0)
        identB.maxWidth = Double.MAX_VALUE

        var troue = Label("")
        troue.style = "-fx-font-size: 25"


        grid_ident.add(titre, 0, 0)
        grid_ident.add(nom, 0, 2)
        grid_ident.add(text_nomTF, 0, 3)
        grid_ident.add(prenom, 0, 4)
        grid_ident.add(text_prenomTF, 0, 5)
        grid_ident.add(troue, 0, 6)
        grid_ident.add(identB, 0, 7)

        grid_ident.vgap = 4.0
        grid_ident.alignment = Pos.CENTER


        centre.center = grid_ident

        this.top = null
        this.bottom = null
        this.center = centre

    }

    fun initialisation_Connex() {

        this.top = null
        this.bottom = null
        this.center = null
        centre = BorderPane()

        var grid_connex = GridPane()

        var titre = Label("Connectez-vous :")
        titre.style = "-fx-font-size: 40"


        creePartieB.text = "Créer une partie"
        creePartieB.style = "-fx-font-size: 35"

        creePartieB.maxWidth = Double.MAX_VALUE

        var id_partie_r = Label("Id de la Partie à rejoindre :")
        id_partie_r.style = "-fx-font-size: 25"

        id_partieTF.text = ""
        id_partieTF.style = "-fx-font-size: 25;"

        rejPartieB.text = "Rejoindre une partie"
        rejPartieB.style = "-fx-font-size: 35"

        var troue = Label("")
        troue.style = "-fx-font-size: 50"

        var troue2 = Label("")
        troue2.style = "-fx-font-size: 30"


        grid_connex.add(titre, 0, 0)
        grid_connex.add(troue, 0, 1)
        grid_connex.add(creePartieB, 0, 2)
        grid_connex.add(troue2, 0, 3)
        grid_connex.add(id_partie_r, 0, 4)
        grid_connex.add(id_partieTF, 0, 5)
        grid_connex.add(rejPartieB, 0, 6)

        grid_connex.vgap = 15.0
        grid_connex.alignment = Pos.CENTER

        centre.center = grid_connex

        this.top = null
        this.bottom = null
        this.center = centre

    }

    fun initialisation_partie(id_partie : Int, liste_perso : List<List<Personnage>>, etat_p : String) {

        this.top = null
        this.bottom = null
        this.center = null
        centre = BorderPane()
        haut = VBox()
        bas = HBox()
        grille = GridPane()

        var l1 = BorderPane()
        l1.padding = Insets(10.0, 10.0, 10.0, 10.0)
        l1.style = "-fx-border-color: black; -fx-border-width: 0 0 1 0"

        var text_idpart = TextField("IdPartie : " + id_partie.toString())
        text_idpart.style = "-fx-font-size: 14; -fx-padding: 9 0 8 5"
        text_idpart.maxWidth = 150.0
        text_idpart.isEditable = false

        l1.left = text_idpart

        etat_partL.text = etat_p

        etat_partL.maxWidth = 600.0
        etat_partL.alignment = Pos.CENTER
        etat_partL.style = "-fx-border-color: black; -fx-padding: 5 20 5 20"

        l1.center = etat_partL

        //ajout par rapport à l'UML, permet de relancer une partie
        redoPartie.text = "New Game"
        l1.right = redoPartie


        haut.children.add(l1)


        var l2 = BorderPane()
        l2.padding = Insets(10.0, 10.0, 10.0 ,10.0)

        var gauche_l2 = GridPane()
        gauche_l2.vgap = 3.0
        gauche_l2.hgap = 20.0

        gauche_l2.add(Label("Votre dernière question :"), 0, 0)
        gauche_l2.add(Label("Réponse :"), 1, 0)

        myQuestTF.text = ""
        myQuestTF.style = "-fx-padding: 5 5 5 5"
        gauche_l2.add(myQuestTF, 0, 1)
        myQuestTF.maxWidth = Double.MAX_VALUE
        myQuestTF.isEditable = false

        j2RepL.text = ""
        j2RepL.style = "-fx-border-color: black; -fx-padding: 5 20 5 20"
        gauche_l2.add(j2RepL, 1, 1)
        j2RepL.maxWidth = Double.MAX_VALUE

        l2.left = gauche_l2


        var droite_l2 = GridPane()
        droite_l2.vgap = 3.0
        droite_l2.hgap = 10.0


        droite_l2.add(Label("La dernière question de l'autre joueur :"), 0, 0, 3, 1)

        j2QestTF.text = ""
        j2QestTF.style = "-fx-padding: 5 5 5 5"
        droite_l2.add(j2QestTF, 0, 1)
        j2QestTF.minWidth = 250.0
        j2QestTF.isEditable = false

        ouiB.text = "Oui"
        ouiB.isDisable = true
        droite_l2.add(ouiB, 1, 1)

        nonB.text = "Non"
        nonB.isDisable = true
        droite_l2.add(nonB, 2, 1)

        l2.right = droite_l2

        haut.children.add(l2)


        haut.spacing = 5.0
        haut.style = "-fx-font-size: 19; -fx-border-color: black; -fx-border-width: 0 0 1 0"



        var tete = HBox()
        tete.spacing = 5.0
        tete.style = "-fx-font-size: 19"
        tete.alignment = Pos.CENTER
        tete.padding = Insets(10.0, 0.0, 10.0, 0.0)

        passGrilleLB.text = "<"
        passGrilleLB.isDisable = true
        tete.children.add(passGrilleLB)

        nomGrilleL.text = "Votre Grille"
        nomGrilleL.style = "-fx-border-color: black; -fx-padding: 5 20 5 20"
        tete.children.add(nomGrilleL)

        passGrilleRB.text = ">"
        passGrilleRB.isDisable = true
        tete.children.add(passGrilleRB)

        centre.top = tete

        this.setGrille(liste_perso, 0, 0)
        grille.vgap = 15.0
        grille.hgap = 40.0
        grille.alignment = Pos.CENTER
        grille.padding = Insets(7.0, 7.0, 7.0, 7.0)
        grille.style = "-fx-background-color: " + couleur1

        val scrollPane = ScrollPane(grille)
        scrollPane.isFitToWidth = true   // optional, fit content width
        scrollPane.isFitToHeight = true  // optional, fit content height

        centre.center = scrollPane

        var marge_gauche = Label(" ")
        marge_gauche.padding = Insets(0.0, 100.0, 0.0, 0.0)
        centre.left = marge_gauche

        var marge_droite = Label(" ")
        marge_droite.padding = Insets(0.0, 100.0, 0.0, 0.0)
        centre.right = marge_droite

        var marge_bas = Label(" ")
        centre.bottom = marge_bas


        centre.style = "-fx-border-color: black; -fx-border-width: 0 0 1 0 "


        var boxEnvoie = HBox()
        boxEnvoie.spacing = 10.0
        boxEnvoie.padding = Insets(5.0, 10.0, 5.0, 20.0)
        boxEnvoie.style = "-fx-border-color: black; -fx-border-width: 0 1 0 0 "
        boxEnvoie.alignment = Pos.CENTER

        envQuestTF.text = ""
        boxEnvoie.children.add(envQuestTF)

        envQuesB.text = "Envoyer la \n  Question"
        envQuesB.style = "-fx-font-size: 17"
        envQuesB.isDisable = true
        boxEnvoie.children.add(envQuesB)

        bas.children.add(boxEnvoie)


        var boxDevine = HBox()
        boxDevine.alignment = Pos.CENTER
        boxDevine.spacing = 10.0
        boxDevine.padding = Insets(5.0, 10.0, 5.0, 10.0)
        boxDevine.style = "-fx-border-color: black; -fx-border-width: 0 1 0 0 "

        var boxLigne = VBox()
        boxLigne.style = "-fx-font-size: 16"
        boxLigne.alignment = Pos.CENTER
        boxLigne.spacing = 2.0

        var lab_ligne = Label("Ligne :")
        boxLigne.children.add(lab_ligne)

        upContLB.text = "ᐃ"
        upContLB.isDisable = false
        upContLB.padding = Insets(1.0, 10.0, 1.0, 10.0)
        boxLigne.children.add(upContLB)

        contLignL.text = "0"
        contLignL.style = "-fx-border-color: black; -fx-padding: 5 8 5 8"
        boxLigne.children.add(contLignL)

        downContLB.text = "ᐁ"
        downContLB.isDisable = true
        downContLB.padding = Insets(1.0, 10.0, 1.0, 10.0)
        boxLigne.children.add(downContLB)

        boxDevine.children.add(boxLigne)


        var boxColonne = VBox()
        boxColonne.style = "-fx-font-size: 16"
        boxColonne.alignment = Pos.CENTER
        boxColonne.spacing = 2.0

        var lab_colonne = Label("Colonne :")
        boxColonne.children.add(lab_colonne)

        upContCB.text = "ᐃ"
        upContCB.isDisable = false
        upContCB.padding = Insets(1.0, 10.0, 1.0, 10.0)
        boxColonne.children.add(upContCB)

        contColL.text = "0"
        contColL.style = "-fx-border-color: black; -fx-padding: 5 8 5 8"
        boxColonne.children.add(contColL)

        downContCB.text = "ᐁ"
        downContCB.isDisable = true
        downContCB.padding = Insets(1.0, 10.0, 1.0, 10.0)
        boxColonne.children.add(downContCB)

        boxDevine.children.add(boxColonne)


        devPersB.text = "  Choisir le\nPersonnage"
        devPersB.isDisable = true
        devPersB.style = "-fx-font-size: 17"
        boxDevine.children.add(devPersB)

        bas.children.add(boxDevine)


        var boxPerso = GridPane()
        boxPerso.style = "-fx-font-size : 19"
        boxPerso.vgap = 18.0
        boxPerso.hgap = 10.0
        boxPerso.padding = Insets(10.0, 10.0, 10.0, 10.0)

        var titre_perso_choisi = Label("Perso Choisi :")
        titre_perso_choisi.padding = Insets(5.0, 0.0, 0.0, 0.0)
        boxPerso.add(titre_perso_choisi, 0, 0)

        nomPerso_ChoixTF.text = "Nom Prénom"
        //nomPerso_ChoixL.style = "-fx-border-color: black; -fx-padding: 5 10 5 10"
        nomPerso_ChoixTF.maxWidth = 150.0
        nomPerso_ChoixTF.setEditable(false)
        boxPerso.add(nomPerso_ChoixTF, 0, 1)

        imgPersoChoixL.prefWidth = 71.0
        imgPersoChoixL.prefHeight = 107.0
        //imgPersoChoixL.setEditable(false)
        imgPersoChoixL.text = "Image"
        imgPersoChoixL.graphic = null
        imgPersoChoixL.style = "-fx-font-size: 14; -fx-border-color: black;"
        imgPersoChoixL.padding = Insets(0.0, 0.0, 0.0, 0.0)
        imgPersoChoixL.alignment = Pos.CENTER
        boxPerso.add(imgPersoChoixL, 1, 0, 1, 2)
        /* //affichage l'image quand un peso est choisi, mettre le ligne .text en commentaire
        var image_temp = Image("http://172.26.69.145:8080/resources/but1/POIRIER_Alex.jpg", 70.0, 0.0, true, true)
        imgPersoChoixL.graphic = ImageView(image_temp)
        */

        bas.children.add(boxPerso)


        bas.style = "-fx-font-size: 19"


        this.top = haut
        this.bottom = bas
        this.center = centre
    }


    fun setGrille(liste_perso : List<List<Personnage>>, x : Int, y : Int, liste_perso_gris : Array<Personnage?> = arrayOf<Personnage?>()) {

        //for (i in 0 un)
        grille.children.clear()

        var image_temp : Image
        var lab_temp : Button
        var imageview_temp : ImageView

        for (i in 0 until liste_perso.size) {

            for (j in 0 until liste_perso[0].size) {

                //création d'un label
                lab_temp = Button()
                lab_temp.prefWidth = 71.0
                lab_temp.prefHeight = 107.0
                lab_temp.style = "-fx-border-width: 2; -fx-background-color: " + couleur1
                lab_temp.tooltip = Tooltip(liste_perso[i][j].nom + " " + liste_perso[i][j].prenom)

                //hover pour donner nom/prénom
                val tooltip = Tooltip(liste_perso[i][j].nom + " " + liste_perso[i][j].prenom)
                tooltip.style = """
                            -fx-background-color: #222233cc;
                            -fx-text-fill: #fff;
                            -fx-font-size: 14px;
                            -fx-padding: 8;
                            -fx-background-radius: 8;
                            -fx-font-weight: bold;
                            """.trimIndent()
                lab_temp.tooltip = tooltip

                //encodage correcte des url pour gérer les accents
                val encodedPart = URLEncoder.encode(liste_perso[i][j].url, StandardCharsets.UTF_8.toString());

                //création de l'image à partir de l'url et mise dans le label
                image_temp = Image("http://172.26.69.145:8080/resources/but1/" + encodedPart, 70.0, 0.0, true, true)
                imageview_temp = ImageView(image_temp)
                lab_temp.graphic = imageview_temp
                //lab_temp.tooltip = Tooltip(liste_perso[i][j].nom + " " + liste_perso[i][j].prenom)


                //mise du label avec l'image dans la grille
                grille.add(lab_temp, j, i)

                for (elem in liste_perso_gris) {

                    if (elem != null) {

                        if (elem.url == "http://172.26.69.145:8080/resources/but1/" + encodedPart) {

                            var monochrome = ColorAdjust()
                            monochrome.saturation = -1.0

                            imageview_temp.setEffect(monochrome)
                        }
                    }
                }

                if (i == y && j == x) {

                    lab_temp.style = "-fx-border-width: 2; -fx-background-color: " + couleur2
                }
            }
        }
    }







    fun abonneBoutonCreerPartie(controleur : EventHandler<ActionEvent>){
        creePartieB.onAction = controleur
    }

    fun abonneBoutonNewGame(controleur : EventHandler<ActionEvent>){
        redoPartie.onAction = controleur
    }

    fun abonneBoutonContLigne(controleur : EventHandler<ActionEvent>) {

        upContLB.onAction = controleur
        downContLB.onAction = controleur
    }

    fun abonneBoutonContColonne(controleur : EventHandler<ActionEvent>) {

        upContCB.onAction = controleur
        downContCB.onAction = controleur
    }

    fun abonneBoutonEnvoieQuestion(controleur : EventHandler<ActionEvent>) {

        envQuesB.onAction = controleur
    }

    fun abonneBoutonEnvoieReponse(controleur : EventHandler<ActionEvent>) {

        ouiB.onAction = controleur
        nonB.onAction = controleur
    }

    fun abonneImagePersonnage(controleur : EventHandler<MouseEvent>) {

        if (grille.children.size != 0) {

            for (i in 0 until grille.children.size) {

                //var lab = grille.children.get(i) as Label
                //var img = lab.graphic as ImageView
                grille.children.get(i).addEventHandler<MouseEvent>(MouseEvent.MOUSE_CLICKED, controleur)
            }
        }
    }

    fun abonneBoutonTrouve(controleur : EventHandler<ActionEvent>) {

        devPersB.onAction = controleur
    }

    fun abonneIdentification(controleur : EventHandler<ActionEvent>){
        identB.onAction = controleur
    }

    fun abonneRejoindrePartieBouton(controleur : EventHandler<ActionEvent>) {

        rejPartieB.onAction = controleur
    }

    fun abonneChoisirJoueurBouton(controleur : EventHandler<ActionEvent>) {

        devPersB.onAction = controleur
    }

    fun abonneJ2GrilleBouton(controleur: EventHandler<ActionEvent>) {

        passGrilleLB.onAction = controleur
    }

    fun abonneMoiGrilleBouton (controleur: EventHandler<ActionEvent>) {

        passGrilleRB.onAction = controleur
    }

}