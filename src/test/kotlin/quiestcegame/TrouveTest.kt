package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TrouveTest {

    var model1: Modele
    var model2 : Modele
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
    fun CT1() {
        assertNull(model1.trouve(-1, 0))
    }

    @Test
    fun CT2() {
        assertNull(model1.trouve(0, -1))
    }

    @Test
    fun CT3() {
        assertNull(model1.trouve(4, 0))
    }

    @Test
    fun CT4() {
        assertNull(model1.trouve(0, 6))
    }

    @Test
    fun CT5(){

        model1.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("A-t-il des lunettes ?")

        model2.donnerReponse("non")

        assertTrue(model1.trouve(1,1) == true)


    }

    @Test
    fun CT6(){

        model1.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("A-t-il des lunettes ?")

        model2.donnerReponse("non")

        model1.chercherEncore()

        model2.poserQuestion("test")
        model1.donnerReponse("oui")

        assertTrue(model2.trouve(1,1) == false)



    }





}