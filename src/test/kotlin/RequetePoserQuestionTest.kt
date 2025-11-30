import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import serverRun
import stopServer

class RequetePoserQuestionTest {

    var client : QuiEstCeClient?
    var process : Process?


    init {
        client = null
        process = null
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        client = QuiEstCeClient("0.0.0.0", port)
    }


    @Test
    fun requetePoserQuestionidPartieInvalide(){
        assertThrows<IllegalArgumentException>() {
            client!!.requetePoserQuestion(-1, 1, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", "A-t-il les yeux bleus ?")
        }
    }


    @Test
    fun requetePoserQuestionidJoueurInvalide(){
        assertThrows<IllegalArgumentException>() {
            client!!.requetePoserQuestion(1, -1, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", "A-t-il les cheveux chatains ? ")
        }
    }

    @Test
    fun requetePoserQuestionCleInvalide1(){
        assertThrows<IllegalArgumentException>() {
            client!!.requetePoserQuestion(5, 8, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cD", "A-t-il des lunettes ?")
        }
    }

    @Test
    fun requetePoserQuestionInvalide2(){
        assertThrows<IllegalArgumentException>() {
            client!!.requetePoserQuestion(2, 9, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf1", "A-t-il des sourcils")
        }
    }

    @Test
    fun requetePoserQuestion0Invalide(){
        assertThrows<IllegalArgumentException>() {
            client!!.requetePoserQuestion(10, 14, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", "")
        }
    }

    @Test
    fun requetePoserQuestionValide(){

        var id1 = client!!.requeteCreationJoueur("MONNIN", "Damien")

        var id2 = client!!.requeteCreationJoueur("DEVILLERS", "Tino")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0,0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        var etat = client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux bleus ?")

        assertEquals(client!!.requeteEtatPartie(partie), etat)

    }


    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }


}