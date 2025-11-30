import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.exceptions.QuiEstCeException
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteCreationJoueurTest {

    var client : QuiEstCeClient
    var process : Process

    init {
        val (newProcess, port) = serverRun()
        process=newProcess
        client= QuiEstCeClient("0.0.0.0",port)
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process=newProcess
        client= QuiEstCeClient("0.0.0.0",port)
    }

    @Test
    fun requeteCreationJoueurErrorTest1(){
        assertThrows<IllegalArgumentException>{
            val joueur = client.requeteCreationJoueur("","Sebastien")
        }
    }

    @Test
    fun requeteCreationJoueurErrorTest2(){
        assertThrows<IllegalArgumentException>{
            val joueur = client.requeteCreationJoueur("Faucou","")
        }
    }

    @Test
    fun requeteCreationJoueurErrorTest3(){
        assertThrows<IllegalArgumentException>{
            val joueur = client.requeteCreationJoueur("","")
        }
    }

    @Test
    fun requeteCreationJoueurErrorTest4(){
        assertThrows<QuiEstCeException>{
            val joueur = client.requeteCreationJoueur("Faucou","Sebastien")
            val joueur2 = client.requeteCreationJoueur("Faucou","Sebastien")
        }
    }

    @Test
    fun requeteCreationJoueurIdTypeTest(){
        val joueur = client.requeteCreationJoueur("Faucou","Sebastien")
        assertEquals(true,(joueur.id is Int))
    }

    @Test
    fun requeteCreationJoueurCleTypeTest(){
        val joueur = client.requeteCreationJoueur("Faucou","Sebastien")
        assertEquals(true,(joueur.cle is String))
    }

    @Test
    fun requeteCreationJoueurIdvalueTest(){
        val joueur = client.requeteCreationJoueur("Faucou","Sebastien")
        assertEquals(true,(joueur.id >= 0))
    }

    @Test
    fun requeteCreationJoueurCleValueTest(){
        val joueur = client.requeteCreationJoueur("Faucou","Sebastien")
        assertEquals(true,(joueur.cle.length == 32))
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}