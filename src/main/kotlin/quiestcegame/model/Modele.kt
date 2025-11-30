package quiestcegame.model

import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.EtatPartie
import info.but1.sae2025.data.IdentificationJoueur
import info.but1.sae2025.data.Joueur
import info.but1.sae2025.data.Personnage
import java.io.File
import java.io.FileInputStream

// Modif UML pour la testabilité
/**
 * La classe Modele gère l'interaction côté client avec le serveur QuiEstCeClient().
 *
 * @param hote l'adresse IP du serveur distant ; par défaut "172.26.69.145"
 * @param port le port utilisé par le serveur distant ; par défaut 8080
 * @constructor crée une nouvelle instance de Modele avec l'hôte et le port spécifiés
 */
class Modele(hote : String = "172.26.69.145", port : Int = 8080) {
    private var idPartie : Int
    private val serveur : QuiEstCeClient
    private var idJoueur : IdentificationJoueur?
    //modif par rapport à l'UML: l'attribut est public car sinon, on ne peut pas l'utiliser correctement
    //supprésion de la méthode getPersonneGrises
    var listePersoGrises : Array<Personnage?>
    private var persoChoisi : Personnage?
    private var joueur : Joueur?
    // modif par rapport à l'UML
    private var ipHote : String

    init{
        idPartie = -1
        ipHote = hote
        // Serveur local correspondant à l'IP des machines de l'IUT
        // 172.26.69.145 adresse du serveur
        serveur = QuiEstCeClient(hote, port)
        idJoueur = null
        listePersoGrises = arrayOfNulls(24)
        persoChoisi = null
        joueur = null
    }

    // Modif par rapport à l'UML
    /**
     * Définit l’ID de la partie.
     *
     * @param idPartie l’ID de la partie à définir.
     */
    fun setIdPartie(idPartie: Int){
        this.idPartie = idPartie
    }

    // Modification par rapport à l'UML pour une meilleurs compréhension des erreurs
    /**
     * Définit un nouveau joueur dans le modèle.
     *
     * @param nom le nom de famille à assigner
     * @param prenom le prénom à assigner
     * @return un Int qui est soit 0, soit négatif.
     *         S'il est négatif, cela indique une erreur. Différentes valeurs négatives représentent différents problèmes.
     */
    fun identification(nom : String, prenom : String) : Int{
        if (nom != "" || prenom != ""){
            val joueurs = trouveIdentifications()

            for (ident in joueurs) {
                val tempJoueur = joueur(ident.id)
                if (tempJoueur.nom == nom && tempJoueur.prenom == prenom) {

                    joueur = tempJoueur
                    idJoueur = ident
                }
            }


            if (joueur != null && joueur!!.nom == nom && joueur!!.prenom == prenom){
                // la création du joueur s'est bien passé
                return 0
            }
            return creationJoueur(nom,prenom)
        }
        // nom ou prénom invalide
        return -2
    }

    // modification par rapport à l'UML
    /**
     * Recherche tous les joueurs enregistrés dans sau_cle.csv.
     *
     * @return une liste d’IdentificationJoueur.
     */
    fun trouveIdentifications() : List<IdentificationJoueur>{
        try {
            val inputStream : FileInputStream
            val listIdents = mutableListOf<IdentificationJoueur>()

            if (ipHote == "172.26.69.145") {
                inputStream = FileInputStream(File("chiffre/sauv_cle.csv"))
            } else {
                inputStream = FileInputStream(File("chiffre/sauv_cle_local.csv"))
            }

            val reader = inputStream.bufferedReader()
            val header = reader.readLine()
            val keys = reader.lineSequence()
                .filter { it.isNotBlank() }
                .map {
                    val (id, cle) = it.split(',', ignoreCase = false, limit = 3)
                    IdentificationJoueur(id.trim().toInt(), cle.trim())
                }.toList()

            for (i in 0 until keys.size){
                if (keys[i].cle.length == 32){
                    listIdents += keys[i]
                }
            }
            return listIdents
        } catch ( e : Exception){}
        return listOf()
    }

