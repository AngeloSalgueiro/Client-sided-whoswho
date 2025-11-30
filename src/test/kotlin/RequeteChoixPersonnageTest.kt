import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RequeteChoixPersonnageTest {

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
            client!!.requeteChoixPersonnage(-1, 5, "abcdefghijklmnopqrstuvwxyz123456", 0, 0)
        }
    }

    @Test
    fun CT2(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, -1, "abcdefghijklmnopqrstuvwxyz123456", 0, 0)
        }
    }

    @Test
    fun CT3(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz12345", 0, 0)
        }
    }

    @Test
    fun CT4(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz1234567", 0, 0)
        }
    }

    @Test
    fun CT5(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz123456", -1, 0)
        }
    }

    @Test
    fun CT6(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz123456", 4, 0)
        }
    }

    @Test
    fun CT7(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz123456", 0, -1)
        }
    }

    @Test
    fun CT8(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteChoixPersonnage(5, 5, "abcdefghijklmnopqrstuvwxyz123456", 0, 6)
        }
    }

    @Test
    fun CT9(){
        val id1 = client!!.requeteCreationJoueur("Capdeville", "Mael")

        val id2 = client!!.requeteCreationJoueur("Cardin", "Tristan")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        val etat = client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        assertEquals(etat,client!!.requeteChoixPersonnage(partie,id1.id,id1.cle,0,0))
    }


    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}