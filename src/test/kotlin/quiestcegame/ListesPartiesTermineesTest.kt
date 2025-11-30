package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class ListesPartiesTermineesTest {
    var model1: Modele
    var model2 : Modele
    var model3 : Modele
    var model4 : Modele
    var model5 : Modele
    var model6 : Modele
    var model7 : Modele
    var model8 : Modele
    var process : Process?

    init {
        process = null
        model1 = Modele()
        model2 = Modele()
        model3 = Modele()
        model4 = Modele()
        model5 = Modele()
        model6 = Modele()
        model7 = Modele()
        model8 = Modele()
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        model1 = Modele("0.0.0.0",port)
        model2 = Modele("0.0.0.0",port)
        model3 = Modele("0.0.0.0",port)
        model4 = Modele("0.0.0.0",port)
        model5 = Modele("0.0.0.0",port)
        model6 = Modele("0.0.0.0",port)
        model7 = Modele("0.0.0.0",port)
        model8 = Modele("0.0.0.0",port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun listePartiesCrees() {

        model1.creationJoueur("jNom1", "jPrenom1")

        model2.creationJoueur("jNom2", "jPrenom2")

        val partie1 = model1.creationPartie()

        assertEquals(listOf<Int>(), model1.listesPartiesTerminees())
    }

    @Test
    fun listePartiesCrees2() {

        model1.creationJoueur("jNom1", "jPrenom1")

        model2.creationJoueur("jNom2", "jPrenom2")

        val partie1 = model1.creationPartie()


        model3.creationJoueur("jNom3", "jPrenom3")

        model4.creationJoueur("jNom4", "jPrenom4")

        val partie2 = model3.creationPartie()

        model4.setIdPartie(partie2)

        model4.rejoindrePartie()

        model3.choixPersonnage(2,1)

        model4.choixPersonnage(3,4)

        model3.poserQuestion("Il est simpa")

        model4.donnerReponse("non")



        model5.creationJoueur("jNom5", "jPrenom5")

        model6.creationJoueur("jNom6", "jPrenom6")

        val partie3 = model5.creationPartie()

        model6.setIdPartie(partie3)

        model6.rejoindrePartie()

        model5.choixPersonnage(2,1)

        model6.choixPersonnage(3,2)

        model5.poserQuestion("Je suis malaaaaaadeu")

        model6.donnerReponse("oui")

        model5.trouve(3,2)




        model7.creationJoueur("jNom7", "jPrenom7")

        model8.creationJoueur("jNom8", "jPrenom8")

        val partie4 = model7.creationPartie()

        model8.setIdPartie(partie4)

        model8.rejoindrePartie()

        model7.choixPersonnage(1,1)

        model8.choixPersonnage(3,3)

        model7.poserQuestion("Je suis malaaaaaadeu")

        model8.donnerReponse("oui")

        model7.trouve(3,3)

        assertEquals(listOf<Int>(partie3,partie4), model7.listesPartiesTerminees())
    }

    @Test
    fun listePartiesCrees3() {
        model1.creationJoueur("jNom1", "jPrenom1")

        model2.creationJoueur("jNom2", "jPrenom2")

        val partie4 = model1.creationPartie()

        model2.setIdPartie(partie4)

        model2.rejoindrePartie()

        model1.choixPersonnage(1,1)

        model2.choixPersonnage(3,3)

        model1.poserQuestion("Je suis malaaaaaadeu")

        model2.donnerReponse("oui")

        model1.trouve(3,3)

        assertEquals(listOf<Int>(partie4), model1.listesPartiesTerminees())
    }
}