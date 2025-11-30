package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals
import kotlin.test.assertNull

class GrilleJoueurTest {
    var model: Modele
    var model2 : Modele
    var process : Process?

    init{
        model = Modele()
        model2 = Modele()
        process = null
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0",port)
        model2 = Modele("0.0.0.0",port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun CT1() {
        val players = model.grilleJoueur(-1)
        assertNull(players)
    }

    @Test
    fun CT2(){

        model.identification("PATISSIER", "Swann")

        model2.identification("BLANCHET", "Alex")

        var partie = model.creationPartie()

        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        var grille1 = model.grilleJoueur(model.getIdJoueur()!!.id)

        assertEquals(4, grille1!!.size, "la grille 1 fait 4 lignes")


    }

    @Test
    fun CT3(){
        model.identification("PATISSIER", "Swann")

        model2.identification("BLANCHET", "Alex")

        var partie = model.creationPartie()

        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        var grille2 = model2.grilleJoueur(model2.getIdJoueur()!!.id)

        assertEquals(4, grille2!!.size, "la grille 2 fait 4 lignes")

    }

    @Test
    fun CT4(){

        model.identification("PATISSIER", "Swann")

        model2.identification("BLANCHET", "Alex")

        var partie = model.creationPartie()

        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        var grille1 = model.grilleJoueur(model.getIdJoueur()!!.id)

        assertEquals(6, grille1!![0].size, "la grille 1 fait 6 colonnes")


    }

    @Test
    fun CT5(){

        model.identification("PATISSIER", "Swann")

        model2.identification("BLANCHET", "Alex")

        var partie = model.creationPartie()

        model2.setIdPartie(partie)

        model2.rejoindrePartie()


        var grille2 = model2.grilleJoueur(model2.getIdJoueur()!!.id)

        assertEquals(6, grille2!![0].size, "la grille 2 fait 6 colonnes")

    }



    @Test
    fun CT6(){

        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        var grille1 = model.grilleJoueur(model.getIdJoueur()!!.id)
        var grille2 = model.grilleJoueur(model.getIdJoueur()!!.id)

        assertEquals(grille1, grille2)

        var grille3 = model2.grilleJoueur(model2.getIdJoueur()!!.id)
        var grille4 = model2.grilleJoueur(model2.getIdJoueur()!!.id)

        assertEquals(grille3, grille4)

    }
}