    // Modif par rapport à l'UML
    /**
     * Retourne l’`idJoueur` actuel du modèle.
     *
     * @return l’`idJoueur` actuel.
     */
    fun getIdJoueur() : IdentificationJoueur? = idJoueur

    /**
     * Retourne l’`idPartie` actuel du modèle.
     *
     * @return l’`idPartie` actuel.
     */
    fun getIdPartie() : Int = idPartie

    /**
     * Retourne le `persoChoisi` actuel du modèle.
     *
     * @return le `persoChoisi` actuel.
     */
    fun getPersoChoisi() : Personnage? = persoChoisi

    /**
     * Tente de contacter le serveur distant.
     *
     * @return "Prêt à jouer à Qui-est-ce ?" si le modèle peut communiquer avec le serveur,
     *         ou "Échec de communication avec le serveur." sinon.
     */
    fun essai() : String{
        val state : String
        try{
            state = serveur.requeteEssai()
            return  state
        } catch (e : Exception){
            return "Échec de communication avec le serveur."
        }
    }

    // Modification par rapport à l'UML pour une meilleurs compréhension des erreurs
    /**
     * Définit un nouveau joueur dans le modèle.
     *
     * @param nom le nom de famille à assigner
     * @param prenom le prénom à assigner
     * @return un Int qui est soit 0, soit négatif.
     *         S'il est négatif, cela indique une erreur. Différentes valeurs négatives correspondent à différents problèmes.
     */
    fun creationJoueur(nom : String, prenom : String) : Int{
        if (nom == "" || prenom == ""){
            // nom ou prénom invalide
            return -2
        }

        val file : File
        if (ipHote == "172.26.69.145"){
            file = File("chiffre/sauv_cle.csv")
        } else{
            file = File("chiffre/sauv_cle_local.csv")
        }



        if (joueurs().size == 0){
            file.writeText("")
        }

        val ident : IdentificationJoueur
        try{
            ident = serveur.requeteCreationJoueur(nom,prenom)
            idJoueur = ident
            joueur = joueur(ident.id)

            if (!trouveIdentifications().contains(idJoueur)) {
                // Si le fichier est vide, écrire l'en-tête
                val writeHeader = file.length() == 0L

                file.appendText(buildString {
                    if (writeHeader){
                        append("id,cle,nom,prenom\n")
                    }
                    append("${ident.id},${ident.cle},${joueur!!.nom},${joueur!!.prenom}\n")
                })
            }
            // La création s'est bien passée
            return 0
        } catch (e : Exception){
            // Erreur lors de la requête de création du joueur vers le serveur
            return -1
        }
    }

    /**
     * Interroge le serveur distant pour obtenir tous les joueurs qu'il possède.
     *
     * @return une liste d'Int représentant les identifiants de chaque joueur.
     */
    fun joueurs() : List<Int> {
        val players :  List<Int>
        try {
            players = serveur.requeteJoueurs()
            return players
        } catch (e : Exception){
            return listOf()
        }
    }

    /**
     * Interroge le serveur distant pour un joueur spécifique.
     *
     * @param idJoueur l’IdentificationJoueur du joueur recherché
     * @return un objet Joueur. Si le nom ou le prénom est vide, cela indique qu’un problème est survenu lors de la recherche.
     */
    fun joueur(idJoueur : Int) : Joueur {
        val player : Joueur
        try {
            player = serveur.requeteJoueur(idJoueur)
            return player
        } catch (e : Exception){
            return Joueur("", "")
        }
    }

    /**
     * Crée une nouvelle partie.
     *
     * @return l’ID de la partie sous forme d’Int. Si la valeur retournée est négative, cela indique une erreur. Différentes valeurs négatives correspondent à différents problèmes.
     */
    fun creationPartie() : Int{
        if (idJoueur == null) {
            return -1
        }

        var partie : Int
        try {
            partie = serveur.requeteCreationPartie(idJoueur!!.id,idJoueur!!.cle)
        } catch (e : Exception){
            return -2
        }
        idPartie = partie
        return partie
    }

