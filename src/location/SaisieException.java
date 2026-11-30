package location;

// Exception personnalisee : levee quand une information saisie par l'utilisateur est manquante ou incorrecte
// extends Exception : c'est une exception (heritage)
// Le message explique l'erreur ; on le recupere avec getMessage() dans le catch
public class SaisieException extends Exception {

    public SaisieException(String message) {
        super(message);   // appel du constructeur de la classe mere Exception
    }
}
