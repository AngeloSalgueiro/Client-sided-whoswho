import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteListePartiesTest {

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
    fun requeteTrouveValide1(){

        val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

        val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

        val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)


        val id3 = client!!.requeteCreationJoueur("jNom3", "jPrenom3")

        val id4 = client!!.requeteCreationJoueur("jNom4", "jPrenom4")

        val partie2 = client!!.requeteCreationPartie(id3.id, id3.cle)

        client!!.requeteRejoindrePartie(partie2, id4.id, id4.cle)


        val id5 = client!!.requeteCreationJoueur("jNom5", "jPrenom5")

        val id6 = client!!.requeteCreationJoueur("jNom6", "jPrenom6")

        val partie3 = client!!.requeteCreationPartie(id5.id, id5.cle)

        client!!.requeteRejoindrePartie(partie3, id6.id, id6.cle)


        val id7 = client!!.requeteCreationJoueur("jNom7", "jPrenom7")

        val id8 = client!!.requeteCreationJoueur("jNom8", "jPrenom8")

        val partie4 = client!!.requeteCreationPartie(id7.id, id7.cle)

        client!!.requeteRejoindrePartie(partie4, id8.id, id8.cle)

        client!!.requeteChoixPersonnage(partie4, id7.id, id7.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie4, id8.id, id8.cle, 1,1)

        client!!.requetePoserQuestion(partie4, id7.id, id7.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie4, id8.id, id8.cle, "oui")

        client!!.requeteTrouve(partie4, id7.id,id7.cle, 1,1)


        assertEquals(listOf<Int>(partie1,partie2,partie3,partie4), client!!.requeteListeParties())
    }

    @Test
    fun requeteTrouveValide2(){

        val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

        val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

        val partie1 = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie1, id2.id, id2.cle)

        assertEquals(listOf<Int>(partie1), client!!.requeteListeParties())
    }

    @Test
    fun requeteTrouveValide3(){

        val id7 = client!!.requeteCreationJoueur("jNom7", "jPrenom7")

        val id8 = client!!.requeteCreationJoueur("jNom8", "jPrenom8")

        val partie4 = client!!.requeteCreationPartie(id7.id, id7.cle)

        client!!.requeteRejoindrePartie(partie4, id8.id, id8.cle)

        client!!.requeteChoixPersonnage(partie4, id7.id, id7.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie4, id8.id, id8.cle, 1,1)

        client!!.requetePoserQuestion(partie4, id7.id, id7.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie4, id8.id, id8.cle, "oui")

        client!!.requeteTrouve(partie4, id7.id,id7.cle, 1,1)


        assertEquals(listOf<Int>(partie4), client!!.requeteListeParties())
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}