import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.exceptions.QuiEstCeException
import io.ktor.http.URLParserException
import io.ktor.util.network.UnresolvedAddressException
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.net.ConnectException
import kotlin.test.assertEquals

class QuiEstCeExceptionTest {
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

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun requeteQuiEstCe1(){
        assertThrows<QuiEstCeException>{
            val joueur = client!!.requeteCreationJoueur("Faucou","Sebastien")
            val joueur2 = client!!.requeteCreationJoueur("Faucou","Sebastien")
        }
    }

    @Test
    fun requeteQuiEstCe2(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

        }
    }

    @Test
    fun requeteQuiEstCe3(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

        }
    }

    @Test
    fun requeteQuiEstCe4(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requeteDonnerReponse(partie1, id2.id, id2.cle, "oui")

        }
    }

    @Test
    fun requeteQuiEstCe5(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

            client!!.requeteChercherEncore(partie1,id1.id,id1.cle)
        }
    }

    @Test
    fun requeteQuiEstCe6(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

            client!!.requeteDonnerReponse(partie1, id2.id, id2.cle, "oui")

            client!!.requetePoserQuestion(partie1, id2.id, id2.cle, "A-t-il les yeux verts ?")

        }
    }

    @Test
    fun requeteQuiEstCe7(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requeteTrouve(partie1,id2.id,id2.cle,0,0)
        }
    }

    @Test
    fun requeteQuiEstCe8(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

            client!!.requeteDonnerReponse(partie1, id2.id, id2.cle, "oui")

            client!!.requeteChercherEncore(partie1,id1.id,id1.cle)

            client!!.requeteTrouve(partie1,id2.id,id2.cle,0,0)
        }
    }

    @Test
    fun requeteQuiEstCe9(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requeteChoixPersonnage(partie1, id2.id, id2.cle, 1,1)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

            client!!.requeteDonnerReponse(partie1, id2.id, id2.cle, "oui")

            client!!.requeteChercherEncore(partie1,id1.id,id1.cle)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")

            client!!.requeteDonnerReponse(partie1, id2.id, id2.cle, "oui")

            client!!.requeteTrouve(partie1,id2.id,id2.cle,0,0)
        }
    }

    @Test
    fun requeteQuiEstCe10(){
        assertThrows<QuiEstCeException>{
            val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

            val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

            val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

            client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

            client!!.requeteChoixPersonnage(partie1, id1.id, id1.cle, 0, 0)

            client!!.requetePoserQuestion(partie1, id1.id, id1.cle, "Tu le smash ?")
        }
    }
}