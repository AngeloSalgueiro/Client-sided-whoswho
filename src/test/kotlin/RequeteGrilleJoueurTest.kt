import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNull


class RequeteGrilleJoueurTest {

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
            client!!.requeteGrilleJoueur(-1, 5)
        }
    }

    @Test
    fun CT2(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteGrilleJoueur(5, -1)
        }
    }

    @Test
    fun requeteGrilleDimensionsValides1(){

        var joueur1 = client!!.requeteCreationJoueur("PATISSIER", "Swann")

        var joueur2 = client!!.requeteCreationJoueur("BLANCHET", "Alex")

        var partie = client!!.requeteCreationPartie(joueur1.id, joueur1.cle)

        client!!.requeteRejoindrePartie(partie, joueur2.id, joueur2.cle)

        var grille1 = client!!.requeteGrilleJoueur(partie, joueur1.id)

        assertEquals(4, grille1.size, "la grille 1 fait 4 lignes")


    }

    @Test
    fun requeteGrilleDimensionsValides2(){
        var joueur1 = client!!.requeteCreationJoueur("PATISSIER", "Swann")

        var joueur2 = client!!.requeteCreationJoueur("BLANCHET", "Alex")

        var partie = client!!.requeteCreationPartie(joueur1.id, joueur1.cle)

        client!!.requeteRejoindrePartie(partie, joueur2.id, joueur2.cle)

        var grille2 = client!!.requeteGrilleJoueur(partie, joueur2.id)

        assertEquals(4, grille2.size, "la grille 2 fait 4 lignes")

    }

    @Test
    fun requeteGrilleDimensionsValides3(){

        var joueur1 = client!!.requeteCreationJoueur("PATISSIER", "Swann")

        var joueur2 = client!!.requeteCreationJoueur("BLANCHET", "Alex")

        var partie = client!!.requeteCreationPartie(joueur1.id, joueur1.cle)

        client!!.requeteRejoindrePartie(partie, joueur2.id, joueur2.cle)

        var grille1 = client!!.requeteGrilleJoueur(partie, joueur1.id)

        assertEquals(6, grille1[0].size, "la grille 1 fait 6 colonnes")


    }

    @Test
    fun requeteGrilleDimensionsValides4(){

        var joueur1 = client!!.requeteCreationJoueur("PATISSIER", "Swann")

        var joueur2 = client!!.requeteCreationJoueur("BLANCHET", "Alex")

        var partie = client!!.requeteCreationPartie(joueur1.id, joueur1.cle)

        client!!.requeteRejoindrePartie(partie, joueur2.id, joueur2.cle)


        var grille2 = client!!.requeteGrilleJoueur(partie, joueur2.id)

        assertEquals(6, grille2[0].size, "la grille 2 fait 6 colonnes")

    }



    @Test
    fun requeteGrilleEgales(){

        var joueur1 = client!!.requeteCreationJoueur("nom1", "prenom1")
        var joueur2 = client!!.requeteCreationJoueur("nom2", "prenom2")

        var partie = client!!.requeteCreationPartie(joueur1.id, joueur1.cle)

        client!!.requeteRejoindrePartie(partie, joueur2.id, joueur2.cle)


        var grille1 = client!!.requeteGrilleJoueur(partie, joueur1.id)
        var grille2 = client!!.requeteGrilleJoueur(partie, joueur1.id)

        assertEquals(grille1, grille2)

        var grille3 = client!!.requeteGrilleJoueur(partie, joueur2.id)
        var grille4 = client!!.requeteGrilleJoueur(partie, joueur2.id)

        assertEquals(grille3, grille4)

    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

}