    /**
     * Obtient l'état actuel de la partie.
     *
     * @return un EtatPartie? qui est soit null en cas de problème, soit un EtatPartie représentant l'état actuel de la partie.
     */
    fun etatPartie() : EtatPartie?{
        if (idPartie < 0){
            return null
        }

        val state : EtatPartie?
        try {
            state = serveur.requeteEtatPartie(idPartie)
            return state
        } catch (e : Exception){
            return null
        }
    }

    /**
     * Obtient toutes les parties présentes sur le serveur distant.
     *
     * @return une liste de nombres entiers représentant les id des parties.
     */
    fun listeParties() : List<Int> {
        val parties :  List<Int>
        try {
            parties = serveur.requeteListeParties()
            return parties
        } catch (e : Exception){
            return listOf()
        }
    }

    /**
     * Obtient toutes les parties avec l'état CREE présentes sur le serveur distant.
     *
     * @return une liste de nombres entiers représentant les id des parties.
     */
    fun listesPartiesCrees() : List<Int> {
        val parties :  List<Int>
        try {
            parties = serveur.requeteListePartiesCreees()
            return parties
        } catch (e : Exception){
            return listOf()
        }
    }

    /**
     * Obtient toutes les parties avec l'état TERMINEE présentes sur le serveur distant.
     *
     * @return une liste de nombres entiers représentant les id des parties.
     */
    fun listesPartiesTerminees() : List<Int> {
        val parties :  List<Int>
        try {
            parties = serveur.requeteListePartiesTerminees()
            return parties
        } catch (e : Exception){
            return listOf()
        }
    }

    // Cette méthode renvoir un objet EtatPartie mais lorsque qu'il y a un problème alors cette objet aura des propriétés spécifique pour détécter certaines excpetions
    /**
     * Rejoins une partie.
     *
     * @return un EtatPartie qui est soit un EtatPartie représentant l'état actuel de la partie, soit vide avec un idJoueur1 négatif en cas de problème. Chaque valeur négative de idJoueur1 représente un problème particulier.
     */
    fun rejoindrePartie() : EtatPartie {
        if (idPartie <= 0) {
            // Lorsque que l'idPartie est invalide alors on renvoi un objet EtatPartie avec son idJoueur1 à -2
            return EtatPartie(-2, -1, ETAPE.INITIALISATION, -1, "", -1, "")
        }

        if (!listesPartiesCrees().contains(idPartie)){

            if ((listeParties().contains(idPartie) && !listesPartiesTerminees().contains(idPartie) && (etatPartie()!!.idJoueur1 == idJoueur!!.id || etatPartie()!!.idJoueur2 == idJoueur!!.id))) {
                // Lorsque que l'idPartie n'est pas dans les listes de parties créer alors on renvoie un objet EtatPartie avec son idJoueur1 à -3
                return EtatPartie(-5, -1, ETAPE.INITIALISATION, -1, "", -1, "")
            }
            else{
                return EtatPartie(-3, -1, ETAPE.INITIALISATION, -1, "", -1, "")
            }
        }

        val party : EtatPartie
        try {
            party = serveur.requeteRejoindrePartie(idPartie,idJoueur!!.id,idJoueur!!.cle)
            return party
        } catch (e : Exception){
            // Lorsque que la requeteRejoindrePartie renvoi une exception alors on renvoi un objet EtatPartie avec son idJoueur1 à -4
            return EtatPartie(-4, -1, ETAPE.INITIALISATION, -1, "", -1, "")
        }
    }

    // Modifs UML pour la testabilité
    /**
     * Définit le perso choisi du client.
     *
     * @param ligne est le numéro de la ligne de la grille de personnages.
     * @param colonne est le numéro de la colonne de la grille de personnages.
     * @return un nombre entier qui peut être soit égale à 0 ou négatif. Chaque valeur négative de idJoueur1 représente un problème particulier.
     */
    fun choixPersonnage(ligne : Int, colonne : Int) : Int{
        val persos = this.grilleJoueur(idJoueur!!.id)
        if (persos != null && idPartie >= 0 && etatPartie()!!.etape == ETAPE.INITIALISATION) {
            try {
                serveur.requeteChoixPersonnage(idPartie, idJoueur!!.id,idJoueur!!.cle,ligne,colonne)
                persoChoisi = persos[ligne][colonne]
                return 0
            } catch (e : Exception){
                // Le serveur a échoué à choisir le personnage
                return -2
            }
        }
        // Conditions invalide pour choisir un personnage
        return -1
    }

