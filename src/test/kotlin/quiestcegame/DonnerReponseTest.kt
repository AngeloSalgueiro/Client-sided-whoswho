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
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class DonnerReponseTest {
    var model: Modele
    var model2 : Modele
    var process : Process?

    init {
        process = null
        model = Modele()
        model2 = Modele()
    }

    @BeforeEach
    fun initialisation_client() {
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0", port)
        model2 = Modele("0.0.0.0", port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }


    @Test
    fun CT1() {
        model.identification("test", "test")
        model2.identification("poisson", "steve")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model.poserQuestion("Est-ce un homme ?")

        var etat = model2.donnerReponse("oui")

        var id1 = model.getIdJoueur()!!.id
        var id2 = model2.getIdJoueur()!!.id

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REFLEXION, id1, "Est-ce un homme ?", id2, "oui"), etat)

    }

    @Test
    fun CT2(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model.poserQuestion("test")



        assertNull(model2.donnerReponse(""))


    }

    @Test
    fun CT3(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.poserQuestion("test")

        assertNotNull(model2.donnerReponse("oui"))
        assertNotNull(model2.donnerReponse("non"))




    }

    @Test
    fun CT4(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.poserQuestion("test")

        assertNull(model2.donnerReponse("Oui"))




    }

    @Test
    fun CT5(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.poserQuestion("test")

        assertNull(model2.donnerReponse("OUI"))




    }

    @Test
    fun CT6(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.poserQuestion("test")

        assertNull(model2.donnerReponse("Non"))




    }

    @Test
    fun CT7(){
        model.identification("nom1", "prenom1")
        model2.identification("nom2", "prenom2")

        var partie = model.creationPartie()

        model.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        model.poserQuestion("test")

        assertNull(model2.donnerReponse("NON"))




    }




}