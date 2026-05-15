package sn.edu.isepat.tic.dbe.p6.GestionScolarite2;

public class ErrorCodes {

        // Erreurs liées à l'email
        public static final int EMAIL_OBLIGATOIRE = 1001;
        public static final int EMAIL_INVALIDE    = 1002;

        // Erreurs liées à l'apprenant
        public static final int PRENOM_OBLIGATOIRE    = 2001;
        public static final int NOM_OBLIGATOIRE       = 2002;
        public static final int GENRE_OBLIGATOIRE     = 2003;
        public static final int ETRANGER_OBLIGATOIRE  = 2004;
        public static final int PROMO_OBLIGATOIRE     = 2005;

        // Erreurs liées à l'inscription
        public static final int DATE_INSCRIPTION_OBLIGATOIRE  = 3001;
        public static final int MONTANT_OBLIGATOIRE           = 3002;

}
