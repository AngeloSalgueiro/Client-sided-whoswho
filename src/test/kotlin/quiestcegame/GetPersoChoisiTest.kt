package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class GetPersoChoisiTest {

    var model1: Modele
    var model2: Modele
    var process : Process?

    init {
        process = null
        model1 = Modele()
        model2 = Modele()
    }

    @BeforeEach
    fun initialisation_client() {
        val (newProcess, port) = serverRun()
        process = newProcess
        model1 = Modele("0.0.0.0", port)
        model2 = Modele("0.0.0.0", port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun getPersoChoisiTest1() {
        model1.creationJoueur("jNom1", "jPrenom1")

        model2.creationJoueur("jNom2", "jPrenom2")

        val partie1 = model1.creationPartie()

        model2.setIdPartie(partie1)

        model2.rejoindrePartie()

        model1.choixPersonnage(1,1)

        model2.choixPersonnage(3,3)

        assertEquals(model1.grilleJoueur(model1.getIdJoueur()!!.id)!![1][1],model1.getPersoChoisi())
        assertEquals(model2.grilleJoueur(model2.getIdJoueur()!!.id)!![3][3],model2.getPersoChoisi())
    }

    @Test
    fun getPersoChoisiTes2() {
        model1.creationJoueur("jNom1", "jPrenom1")

        model2.creationJoueur("jNom2", "jPrenom2")

        val partie1 = model1.creationPartie()

        model2.setIdPartie(partie1)

        model2.rejoindrePartie()

        model1.choixPersonnage(0,0)

        model2.choixPersonnage(3,5)

        assertEquals(model1.grilleJoueur(model1.getIdJoueur()!!.id)!![0][0],model1.getPersoChoisi())
        assertEquals(model2.grilleJoueur(model2.getIdJoueur()!!.id)!![3][5],model2.getPersoChoisi())
    }


}