     /**
     * Donne la grille de personnage d'un certain joueur.
     *
     * @param idJoueur l'id d'un joueur.
     * @return une liste de liste de Personnage ou un null s'il y a eu un problème.
     */
    fun grilleJoueur(idJoueur : Int) : List<List<Personnage>>?{
        if (idPartie <= 0){
            return null
        }

        val persos : List<List<Personnage>>
        try {
            persos = serveur.requeteGrilleJoueur(idPartie,idJoueur)
            return persos
        } catch (e : Exception) {
            return null
        }
    }

    /**
     * Envoie la question souhaitée au serveur distant.
     *
     * @param question est la question que l'on veut envoyer
     * @return un EtatPartie? qui est soit un EtatPartie donnant l'état courant de la partie ou soit un null qui indique qu'il y a eu problème.
     */
    fun poserQuestion(question : String) : EtatPartie?{
        if (idPartie <= 0 || question == "") {
            return null
        }

        val state = etatPartie()

        if (state == null) {

            return null
        }

        if (state.etape == ETAPE.ATTENTE_QUESTION && state.idJoueurQuestionCourante == idJoueur!!.id) {
            val find : EtatPartie
            try{
                find = serveur.requetePoserQuestion(idPartie, idJoueur!!.id, idJoueur!!.cle, question)
                return find
            } catch (e : Exception){
                return null
            }
        }

        return etatPartie()
    }

    /**
     * Donner la réponse au serveur distant.
     *
     * @param reponse est la réponse que l'on veut envoyer
     * @return un EtatPartie? qui est soit un EtatPartie donnant l'état courant de la partie ou soit un null qui indique qu'il y a eu problème.
     */
    fun donnerReponse(reponse : String) : EtatPartie?{
        if (idPartie <= 0 || (reponse != "non" && reponse != "oui")) {
            return null
        }

        val state = etatPartie()!!
        if (state.etape == ETAPE.ATTENTE_REPONSE && state.idJoueurReponseCourante == idJoueur!!.id) {
            val find : EtatPartie
            try{
                find = serveur.requeteDonnerReponse(idPartie, idJoueur!!.id, idJoueur!!.cle, reponse)
                return find
            } catch (e : Exception){
                return null
            }
        }

        return etatPartie()
    }

    // Le joueur passe son tour
    /**
     * Passe le tour à l'autre joueur.
     *
     * @return un EtatPartie? qui est soit un EtatPartie donnant l'état courant de la partie ou soit un null qui indique qu'il y a eu problème.
     */
    fun chercherEncore() : EtatPartie?{
        if (idPartie <= 0) {
            return null
        }

        val state = etatPartie()!!
        if (state.etape == ETAPE.ATTENTE_REFLEXION && state.idJoueurQuestionCourante == idJoueur!!.id) {
            val find : EtatPartie
            try{
                find = serveur.requeteChercherEncore(idPartie, idJoueur!!.id, idJoueur!!.cle)
                return find
            } catch (e : Exception){
                return null
            }
        }
        return etatPartie()
    }

    /**
     * Choisit le personnage que l'autre joueur a choisi.
     *
     * @param ligne est le numéro de la ligne de la grille de personnages.
     * @param colonne est le numéro de la colonne de la grille de personnages.
     * @return un Booléen qui dit si l'on a gagné ou non ou un null s'il y a eu un problème.
     */
    fun trouve(ligne : Int, colonne : Int) : Boolean?{
        if (idPartie <= 0) {
            return null
        }

        val state = etatPartie()!!
        if (state.etape == ETAPE.ATTENTE_REFLEXION && state.idJoueurQuestionCourante == idJoueur!!.id) {
            val find : Boolean
            try{
                find = serveur.requeteTrouve(idPartie, idJoueur!!.id, idJoueur!!.cle, ligne, colonne)
                return find
            } catch (e : Exception){
                return null
            }
        }
        return null
    }
}