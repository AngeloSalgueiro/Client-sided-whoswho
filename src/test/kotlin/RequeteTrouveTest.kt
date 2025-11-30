import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteTrouveTest {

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
    fun requeteTrouveidPartieNegatif() {
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(-1, 5, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", 0, 5)
        }
    }

    @Test
    fun requeteTrouveidJoueurNegatif(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(0, -1, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", 3, 2)
        }
    }


    @Test
    fun requeteTrouveCle31(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(0, 84, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cD", 2, 4)
        }
    }


    @Test
    fun requeteTrouveCle33(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(15, 69, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf1", 2,4)
        }
    }

    @Test
    fun requeteTrouveLigneInvalide(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(10, 54, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", -1, 0)
        }
    }



    @Test
    fun requeteTrouveLigneOOB(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(19, 62, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", 4, 2)
        }
    }

    @Test
    fun requeteTrouveColonneInvalide(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(78, 4, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", 0, -1)
        }
    }

    @Test
    fun requeteTrouveColonneOOB(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteTrouve(17, 25, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf", 3, 6)
        }
    }


    @Test
    fun requeteTrouveValide1(){

        var id1 = client!!.requeteCreationJoueur("Poirier", "Alex")

        var id2 = client!!.requeteCreationJoueur("SALGUEIRO--FREMONT", "Angelo")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)


        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 2,2)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "Est ce un homme ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")


        assertEquals(true, client!!.requeteTrouve(partie, id1.id, id1.cle, 2, 2))
    }

    @Test
    fun requeteTrouveValide2(){

        var id1 = client!!.requeteCreationJoueur("Peepee", "Loulou")

        var id2 = client!!.requeteCreationJoueur("Popo", "Mimi")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)


        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 2,2)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "Est ce un homme ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")


        assertEquals(true, client!!.requeteTrouve(partie, id1.id, id1.cle, 2, 2))
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}