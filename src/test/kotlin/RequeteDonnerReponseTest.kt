import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteDonnerReponseTest {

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
    fun CT1(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(-1, 5, "abcdefghijklmnopqrstuvwxyz123456", "oui")
        }
    }

    @Test
    fun CT2(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(5, -1, "abcdefghijklmnopqrstuvwxyz123456", "oui")
        }
    }

    @Test
    fun CT3(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(5, 5, "abcdefghijklmnopqrstuvwxyz12345", "oui")
        }
    }

    @Test
    fun CT4(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(5, 5, "abcdefghijklmnopqrstuvwxyz1234567", "oui")
        }
    }

    @Test
    fun CT5(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(5, 5, "abcdefghijklmnopqrstuvwxyz123456", "ioui")
        }
    }

    @Test
    fun CT8(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteDonnerReponse(5, 5, "abcdefghijklmnopqrstuvwxyz123456", "")
        }
    }

    @Test
    fun CT6(){
        val id1 = client!!.requeteCreationJoueur("Prince", "Isaac")

        val id2 = client!!.requeteCreationJoueur("De le Cour", "Fleur")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)

        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "Est ce un homme ?")

        var etat = client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "non")

        assertEquals(etat,client!!.requeteEtatPartie(partie))
    }


    @Test
    fun CT7(){
        val id1 = client!!.requeteCreationJoueur("METHION", "Andy")

        val id2 = client!!.requeteCreationJoueur("YANS", "Martin")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 2, 1)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 3,4)

        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "Est ce un homme ?")

        var etat = client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        assertEquals(etat,client!!.requeteEtatPartie(partie))
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}