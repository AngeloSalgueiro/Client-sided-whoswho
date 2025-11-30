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

class ChercherEncoreTest {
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

        model2.rejoindrePartie()

        model1.etatPartie()

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)


        var id1 = model1.getIdJoueur()!!.id
        var id2 = model2.getIdJoueur()!!.id

        model1.poserQuestion("Ça va bien ?")
        model2.donnerReponse("non")

        var etat = model1.chercherEncore()

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_QUESTION, id2, "", id1, ""), etat)
    }


    @Test
    fun CT2(){
        model1.creationJoueur("nom1", "prenom1")
        model2.creationJoueur("nom2", "prenom2")
        model1.creationPartie()
        model1.setIdPartie(-1)

        assertNull(model1.chercherEncore())
    }



    @Test
    fun CT3(){
        model1.creationJoueur("test", "test")
        model2.creationJoueur("poisson", "steve")

        model1.creationPartie()

        model1.choixPersonnage(0,0)

        assertEquals(EtatPartie(model1.getIdJoueur()!!.id,-1,ETAPE.CREEE,-1,"",-1,""),model1.chercherEncore())
    }

    @Test
    fun CT4() {

        model1.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        val partie = model1.creationPartie()

        model1.setIdPartie(partie)

        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model1.etatPartie()

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)


        var id1 = model1.getIdJoueur()!!.id
        var id2 = model2.getIdJoueur()!!.id

        model1.poserQuestion("Ça va bien ?")
        model2.donnerReponse("non")

        var etat = model2.chercherEncore()

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REFLEXION, id1, "Ça va bien ?", id2, "non"), etat)
    }

}