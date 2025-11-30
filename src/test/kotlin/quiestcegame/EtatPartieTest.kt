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

class EtatPartieTest {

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


        var partie = model1.creationPartie()

        model1.setIdPartie(partie)

        val id1 = model1.getIdJoueur()!!.id



        assertEquals(EtatPartie(id1, -1, ETAPE.CREEE, -1, "", -1, ""), model1.etatPartie())



    }

    @Test
    fun CT2(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        assertEquals(EtatPartie(id1, id2, ETAPE.INITIALISATION, -1, "", -1, ""), model1.etatPartie())


    }

    @Test
    fun CT3(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_QUESTION, id1, "", id2, ""), model1.etatPartie())



    }

    @Test
    fun CT4(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REPONSE, id1, "test", id2, ""), model1.etatPartie())

    }

    @Test
    fun CT5(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REFLEXION, id1, "test", id2, "oui"), model1.etatPartie())

    }

    @Test
    fun CT6(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(1,1)

        assertEquals(EtatPartie(id1, id2, ETAPE.TERMINEE, id1, "test", id2, "oui"), model1.etatPartie())


    }

    @Test
    fun CT7(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(0,0)

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_QUESTION, id2, "", id1, ""), model1.etatPartie())

    }

    @Test
    fun CT8(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(0,0)

        model2.poserQuestion("test")

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REPONSE, id2, "test", id1, ""), model1.etatPartie())



    }


    @Test
    fun CT9(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(0,0)

        model2.poserQuestion("test")
        model1.donnerReponse("oui")

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_REFLEXION, id2, "test", id1, "oui"), model1.etatPartie())


    }

    @Test
    fun CT10(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(0,0)

        model2.poserQuestion("test")
        model1.donnerReponse("oui")

        model2.trouve(0,0)

        assertEquals(EtatPartie(id1, id2, ETAPE.TERMINEE, id2, "test", id1, "oui"), model1.etatPartie())


    }


    @Test
    fun CT11(){
        model1.identification("nom1", "prenom1")
        model2.identification("nom1", "prenom2")

        var partie = model1.creationPartie()

        model1.setIdPartie(partie)
        model2.setIdPartie(partie)

        model2.rejoindrePartie()

        val id1 = model1.getIdJoueur()!!.id
        val id2 = model2.getIdJoueur()!!.id

        model1.choixPersonnage(0,0)
        model2.choixPersonnage(1,1)

        model1.poserQuestion("test")

        model2.donnerReponse("oui")

        model1.trouve(0,0)

        model2.poserQuestion("test")
        model1.donnerReponse("oui")

        model2.trouve(1,1)

        assertEquals(EtatPartie(id1, id2, ETAPE.ATTENTE_QUESTION, id1, "", id2, ""), model1.etatPartie())


    }






}