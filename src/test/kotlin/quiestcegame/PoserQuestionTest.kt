package quiestcegame

import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.EtatPartie
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PoserQuestionTest {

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

        model1.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        val partie = model1.creationPartie()

        model1.setIdPartie(partie)

        model2.setIdPartie(partie)

        println(model2.rejoindrePartie())

        println(model1.etatPartie())

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)


        var id1 = model1.getIdJoueur()!!.id
        var id2 = model2.getIdJoueur()!!.id


        var etat = model1.poserQuestion("Est-ce un homme ?")



        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REPONSE, id1, "Est-ce un homme ?", id2, ""), etat)



    }


    @Test
    fun CT2(){
        model1.creationJoueur("nom1", "prenom1")
        model2.creationJoueur("nom2", "prenom2")

        println(model1.etatPartie())


        model1.creationPartie()

        println(model1.etatPartie())

        model1.setIdPartie(-1)

        assertNull(model1.poserQuestion("Est ce un homme ?"))


    }



    @Test
    fun CT3(){
        model1.creationJoueur("test", "test")
        model2.creationJoueur("poisson", "steve")

        model1.creationPartie()

        model1.choixPersonnage(0,0)

        assertNull(model1.poserQuestion(""))

    }



}