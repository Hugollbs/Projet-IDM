package fr.n7.evaluation.vue.xtext.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import fr.n7.evaluation.vue.xtext.services.VueTxtGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalVueTxtParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'true'", "'false'", "'initiale'", "'finale'", "'<'", "'<='", "'='", "'>='", "'>'", "'et'", "'ou'", "'rouge'", "'orange'", "'jaune'", "'vert'", "'bleu'", "'gris'", "'constante'", "'nom'", "'prenom'", "'metaDonnee'", "'groupe'", "'note'", "'absence'", "'commentaire'", "'aucune'", "'justifiee'", "'injustifiee'", "'vue'", "'releve'", "'requetes'", "'{'", "'}'", "'miseEnEvidence'", "'graphiques'", "'exports'", "'seuil'", "'ecartMoyenne'", "'multiple'", "'composee'", "'('", "')'", "','", "'colorer'", "'en'", "'histogramme'", "'source'", "'fichier'", "'largeur'", "'filtre'", "'decoupage'", "'secteurs'", "'seuilReussite'", "'export'", "'separateur'", "'enTete'", "'colonnes'", "'colonne'", "'type'", "'valeur'", "'-'", "'.'", "'normaliser'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=5;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__67=67;
    public static final int T__24=24;
    public static final int T__68=68;
    public static final int T__25=25;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__20=20;
    public static final int T__64=64;
    public static final int T__21=21;
    public static final int T__65=65;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__73=73;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalVueTxtParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalVueTxtParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalVueTxtParser.tokenNames; }
    public String getGrammarFileName() { return "InternalVueTxt.g"; }


    	private VueTxtGrammarAccess grammarAccess;

    	public void setGrammarAccess(VueTxtGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleVue"
    // InternalVueTxt.g:53:1: entryRuleVue : ruleVue EOF ;
    public final void entryRuleVue() throws RecognitionException {
        try {
            // InternalVueTxt.g:54:1: ( ruleVue EOF )
            // InternalVueTxt.g:55:1: ruleVue EOF
            {
             before(grammarAccess.getVueRule()); 
            pushFollow(FOLLOW_1);
            ruleVue();

            state._fsp--;

             after(grammarAccess.getVueRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleVue"


    // $ANTLR start "ruleVue"
    // InternalVueTxt.g:62:1: ruleVue : ( ( rule__Vue__Group__0 ) ) ;
    public final void ruleVue() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:66:2: ( ( ( rule__Vue__Group__0 ) ) )
            // InternalVueTxt.g:67:2: ( ( rule__Vue__Group__0 ) )
            {
            // InternalVueTxt.g:67:2: ( ( rule__Vue__Group__0 ) )
            // InternalVueTxt.g:68:3: ( rule__Vue__Group__0 )
            {
             before(grammarAccess.getVueAccess().getGroup()); 
            // InternalVueTxt.g:69:3: ( rule__Vue__Group__0 )
            // InternalVueTxt.g:69:4: rule__Vue__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getVueAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleVue"


    // $ANTLR start "entryRuleRequete"
    // InternalVueTxt.g:78:1: entryRuleRequete : ruleRequete EOF ;
    public final void entryRuleRequete() throws RecognitionException {
        try {
            // InternalVueTxt.g:79:1: ( ruleRequete EOF )
            // InternalVueTxt.g:80:1: ruleRequete EOF
            {
             before(grammarAccess.getRequeteRule()); 
            pushFollow(FOLLOW_1);
            ruleRequete();

            state._fsp--;

             after(grammarAccess.getRequeteRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequete"


    // $ANTLR start "ruleRequete"
    // InternalVueTxt.g:87:1: ruleRequete : ( ( rule__Requete__Alternatives ) ) ;
    public final void ruleRequete() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:91:2: ( ( ( rule__Requete__Alternatives ) ) )
            // InternalVueTxt.g:92:2: ( ( rule__Requete__Alternatives ) )
            {
            // InternalVueTxt.g:92:2: ( ( rule__Requete__Alternatives ) )
            // InternalVueTxt.g:93:3: ( rule__Requete__Alternatives )
            {
             before(grammarAccess.getRequeteAccess().getAlternatives()); 
            // InternalVueTxt.g:94:3: ( rule__Requete__Alternatives )
            // InternalVueTxt.g:94:4: rule__Requete__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Requete__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getRequeteAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequete"


    // $ANTLR start "entryRuleRequeteSeuil"
    // InternalVueTxt.g:103:1: entryRuleRequeteSeuil : ruleRequeteSeuil EOF ;
    public final void entryRuleRequeteSeuil() throws RecognitionException {
        try {
            // InternalVueTxt.g:104:1: ( ruleRequeteSeuil EOF )
            // InternalVueTxt.g:105:1: ruleRequeteSeuil EOF
            {
             before(grammarAccess.getRequeteSeuilRule()); 
            pushFollow(FOLLOW_1);
            ruleRequeteSeuil();

            state._fsp--;

             after(grammarAccess.getRequeteSeuilRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequeteSeuil"


    // $ANTLR start "ruleRequeteSeuil"
    // InternalVueTxt.g:112:1: ruleRequeteSeuil : ( ( rule__RequeteSeuil__Group__0 ) ) ;
    public final void ruleRequeteSeuil() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:116:2: ( ( ( rule__RequeteSeuil__Group__0 ) ) )
            // InternalVueTxt.g:117:2: ( ( rule__RequeteSeuil__Group__0 ) )
            {
            // InternalVueTxt.g:117:2: ( ( rule__RequeteSeuil__Group__0 ) )
            // InternalVueTxt.g:118:3: ( rule__RequeteSeuil__Group__0 )
            {
             before(grammarAccess.getRequeteSeuilAccess().getGroup()); 
            // InternalVueTxt.g:119:3: ( rule__RequeteSeuil__Group__0 )
            // InternalVueTxt.g:119:4: rule__RequeteSeuil__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteSeuilAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequeteSeuil"


    // $ANTLR start "entryRuleRequeteEcartMoyenne"
    // InternalVueTxt.g:128:1: entryRuleRequeteEcartMoyenne : ruleRequeteEcartMoyenne EOF ;
    public final void entryRuleRequeteEcartMoyenne() throws RecognitionException {
        try {
            // InternalVueTxt.g:129:1: ( ruleRequeteEcartMoyenne EOF )
            // InternalVueTxt.g:130:1: ruleRequeteEcartMoyenne EOF
            {
             before(grammarAccess.getRequeteEcartMoyenneRule()); 
            pushFollow(FOLLOW_1);
            ruleRequeteEcartMoyenne();

            state._fsp--;

             after(grammarAccess.getRequeteEcartMoyenneRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequeteEcartMoyenne"


    // $ANTLR start "ruleRequeteEcartMoyenne"
    // InternalVueTxt.g:137:1: ruleRequeteEcartMoyenne : ( ( rule__RequeteEcartMoyenne__Group__0 ) ) ;
    public final void ruleRequeteEcartMoyenne() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:141:2: ( ( ( rule__RequeteEcartMoyenne__Group__0 ) ) )
            // InternalVueTxt.g:142:2: ( ( rule__RequeteEcartMoyenne__Group__0 ) )
            {
            // InternalVueTxt.g:142:2: ( ( rule__RequeteEcartMoyenne__Group__0 ) )
            // InternalVueTxt.g:143:3: ( rule__RequeteEcartMoyenne__Group__0 )
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getGroup()); 
            // InternalVueTxt.g:144:3: ( rule__RequeteEcartMoyenne__Group__0 )
            // InternalVueTxt.g:144:4: rule__RequeteEcartMoyenne__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteEcartMoyenneAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequeteEcartMoyenne"


    // $ANTLR start "entryRuleRequeteGroupe"
    // InternalVueTxt.g:153:1: entryRuleRequeteGroupe : ruleRequeteGroupe EOF ;
    public final void entryRuleRequeteGroupe() throws RecognitionException {
        try {
            // InternalVueTxt.g:154:1: ( ruleRequeteGroupe EOF )
            // InternalVueTxt.g:155:1: ruleRequeteGroupe EOF
            {
             before(grammarAccess.getRequeteGroupeRule()); 
            pushFollow(FOLLOW_1);
            ruleRequeteGroupe();

            state._fsp--;

             after(grammarAccess.getRequeteGroupeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequeteGroupe"


    // $ANTLR start "ruleRequeteGroupe"
    // InternalVueTxt.g:162:1: ruleRequeteGroupe : ( ( rule__RequeteGroupe__Group__0 ) ) ;
    public final void ruleRequeteGroupe() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:166:2: ( ( ( rule__RequeteGroupe__Group__0 ) ) )
            // InternalVueTxt.g:167:2: ( ( rule__RequeteGroupe__Group__0 ) )
            {
            // InternalVueTxt.g:167:2: ( ( rule__RequeteGroupe__Group__0 ) )
            // InternalVueTxt.g:168:3: ( rule__RequeteGroupe__Group__0 )
            {
             before(grammarAccess.getRequeteGroupeAccess().getGroup()); 
            // InternalVueTxt.g:169:3: ( rule__RequeteGroupe__Group__0 )
            // InternalVueTxt.g:169:4: rule__RequeteGroupe__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteGroupeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequeteGroupe"


    // $ANTLR start "entryRuleRequeteAbsence"
    // InternalVueTxt.g:178:1: entryRuleRequeteAbsence : ruleRequeteAbsence EOF ;
    public final void entryRuleRequeteAbsence() throws RecognitionException {
        try {
            // InternalVueTxt.g:179:1: ( ruleRequeteAbsence EOF )
            // InternalVueTxt.g:180:1: ruleRequeteAbsence EOF
            {
             before(grammarAccess.getRequeteAbsenceRule()); 
            pushFollow(FOLLOW_1);
            ruleRequeteAbsence();

            state._fsp--;

             after(grammarAccess.getRequeteAbsenceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequeteAbsence"


    // $ANTLR start "ruleRequeteAbsence"
    // InternalVueTxt.g:187:1: ruleRequeteAbsence : ( ( rule__RequeteAbsence__Group__0 ) ) ;
    public final void ruleRequeteAbsence() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:191:2: ( ( ( rule__RequeteAbsence__Group__0 ) ) )
            // InternalVueTxt.g:192:2: ( ( rule__RequeteAbsence__Group__0 ) )
            {
            // InternalVueTxt.g:192:2: ( ( rule__RequeteAbsence__Group__0 ) )
            // InternalVueTxt.g:193:3: ( rule__RequeteAbsence__Group__0 )
            {
             before(grammarAccess.getRequeteAbsenceAccess().getGroup()); 
            // InternalVueTxt.g:194:3: ( rule__RequeteAbsence__Group__0 )
            // InternalVueTxt.g:194:4: rule__RequeteAbsence__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteAbsenceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequeteAbsence"


    // $ANTLR start "entryRuleRequeteComposee"
    // InternalVueTxt.g:203:1: entryRuleRequeteComposee : ruleRequeteComposee EOF ;
    public final void entryRuleRequeteComposee() throws RecognitionException {
        try {
            // InternalVueTxt.g:204:1: ( ruleRequeteComposee EOF )
            // InternalVueTxt.g:205:1: ruleRequeteComposee EOF
            {
             before(grammarAccess.getRequeteComposeeRule()); 
            pushFollow(FOLLOW_1);
            ruleRequeteComposee();

            state._fsp--;

             after(grammarAccess.getRequeteComposeeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRequeteComposee"


    // $ANTLR start "ruleRequeteComposee"
    // InternalVueTxt.g:212:1: ruleRequeteComposee : ( ( rule__RequeteComposee__Group__0 ) ) ;
    public final void ruleRequeteComposee() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:216:2: ( ( ( rule__RequeteComposee__Group__0 ) ) )
            // InternalVueTxt.g:217:2: ( ( rule__RequeteComposee__Group__0 ) )
            {
            // InternalVueTxt.g:217:2: ( ( rule__RequeteComposee__Group__0 ) )
            // InternalVueTxt.g:218:3: ( rule__RequeteComposee__Group__0 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getGroup()); 
            // InternalVueTxt.g:219:3: ( rule__RequeteComposee__Group__0 )
            // InternalVueTxt.g:219:4: rule__RequeteComposee__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRequeteComposee"


    // $ANTLR start "entryRuleMiseEnEvidence"
    // InternalVueTxt.g:228:1: entryRuleMiseEnEvidence : ruleMiseEnEvidence EOF ;
    public final void entryRuleMiseEnEvidence() throws RecognitionException {
        try {
            // InternalVueTxt.g:229:1: ( ruleMiseEnEvidence EOF )
            // InternalVueTxt.g:230:1: ruleMiseEnEvidence EOF
            {
             before(grammarAccess.getMiseEnEvidenceRule()); 
            pushFollow(FOLLOW_1);
            ruleMiseEnEvidence();

            state._fsp--;

             after(grammarAccess.getMiseEnEvidenceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleMiseEnEvidence"


    // $ANTLR start "ruleMiseEnEvidence"
    // InternalVueTxt.g:237:1: ruleMiseEnEvidence : ( ( rule__MiseEnEvidence__Group__0 ) ) ;
    public final void ruleMiseEnEvidence() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:241:2: ( ( ( rule__MiseEnEvidence__Group__0 ) ) )
            // InternalVueTxt.g:242:2: ( ( rule__MiseEnEvidence__Group__0 ) )
            {
            // InternalVueTxt.g:242:2: ( ( rule__MiseEnEvidence__Group__0 ) )
            // InternalVueTxt.g:243:3: ( rule__MiseEnEvidence__Group__0 )
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getGroup()); 
            // InternalVueTxt.g:244:3: ( rule__MiseEnEvidence__Group__0 )
            // InternalVueTxt.g:244:4: rule__MiseEnEvidence__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getMiseEnEvidenceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleMiseEnEvidence"


    // $ANTLR start "entryRuleGraphique"
    // InternalVueTxt.g:253:1: entryRuleGraphique : ruleGraphique EOF ;
    public final void entryRuleGraphique() throws RecognitionException {
        try {
            // InternalVueTxt.g:254:1: ( ruleGraphique EOF )
            // InternalVueTxt.g:255:1: ruleGraphique EOF
            {
             before(grammarAccess.getGraphiqueRule()); 
            pushFollow(FOLLOW_1);
            ruleGraphique();

            state._fsp--;

             after(grammarAccess.getGraphiqueRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleGraphique"


    // $ANTLR start "ruleGraphique"
    // InternalVueTxt.g:262:1: ruleGraphique : ( ( rule__Graphique__Alternatives ) ) ;
    public final void ruleGraphique() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:266:2: ( ( ( rule__Graphique__Alternatives ) ) )
            // InternalVueTxt.g:267:2: ( ( rule__Graphique__Alternatives ) )
            {
            // InternalVueTxt.g:267:2: ( ( rule__Graphique__Alternatives ) )
            // InternalVueTxt.g:268:3: ( rule__Graphique__Alternatives )
            {
             before(grammarAccess.getGraphiqueAccess().getAlternatives()); 
            // InternalVueTxt.g:269:3: ( rule__Graphique__Alternatives )
            // InternalVueTxt.g:269:4: rule__Graphique__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Graphique__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getGraphiqueAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleGraphique"


    // $ANTLR start "entryRuleHistogramme"
    // InternalVueTxt.g:278:1: entryRuleHistogramme : ruleHistogramme EOF ;
    public final void entryRuleHistogramme() throws RecognitionException {
        try {
            // InternalVueTxt.g:279:1: ( ruleHistogramme EOF )
            // InternalVueTxt.g:280:1: ruleHistogramme EOF
            {
             before(grammarAccess.getHistogrammeRule()); 
            pushFollow(FOLLOW_1);
            ruleHistogramme();

            state._fsp--;

             after(grammarAccess.getHistogrammeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleHistogramme"


    // $ANTLR start "ruleHistogramme"
    // InternalVueTxt.g:287:1: ruleHistogramme : ( ( rule__Histogramme__Group__0 ) ) ;
    public final void ruleHistogramme() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:291:2: ( ( ( rule__Histogramme__Group__0 ) ) )
            // InternalVueTxt.g:292:2: ( ( rule__Histogramme__Group__0 ) )
            {
            // InternalVueTxt.g:292:2: ( ( rule__Histogramme__Group__0 ) )
            // InternalVueTxt.g:293:3: ( rule__Histogramme__Group__0 )
            {
             before(grammarAccess.getHistogrammeAccess().getGroup()); 
            // InternalVueTxt.g:294:3: ( rule__Histogramme__Group__0 )
            // InternalVueTxt.g:294:4: rule__Histogramme__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleHistogramme"


    // $ANTLR start "entryRuleSecteurs"
    // InternalVueTxt.g:303:1: entryRuleSecteurs : ruleSecteurs EOF ;
    public final void entryRuleSecteurs() throws RecognitionException {
        try {
            // InternalVueTxt.g:304:1: ( ruleSecteurs EOF )
            // InternalVueTxt.g:305:1: ruleSecteurs EOF
            {
             before(grammarAccess.getSecteursRule()); 
            pushFollow(FOLLOW_1);
            ruleSecteurs();

            state._fsp--;

             after(grammarAccess.getSecteursRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSecteurs"


    // $ANTLR start "ruleSecteurs"
    // InternalVueTxt.g:312:1: ruleSecteurs : ( ( rule__Secteurs__Group__0 ) ) ;
    public final void ruleSecteurs() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:316:2: ( ( ( rule__Secteurs__Group__0 ) ) )
            // InternalVueTxt.g:317:2: ( ( rule__Secteurs__Group__0 ) )
            {
            // InternalVueTxt.g:317:2: ( ( rule__Secteurs__Group__0 ) )
            // InternalVueTxt.g:318:3: ( rule__Secteurs__Group__0 )
            {
             before(grammarAccess.getSecteursAccess().getGroup()); 
            // InternalVueTxt.g:319:3: ( rule__Secteurs__Group__0 )
            // InternalVueTxt.g:319:4: rule__Secteurs__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSecteurs"


    // $ANTLR start "entryRuleFormatExport"
    // InternalVueTxt.g:328:1: entryRuleFormatExport : ruleFormatExport EOF ;
    public final void entryRuleFormatExport() throws RecognitionException {
        try {
            // InternalVueTxt.g:329:1: ( ruleFormatExport EOF )
            // InternalVueTxt.g:330:1: ruleFormatExport EOF
            {
             before(grammarAccess.getFormatExportRule()); 
            pushFollow(FOLLOW_1);
            ruleFormatExport();

            state._fsp--;

             after(grammarAccess.getFormatExportRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleFormatExport"


    // $ANTLR start "ruleFormatExport"
    // InternalVueTxt.g:337:1: ruleFormatExport : ( ( rule__FormatExport__Group__0 ) ) ;
    public final void ruleFormatExport() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:341:2: ( ( ( rule__FormatExport__Group__0 ) ) )
            // InternalVueTxt.g:342:2: ( ( rule__FormatExport__Group__0 ) )
            {
            // InternalVueTxt.g:342:2: ( ( rule__FormatExport__Group__0 ) )
            // InternalVueTxt.g:343:3: ( rule__FormatExport__Group__0 )
            {
             before(grammarAccess.getFormatExportAccess().getGroup()); 
            // InternalVueTxt.g:344:3: ( rule__FormatExport__Group__0 )
            // InternalVueTxt.g:344:4: rule__FormatExport__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleFormatExport"


    // $ANTLR start "entryRuleColonneExport"
    // InternalVueTxt.g:353:1: entryRuleColonneExport : ruleColonneExport EOF ;
    public final void entryRuleColonneExport() throws RecognitionException {
        try {
            // InternalVueTxt.g:354:1: ( ruleColonneExport EOF )
            // InternalVueTxt.g:355:1: ruleColonneExport EOF
            {
             before(grammarAccess.getColonneExportRule()); 
            pushFollow(FOLLOW_1);
            ruleColonneExport();

            state._fsp--;

             after(grammarAccess.getColonneExportRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColonneExport"


    // $ANTLR start "ruleColonneExport"
    // InternalVueTxt.g:362:1: ruleColonneExport : ( ( rule__ColonneExport__Group__0 ) ) ;
    public final void ruleColonneExport() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:366:2: ( ( ( rule__ColonneExport__Group__0 ) ) )
            // InternalVueTxt.g:367:2: ( ( rule__ColonneExport__Group__0 ) )
            {
            // InternalVueTxt.g:367:2: ( ( rule__ColonneExport__Group__0 ) )
            // InternalVueTxt.g:368:3: ( rule__ColonneExport__Group__0 )
            {
             before(grammarAccess.getColonneExportAccess().getGroup()); 
            // InternalVueTxt.g:369:3: ( rule__ColonneExport__Group__0 )
            // InternalVueTxt.g:369:4: rule__ColonneExport__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getColonneExportAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColonneExport"


    // $ANTLR start "entryRuleEString"
    // InternalVueTxt.g:378:1: entryRuleEString : ruleEString EOF ;
    public final void entryRuleEString() throws RecognitionException {
        try {
            // InternalVueTxt.g:379:1: ( ruleEString EOF )
            // InternalVueTxt.g:380:1: ruleEString EOF
            {
             before(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getEStringRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalVueTxt.g:387:1: ruleEString : ( ( rule__EString__Alternatives ) ) ;
    public final void ruleEString() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:391:2: ( ( ( rule__EString__Alternatives ) ) )
            // InternalVueTxt.g:392:2: ( ( rule__EString__Alternatives ) )
            {
            // InternalVueTxt.g:392:2: ( ( rule__EString__Alternatives ) )
            // InternalVueTxt.g:393:3: ( rule__EString__Alternatives )
            {
             before(grammarAccess.getEStringAccess().getAlternatives()); 
            // InternalVueTxt.g:394:3: ( rule__EString__Alternatives )
            // InternalVueTxt.g:394:4: rule__EString__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__EString__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEStringAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleEBoolean"
    // InternalVueTxt.g:403:1: entryRuleEBoolean : ruleEBoolean EOF ;
    public final void entryRuleEBoolean() throws RecognitionException {
        try {
            // InternalVueTxt.g:404:1: ( ruleEBoolean EOF )
            // InternalVueTxt.g:405:1: ruleEBoolean EOF
            {
             before(grammarAccess.getEBooleanRule()); 
            pushFollow(FOLLOW_1);
            ruleEBoolean();

            state._fsp--;

             after(grammarAccess.getEBooleanRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEBoolean"


    // $ANTLR start "ruleEBoolean"
    // InternalVueTxt.g:412:1: ruleEBoolean : ( ( rule__EBoolean__Alternatives ) ) ;
    public final void ruleEBoolean() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:416:2: ( ( ( rule__EBoolean__Alternatives ) ) )
            // InternalVueTxt.g:417:2: ( ( rule__EBoolean__Alternatives ) )
            {
            // InternalVueTxt.g:417:2: ( ( rule__EBoolean__Alternatives ) )
            // InternalVueTxt.g:418:3: ( rule__EBoolean__Alternatives )
            {
             before(grammarAccess.getEBooleanAccess().getAlternatives()); 
            // InternalVueTxt.g:419:3: ( rule__EBoolean__Alternatives )
            // InternalVueTxt.g:419:4: rule__EBoolean__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__EBoolean__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEBooleanAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEBoolean"


    // $ANTLR start "entryRuleNombre"
    // InternalVueTxt.g:428:1: entryRuleNombre : ruleNombre EOF ;
    public final void entryRuleNombre() throws RecognitionException {
        try {
            // InternalVueTxt.g:429:1: ( ruleNombre EOF )
            // InternalVueTxt.g:430:1: ruleNombre EOF
            {
             before(grammarAccess.getNombreRule()); 
            pushFollow(FOLLOW_1);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getNombreRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleNombre"


    // $ANTLR start "ruleNombre"
    // InternalVueTxt.g:437:1: ruleNombre : ( ( rule__Nombre__Group__0 ) ) ;
    public final void ruleNombre() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:441:2: ( ( ( rule__Nombre__Group__0 ) ) )
            // InternalVueTxt.g:442:2: ( ( rule__Nombre__Group__0 ) )
            {
            // InternalVueTxt.g:442:2: ( ( rule__Nombre__Group__0 ) )
            // InternalVueTxt.g:443:3: ( rule__Nombre__Group__0 )
            {
             before(grammarAccess.getNombreAccess().getGroup()); 
            // InternalVueTxt.g:444:3: ( rule__Nombre__Group__0 )
            // InternalVueTxt.g:444:4: rule__Nombre__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Nombre__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getNombreAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleNombre"


    // $ANTLR start "ruleSourceNote"
    // InternalVueTxt.g:453:1: ruleSourceNote : ( ( rule__SourceNote__Alternatives ) ) ;
    public final void ruleSourceNote() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:457:1: ( ( ( rule__SourceNote__Alternatives ) ) )
            // InternalVueTxt.g:458:2: ( ( rule__SourceNote__Alternatives ) )
            {
            // InternalVueTxt.g:458:2: ( ( rule__SourceNote__Alternatives ) )
            // InternalVueTxt.g:459:3: ( rule__SourceNote__Alternatives )
            {
             before(grammarAccess.getSourceNoteAccess().getAlternatives()); 
            // InternalVueTxt.g:460:3: ( rule__SourceNote__Alternatives )
            // InternalVueTxt.g:460:4: rule__SourceNote__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SourceNote__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSourceNoteAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSourceNote"


    // $ANTLR start "ruleComparateur"
    // InternalVueTxt.g:469:1: ruleComparateur : ( ( rule__Comparateur__Alternatives ) ) ;
    public final void ruleComparateur() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:473:1: ( ( ( rule__Comparateur__Alternatives ) ) )
            // InternalVueTxt.g:474:2: ( ( rule__Comparateur__Alternatives ) )
            {
            // InternalVueTxt.g:474:2: ( ( rule__Comparateur__Alternatives ) )
            // InternalVueTxt.g:475:3: ( rule__Comparateur__Alternatives )
            {
             before(grammarAccess.getComparateurAccess().getAlternatives()); 
            // InternalVueTxt.g:476:3: ( rule__Comparateur__Alternatives )
            // InternalVueTxt.g:476:4: rule__Comparateur__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Comparateur__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getComparateurAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleComparateur"


    // $ANTLR start "ruleOperateurLogique"
    // InternalVueTxt.g:485:1: ruleOperateurLogique : ( ( rule__OperateurLogique__Alternatives ) ) ;
    public final void ruleOperateurLogique() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:489:1: ( ( ( rule__OperateurLogique__Alternatives ) ) )
            // InternalVueTxt.g:490:2: ( ( rule__OperateurLogique__Alternatives ) )
            {
            // InternalVueTxt.g:490:2: ( ( rule__OperateurLogique__Alternatives ) )
            // InternalVueTxt.g:491:3: ( rule__OperateurLogique__Alternatives )
            {
             before(grammarAccess.getOperateurLogiqueAccess().getAlternatives()); 
            // InternalVueTxt.g:492:3: ( rule__OperateurLogique__Alternatives )
            // InternalVueTxt.g:492:4: rule__OperateurLogique__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__OperateurLogique__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getOperateurLogiqueAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleOperateurLogique"


    // $ANTLR start "ruleCouleur"
    // InternalVueTxt.g:501:1: ruleCouleur : ( ( rule__Couleur__Alternatives ) ) ;
    public final void ruleCouleur() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:505:1: ( ( ( rule__Couleur__Alternatives ) ) )
            // InternalVueTxt.g:506:2: ( ( rule__Couleur__Alternatives ) )
            {
            // InternalVueTxt.g:506:2: ( ( rule__Couleur__Alternatives ) )
            // InternalVueTxt.g:507:3: ( rule__Couleur__Alternatives )
            {
             before(grammarAccess.getCouleurAccess().getAlternatives()); 
            // InternalVueTxt.g:508:3: ( rule__Couleur__Alternatives )
            // InternalVueTxt.g:508:4: rule__Couleur__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Couleur__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getCouleurAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCouleur"


    // $ANTLR start "ruleTypeColonne"
    // InternalVueTxt.g:517:1: ruleTypeColonne : ( ( rule__TypeColonne__Alternatives ) ) ;
    public final void ruleTypeColonne() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:521:1: ( ( ( rule__TypeColonne__Alternatives ) ) )
            // InternalVueTxt.g:522:2: ( ( rule__TypeColonne__Alternatives ) )
            {
            // InternalVueTxt.g:522:2: ( ( rule__TypeColonne__Alternatives ) )
            // InternalVueTxt.g:523:3: ( rule__TypeColonne__Alternatives )
            {
             before(grammarAccess.getTypeColonneAccess().getAlternatives()); 
            // InternalVueTxt.g:524:3: ( rule__TypeColonne__Alternatives )
            // InternalVueTxt.g:524:4: rule__TypeColonne__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TypeColonne__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTypeColonneAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTypeColonne"


    // $ANTLR start "ruleAbsence"
    // InternalVueTxt.g:533:1: ruleAbsence : ( ( rule__Absence__Alternatives ) ) ;
    public final void ruleAbsence() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:537:1: ( ( ( rule__Absence__Alternatives ) ) )
            // InternalVueTxt.g:538:2: ( ( rule__Absence__Alternatives ) )
            {
            // InternalVueTxt.g:538:2: ( ( rule__Absence__Alternatives ) )
            // InternalVueTxt.g:539:3: ( rule__Absence__Alternatives )
            {
             before(grammarAccess.getAbsenceAccess().getAlternatives()); 
            // InternalVueTxt.g:540:3: ( rule__Absence__Alternatives )
            // InternalVueTxt.g:540:4: rule__Absence__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Absence__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getAbsenceAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAbsence"


    // $ANTLR start "rule__Requete__Alternatives"
    // InternalVueTxt.g:548:1: rule__Requete__Alternatives : ( ( ruleRequeteSeuil ) | ( ruleRequeteEcartMoyenne ) | ( ruleRequeteGroupe ) | ( ruleRequeteAbsence ) | ( ruleRequeteComposee ) );
    public final void rule__Requete__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:552:1: ( ( ruleRequeteSeuil ) | ( ruleRequeteEcartMoyenne ) | ( ruleRequeteGroupe ) | ( ruleRequeteAbsence ) | ( ruleRequeteComposee ) )
            int alt1=5;
            switch ( input.LA(1) ) {
            case 47:
                {
                alt1=1;
                }
                break;
            case 48:
                {
                alt1=2;
                }
                break;
            case 32:
                {
                alt1=3;
                }
                break;
            case 34:
                {
                alt1=4;
                }
                break;
            case 50:
                {
                alt1=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalVueTxt.g:553:2: ( ruleRequeteSeuil )
                    {
                    // InternalVueTxt.g:553:2: ( ruleRequeteSeuil )
                    // InternalVueTxt.g:554:3: ruleRequeteSeuil
                    {
                     before(grammarAccess.getRequeteAccess().getRequeteSeuilParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleRequeteSeuil();

                    state._fsp--;

                     after(grammarAccess.getRequeteAccess().getRequeteSeuilParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:559:2: ( ruleRequeteEcartMoyenne )
                    {
                    // InternalVueTxt.g:559:2: ( ruleRequeteEcartMoyenne )
                    // InternalVueTxt.g:560:3: ruleRequeteEcartMoyenne
                    {
                     before(grammarAccess.getRequeteAccess().getRequeteEcartMoyenneParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleRequeteEcartMoyenne();

                    state._fsp--;

                     after(grammarAccess.getRequeteAccess().getRequeteEcartMoyenneParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:565:2: ( ruleRequeteGroupe )
                    {
                    // InternalVueTxt.g:565:2: ( ruleRequeteGroupe )
                    // InternalVueTxt.g:566:3: ruleRequeteGroupe
                    {
                     before(grammarAccess.getRequeteAccess().getRequeteGroupeParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleRequeteGroupe();

                    state._fsp--;

                     after(grammarAccess.getRequeteAccess().getRequeteGroupeParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:571:2: ( ruleRequeteAbsence )
                    {
                    // InternalVueTxt.g:571:2: ( ruleRequeteAbsence )
                    // InternalVueTxt.g:572:3: ruleRequeteAbsence
                    {
                     before(grammarAccess.getRequeteAccess().getRequeteAbsenceParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleRequeteAbsence();

                    state._fsp--;

                     after(grammarAccess.getRequeteAccess().getRequeteAbsenceParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:577:2: ( ruleRequeteComposee )
                    {
                    // InternalVueTxt.g:577:2: ( ruleRequeteComposee )
                    // InternalVueTxt.g:578:3: ruleRequeteComposee
                    {
                     before(grammarAccess.getRequeteAccess().getRequeteComposeeParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleRequeteComposee();

                    state._fsp--;

                     after(grammarAccess.getRequeteAccess().getRequeteComposeeParserRuleCall_4()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Requete__Alternatives"


    // $ANTLR start "rule__Graphique__Alternatives"
    // InternalVueTxt.g:587:1: rule__Graphique__Alternatives : ( ( ruleHistogramme ) | ( ruleSecteurs ) );
    public final void rule__Graphique__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:591:1: ( ( ruleHistogramme ) | ( ruleSecteurs ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==56) ) {
                alt2=1;
            }
            else if ( (LA2_0==62) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalVueTxt.g:592:2: ( ruleHistogramme )
                    {
                    // InternalVueTxt.g:592:2: ( ruleHistogramme )
                    // InternalVueTxt.g:593:3: ruleHistogramme
                    {
                     before(grammarAccess.getGraphiqueAccess().getHistogrammeParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleHistogramme();

                    state._fsp--;

                     after(grammarAccess.getGraphiqueAccess().getHistogrammeParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:598:2: ( ruleSecteurs )
                    {
                    // InternalVueTxt.g:598:2: ( ruleSecteurs )
                    // InternalVueTxt.g:599:3: ruleSecteurs
                    {
                     before(grammarAccess.getGraphiqueAccess().getSecteursParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleSecteurs();

                    state._fsp--;

                     after(grammarAccess.getGraphiqueAccess().getSecteursParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Graphique__Alternatives"


    // $ANTLR start "rule__EString__Alternatives"
    // InternalVueTxt.g:608:1: rule__EString__Alternatives : ( ( RULE_STRING ) | ( RULE_ID ) );
    public final void rule__EString__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:612:1: ( ( RULE_STRING ) | ( RULE_ID ) )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==RULE_STRING) ) {
                alt3=1;
            }
            else if ( (LA3_0==RULE_ID) ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalVueTxt.g:613:2: ( RULE_STRING )
                    {
                    // InternalVueTxt.g:613:2: ( RULE_STRING )
                    // InternalVueTxt.g:614:3: RULE_STRING
                    {
                     before(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 
                    match(input,RULE_STRING,FOLLOW_2); 
                     after(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:619:2: ( RULE_ID )
                    {
                    // InternalVueTxt.g:619:2: ( RULE_ID )
                    // InternalVueTxt.g:620:3: RULE_ID
                    {
                     before(grammarAccess.getEStringAccess().getIDTerminalRuleCall_1()); 
                    match(input,RULE_ID,FOLLOW_2); 
                     after(grammarAccess.getEStringAccess().getIDTerminalRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EString__Alternatives"


    // $ANTLR start "rule__EBoolean__Alternatives"
    // InternalVueTxt.g:629:1: rule__EBoolean__Alternatives : ( ( 'true' ) | ( 'false' ) );
    public final void rule__EBoolean__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:633:1: ( ( 'true' ) | ( 'false' ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==11) ) {
                alt4=1;
            }
            else if ( (LA4_0==12) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalVueTxt.g:634:2: ( 'true' )
                    {
                    // InternalVueTxt.g:634:2: ( 'true' )
                    // InternalVueTxt.g:635:3: 'true'
                    {
                     before(grammarAccess.getEBooleanAccess().getTrueKeyword_0()); 
                    match(input,11,FOLLOW_2); 
                     after(grammarAccess.getEBooleanAccess().getTrueKeyword_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:640:2: ( 'false' )
                    {
                    // InternalVueTxt.g:640:2: ( 'false' )
                    // InternalVueTxt.g:641:3: 'false'
                    {
                     before(grammarAccess.getEBooleanAccess().getFalseKeyword_1()); 
                    match(input,12,FOLLOW_2); 
                     after(grammarAccess.getEBooleanAccess().getFalseKeyword_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EBoolean__Alternatives"


    // $ANTLR start "rule__SourceNote__Alternatives"
    // InternalVueTxt.g:650:1: rule__SourceNote__Alternatives : ( ( ( 'initiale' ) ) | ( ( 'finale' ) ) );
    public final void rule__SourceNote__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:654:1: ( ( ( 'initiale' ) ) | ( ( 'finale' ) ) )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==13) ) {
                alt5=1;
            }
            else if ( (LA5_0==14) ) {
                alt5=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalVueTxt.g:655:2: ( ( 'initiale' ) )
                    {
                    // InternalVueTxt.g:655:2: ( ( 'initiale' ) )
                    // InternalVueTxt.g:656:3: ( 'initiale' )
                    {
                     before(grammarAccess.getSourceNoteAccess().getInitialeEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:657:3: ( 'initiale' )
                    // InternalVueTxt.g:657:4: 'initiale'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getSourceNoteAccess().getInitialeEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:661:2: ( ( 'finale' ) )
                    {
                    // InternalVueTxt.g:661:2: ( ( 'finale' ) )
                    // InternalVueTxt.g:662:3: ( 'finale' )
                    {
                     before(grammarAccess.getSourceNoteAccess().getFinaleEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:663:3: ( 'finale' )
                    // InternalVueTxt.g:663:4: 'finale'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getSourceNoteAccess().getFinaleEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SourceNote__Alternatives"


    // $ANTLR start "rule__Comparateur__Alternatives"
    // InternalVueTxt.g:671:1: rule__Comparateur__Alternatives : ( ( ( '<' ) ) | ( ( '<=' ) ) | ( ( '=' ) ) | ( ( '>=' ) ) | ( ( '>' ) ) );
    public final void rule__Comparateur__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:675:1: ( ( ( '<' ) ) | ( ( '<=' ) ) | ( ( '=' ) ) | ( ( '>=' ) ) | ( ( '>' ) ) )
            int alt6=5;
            switch ( input.LA(1) ) {
            case 15:
                {
                alt6=1;
                }
                break;
            case 16:
                {
                alt6=2;
                }
                break;
            case 17:
                {
                alt6=3;
                }
                break;
            case 18:
                {
                alt6=4;
                }
                break;
            case 19:
                {
                alt6=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalVueTxt.g:676:2: ( ( '<' ) )
                    {
                    // InternalVueTxt.g:676:2: ( ( '<' ) )
                    // InternalVueTxt.g:677:3: ( '<' )
                    {
                     before(grammarAccess.getComparateurAccess().getInferieurEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:678:3: ( '<' )
                    // InternalVueTxt.g:678:4: '<'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparateurAccess().getInferieurEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:682:2: ( ( '<=' ) )
                    {
                    // InternalVueTxt.g:682:2: ( ( '<=' ) )
                    // InternalVueTxt.g:683:3: ( '<=' )
                    {
                     before(grammarAccess.getComparateurAccess().getInferieurOuEgalEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:684:3: ( '<=' )
                    // InternalVueTxt.g:684:4: '<='
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparateurAccess().getInferieurOuEgalEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:688:2: ( ( '=' ) )
                    {
                    // InternalVueTxt.g:688:2: ( ( '=' ) )
                    // InternalVueTxt.g:689:3: ( '=' )
                    {
                     before(grammarAccess.getComparateurAccess().getEgalEnumLiteralDeclaration_2()); 
                    // InternalVueTxt.g:690:3: ( '=' )
                    // InternalVueTxt.g:690:4: '='
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparateurAccess().getEgalEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:694:2: ( ( '>=' ) )
                    {
                    // InternalVueTxt.g:694:2: ( ( '>=' ) )
                    // InternalVueTxt.g:695:3: ( '>=' )
                    {
                     before(grammarAccess.getComparateurAccess().getSuperieurOuEgalEnumLiteralDeclaration_3()); 
                    // InternalVueTxt.g:696:3: ( '>=' )
                    // InternalVueTxt.g:696:4: '>='
                    {
                    match(input,18,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparateurAccess().getSuperieurOuEgalEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:700:2: ( ( '>' ) )
                    {
                    // InternalVueTxt.g:700:2: ( ( '>' ) )
                    // InternalVueTxt.g:701:3: ( '>' )
                    {
                     before(grammarAccess.getComparateurAccess().getSuperieurEnumLiteralDeclaration_4()); 
                    // InternalVueTxt.g:702:3: ( '>' )
                    // InternalVueTxt.g:702:4: '>'
                    {
                    match(input,19,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparateurAccess().getSuperieurEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Comparateur__Alternatives"


    // $ANTLR start "rule__OperateurLogique__Alternatives"
    // InternalVueTxt.g:710:1: rule__OperateurLogique__Alternatives : ( ( ( 'et' ) ) | ( ( 'ou' ) ) );
    public final void rule__OperateurLogique__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:714:1: ( ( ( 'et' ) ) | ( ( 'ou' ) ) )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==20) ) {
                alt7=1;
            }
            else if ( (LA7_0==21) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalVueTxt.g:715:2: ( ( 'et' ) )
                    {
                    // InternalVueTxt.g:715:2: ( ( 'et' ) )
                    // InternalVueTxt.g:716:3: ( 'et' )
                    {
                     before(grammarAccess.getOperateurLogiqueAccess().getEtEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:717:3: ( 'et' )
                    // InternalVueTxt.g:717:4: 'et'
                    {
                    match(input,20,FOLLOW_2); 

                    }

                     after(grammarAccess.getOperateurLogiqueAccess().getEtEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:721:2: ( ( 'ou' ) )
                    {
                    // InternalVueTxt.g:721:2: ( ( 'ou' ) )
                    // InternalVueTxt.g:722:3: ( 'ou' )
                    {
                     before(grammarAccess.getOperateurLogiqueAccess().getOuEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:723:3: ( 'ou' )
                    // InternalVueTxt.g:723:4: 'ou'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getOperateurLogiqueAccess().getOuEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OperateurLogique__Alternatives"


    // $ANTLR start "rule__Couleur__Alternatives"
    // InternalVueTxt.g:731:1: rule__Couleur__Alternatives : ( ( ( 'rouge' ) ) | ( ( 'orange' ) ) | ( ( 'jaune' ) ) | ( ( 'vert' ) ) | ( ( 'bleu' ) ) | ( ( 'gris' ) ) );
    public final void rule__Couleur__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:735:1: ( ( ( 'rouge' ) ) | ( ( 'orange' ) ) | ( ( 'jaune' ) ) | ( ( 'vert' ) ) | ( ( 'bleu' ) ) | ( ( 'gris' ) ) )
            int alt8=6;
            switch ( input.LA(1) ) {
            case 22:
                {
                alt8=1;
                }
                break;
            case 23:
                {
                alt8=2;
                }
                break;
            case 24:
                {
                alt8=3;
                }
                break;
            case 25:
                {
                alt8=4;
                }
                break;
            case 26:
                {
                alt8=5;
                }
                break;
            case 27:
                {
                alt8=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalVueTxt.g:736:2: ( ( 'rouge' ) )
                    {
                    // InternalVueTxt.g:736:2: ( ( 'rouge' ) )
                    // InternalVueTxt.g:737:3: ( 'rouge' )
                    {
                     before(grammarAccess.getCouleurAccess().getRougeEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:738:3: ( 'rouge' )
                    // InternalVueTxt.g:738:4: 'rouge'
                    {
                    match(input,22,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getRougeEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:742:2: ( ( 'orange' ) )
                    {
                    // InternalVueTxt.g:742:2: ( ( 'orange' ) )
                    // InternalVueTxt.g:743:3: ( 'orange' )
                    {
                     before(grammarAccess.getCouleurAccess().getOrangeEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:744:3: ( 'orange' )
                    // InternalVueTxt.g:744:4: 'orange'
                    {
                    match(input,23,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getOrangeEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:748:2: ( ( 'jaune' ) )
                    {
                    // InternalVueTxt.g:748:2: ( ( 'jaune' ) )
                    // InternalVueTxt.g:749:3: ( 'jaune' )
                    {
                     before(grammarAccess.getCouleurAccess().getJauneEnumLiteralDeclaration_2()); 
                    // InternalVueTxt.g:750:3: ( 'jaune' )
                    // InternalVueTxt.g:750:4: 'jaune'
                    {
                    match(input,24,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getJauneEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:754:2: ( ( 'vert' ) )
                    {
                    // InternalVueTxt.g:754:2: ( ( 'vert' ) )
                    // InternalVueTxt.g:755:3: ( 'vert' )
                    {
                     before(grammarAccess.getCouleurAccess().getVertEnumLiteralDeclaration_3()); 
                    // InternalVueTxt.g:756:3: ( 'vert' )
                    // InternalVueTxt.g:756:4: 'vert'
                    {
                    match(input,25,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getVertEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:760:2: ( ( 'bleu' ) )
                    {
                    // InternalVueTxt.g:760:2: ( ( 'bleu' ) )
                    // InternalVueTxt.g:761:3: ( 'bleu' )
                    {
                     before(grammarAccess.getCouleurAccess().getBleuEnumLiteralDeclaration_4()); 
                    // InternalVueTxt.g:762:3: ( 'bleu' )
                    // InternalVueTxt.g:762:4: 'bleu'
                    {
                    match(input,26,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getBleuEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalVueTxt.g:766:2: ( ( 'gris' ) )
                    {
                    // InternalVueTxt.g:766:2: ( ( 'gris' ) )
                    // InternalVueTxt.g:767:3: ( 'gris' )
                    {
                     before(grammarAccess.getCouleurAccess().getGrisEnumLiteralDeclaration_5()); 
                    // InternalVueTxt.g:768:3: ( 'gris' )
                    // InternalVueTxt.g:768:4: 'gris'
                    {
                    match(input,27,FOLLOW_2); 

                    }

                     after(grammarAccess.getCouleurAccess().getGrisEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Couleur__Alternatives"


    // $ANTLR start "rule__TypeColonne__Alternatives"
    // InternalVueTxt.g:776:1: rule__TypeColonne__Alternatives : ( ( ( 'constante' ) ) | ( ( 'nom' ) ) | ( ( 'prenom' ) ) | ( ( 'metaDonnee' ) ) | ( ( 'groupe' ) ) | ( ( 'note' ) ) | ( ( 'absence' ) ) | ( ( 'commentaire' ) ) );
    public final void rule__TypeColonne__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:780:1: ( ( ( 'constante' ) ) | ( ( 'nom' ) ) | ( ( 'prenom' ) ) | ( ( 'metaDonnee' ) ) | ( ( 'groupe' ) ) | ( ( 'note' ) ) | ( ( 'absence' ) ) | ( ( 'commentaire' ) ) )
            int alt9=8;
            switch ( input.LA(1) ) {
            case 28:
                {
                alt9=1;
                }
                break;
            case 29:
                {
                alt9=2;
                }
                break;
            case 30:
                {
                alt9=3;
                }
                break;
            case 31:
                {
                alt9=4;
                }
                break;
            case 32:
                {
                alt9=5;
                }
                break;
            case 33:
                {
                alt9=6;
                }
                break;
            case 34:
                {
                alt9=7;
                }
                break;
            case 35:
                {
                alt9=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalVueTxt.g:781:2: ( ( 'constante' ) )
                    {
                    // InternalVueTxt.g:781:2: ( ( 'constante' ) )
                    // InternalVueTxt.g:782:3: ( 'constante' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getConstanteEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:783:3: ( 'constante' )
                    // InternalVueTxt.g:783:4: 'constante'
                    {
                    match(input,28,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getConstanteEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:787:2: ( ( 'nom' ) )
                    {
                    // InternalVueTxt.g:787:2: ( ( 'nom' ) )
                    // InternalVueTxt.g:788:3: ( 'nom' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getNomEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:789:3: ( 'nom' )
                    // InternalVueTxt.g:789:4: 'nom'
                    {
                    match(input,29,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getNomEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:793:2: ( ( 'prenom' ) )
                    {
                    // InternalVueTxt.g:793:2: ( ( 'prenom' ) )
                    // InternalVueTxt.g:794:3: ( 'prenom' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getPrenomEnumLiteralDeclaration_2()); 
                    // InternalVueTxt.g:795:3: ( 'prenom' )
                    // InternalVueTxt.g:795:4: 'prenom'
                    {
                    match(input,30,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getPrenomEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:799:2: ( ( 'metaDonnee' ) )
                    {
                    // InternalVueTxt.g:799:2: ( ( 'metaDonnee' ) )
                    // InternalVueTxt.g:800:3: ( 'metaDonnee' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getMetaDonneeEnumLiteralDeclaration_3()); 
                    // InternalVueTxt.g:801:3: ( 'metaDonnee' )
                    // InternalVueTxt.g:801:4: 'metaDonnee'
                    {
                    match(input,31,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getMetaDonneeEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:805:2: ( ( 'groupe' ) )
                    {
                    // InternalVueTxt.g:805:2: ( ( 'groupe' ) )
                    // InternalVueTxt.g:806:3: ( 'groupe' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getGroupeEnumLiteralDeclaration_4()); 
                    // InternalVueTxt.g:807:3: ( 'groupe' )
                    // InternalVueTxt.g:807:4: 'groupe'
                    {
                    match(input,32,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getGroupeEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalVueTxt.g:811:2: ( ( 'note' ) )
                    {
                    // InternalVueTxt.g:811:2: ( ( 'note' ) )
                    // InternalVueTxt.g:812:3: ( 'note' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getNoteEnumLiteralDeclaration_5()); 
                    // InternalVueTxt.g:813:3: ( 'note' )
                    // InternalVueTxt.g:813:4: 'note'
                    {
                    match(input,33,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getNoteEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalVueTxt.g:817:2: ( ( 'absence' ) )
                    {
                    // InternalVueTxt.g:817:2: ( ( 'absence' ) )
                    // InternalVueTxt.g:818:3: ( 'absence' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getAbsenceEnumLiteralDeclaration_6()); 
                    // InternalVueTxt.g:819:3: ( 'absence' )
                    // InternalVueTxt.g:819:4: 'absence'
                    {
                    match(input,34,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getAbsenceEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalVueTxt.g:823:2: ( ( 'commentaire' ) )
                    {
                    // InternalVueTxt.g:823:2: ( ( 'commentaire' ) )
                    // InternalVueTxt.g:824:3: ( 'commentaire' )
                    {
                     before(grammarAccess.getTypeColonneAccess().getCommentaireEnumLiteralDeclaration_7()); 
                    // InternalVueTxt.g:825:3: ( 'commentaire' )
                    // InternalVueTxt.g:825:4: 'commentaire'
                    {
                    match(input,35,FOLLOW_2); 

                    }

                     after(grammarAccess.getTypeColonneAccess().getCommentaireEnumLiteralDeclaration_7()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TypeColonne__Alternatives"


    // $ANTLR start "rule__Absence__Alternatives"
    // InternalVueTxt.g:833:1: rule__Absence__Alternatives : ( ( ( 'aucune' ) ) | ( ( 'justifiee' ) ) | ( ( 'injustifiee' ) ) );
    public final void rule__Absence__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:837:1: ( ( ( 'aucune' ) ) | ( ( 'justifiee' ) ) | ( ( 'injustifiee' ) ) )
            int alt10=3;
            switch ( input.LA(1) ) {
            case 36:
                {
                alt10=1;
                }
                break;
            case 37:
                {
                alt10=2;
                }
                break;
            case 38:
                {
                alt10=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // InternalVueTxt.g:838:2: ( ( 'aucune' ) )
                    {
                    // InternalVueTxt.g:838:2: ( ( 'aucune' ) )
                    // InternalVueTxt.g:839:3: ( 'aucune' )
                    {
                     before(grammarAccess.getAbsenceAccess().getAucuneEnumLiteralDeclaration_0()); 
                    // InternalVueTxt.g:840:3: ( 'aucune' )
                    // InternalVueTxt.g:840:4: 'aucune'
                    {
                    match(input,36,FOLLOW_2); 

                    }

                     after(grammarAccess.getAbsenceAccess().getAucuneEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:844:2: ( ( 'justifiee' ) )
                    {
                    // InternalVueTxt.g:844:2: ( ( 'justifiee' ) )
                    // InternalVueTxt.g:845:3: ( 'justifiee' )
                    {
                     before(grammarAccess.getAbsenceAccess().getJustifieeEnumLiteralDeclaration_1()); 
                    // InternalVueTxt.g:846:3: ( 'justifiee' )
                    // InternalVueTxt.g:846:4: 'justifiee'
                    {
                    match(input,37,FOLLOW_2); 

                    }

                     after(grammarAccess.getAbsenceAccess().getJustifieeEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:850:2: ( ( 'injustifiee' ) )
                    {
                    // InternalVueTxt.g:850:2: ( ( 'injustifiee' ) )
                    // InternalVueTxt.g:851:3: ( 'injustifiee' )
                    {
                     before(grammarAccess.getAbsenceAccess().getInjustifieeEnumLiteralDeclaration_2()); 
                    // InternalVueTxt.g:852:3: ( 'injustifiee' )
                    // InternalVueTxt.g:852:4: 'injustifiee'
                    {
                    match(input,38,FOLLOW_2); 

                    }

                     after(grammarAccess.getAbsenceAccess().getInjustifieeEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Absence__Alternatives"


    // $ANTLR start "rule__Vue__Group__0"
    // InternalVueTxt.g:860:1: rule__Vue__Group__0 : rule__Vue__Group__0__Impl rule__Vue__Group__1 ;
    public final void rule__Vue__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:864:1: ( rule__Vue__Group__0__Impl rule__Vue__Group__1 )
            // InternalVueTxt.g:865:2: rule__Vue__Group__0__Impl rule__Vue__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Vue__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__0"


    // $ANTLR start "rule__Vue__Group__0__Impl"
    // InternalVueTxt.g:872:1: rule__Vue__Group__0__Impl : ( 'vue' ) ;
    public final void rule__Vue__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:876:1: ( ( 'vue' ) )
            // InternalVueTxt.g:877:1: ( 'vue' )
            {
            // InternalVueTxt.g:877:1: ( 'vue' )
            // InternalVueTxt.g:878:2: 'vue'
            {
             before(grammarAccess.getVueAccess().getVueKeyword_0()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getVueKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__0__Impl"


    // $ANTLR start "rule__Vue__Group__1"
    // InternalVueTxt.g:887:1: rule__Vue__Group__1 : rule__Vue__Group__1__Impl rule__Vue__Group__2 ;
    public final void rule__Vue__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:891:1: ( rule__Vue__Group__1__Impl rule__Vue__Group__2 )
            // InternalVueTxt.g:892:2: rule__Vue__Group__1__Impl rule__Vue__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Vue__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__1"


    // $ANTLR start "rule__Vue__Group__1__Impl"
    // InternalVueTxt.g:899:1: rule__Vue__Group__1__Impl : ( ( rule__Vue__NomAssignment_1 ) ) ;
    public final void rule__Vue__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:903:1: ( ( ( rule__Vue__NomAssignment_1 ) ) )
            // InternalVueTxt.g:904:1: ( ( rule__Vue__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:904:1: ( ( rule__Vue__NomAssignment_1 ) )
            // InternalVueTxt.g:905:2: ( rule__Vue__NomAssignment_1 )
            {
             before(grammarAccess.getVueAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:906:2: ( rule__Vue__NomAssignment_1 )
            // InternalVueTxt.g:906:3: rule__Vue__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Vue__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getVueAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__1__Impl"


    // $ANTLR start "rule__Vue__Group__2"
    // InternalVueTxt.g:914:1: rule__Vue__Group__2 : rule__Vue__Group__2__Impl rule__Vue__Group__3 ;
    public final void rule__Vue__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:918:1: ( rule__Vue__Group__2__Impl rule__Vue__Group__3 )
            // InternalVueTxt.g:919:2: rule__Vue__Group__2__Impl rule__Vue__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Vue__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__2"


    // $ANTLR start "rule__Vue__Group__2__Impl"
    // InternalVueTxt.g:926:1: rule__Vue__Group__2__Impl : ( 'releve' ) ;
    public final void rule__Vue__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:930:1: ( ( 'releve' ) )
            // InternalVueTxt.g:931:1: ( 'releve' )
            {
            // InternalVueTxt.g:931:1: ( 'releve' )
            // InternalVueTxt.g:932:2: 'releve'
            {
             before(grammarAccess.getVueAccess().getReleveKeyword_2()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getReleveKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__2__Impl"


    // $ANTLR start "rule__Vue__Group__3"
    // InternalVueTxt.g:941:1: rule__Vue__Group__3 : rule__Vue__Group__3__Impl rule__Vue__Group__4 ;
    public final void rule__Vue__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:945:1: ( rule__Vue__Group__3__Impl rule__Vue__Group__4 )
            // InternalVueTxt.g:946:2: rule__Vue__Group__3__Impl rule__Vue__Group__4
            {
            pushFollow(FOLLOW_6);
            rule__Vue__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__3"


    // $ANTLR start "rule__Vue__Group__3__Impl"
    // InternalVueTxt.g:953:1: rule__Vue__Group__3__Impl : ( ( rule__Vue__ReleveAssignment_3 ) ) ;
    public final void rule__Vue__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:957:1: ( ( ( rule__Vue__ReleveAssignment_3 ) ) )
            // InternalVueTxt.g:958:1: ( ( rule__Vue__ReleveAssignment_3 ) )
            {
            // InternalVueTxt.g:958:1: ( ( rule__Vue__ReleveAssignment_3 ) )
            // InternalVueTxt.g:959:2: ( rule__Vue__ReleveAssignment_3 )
            {
             before(grammarAccess.getVueAccess().getReleveAssignment_3()); 
            // InternalVueTxt.g:960:2: ( rule__Vue__ReleveAssignment_3 )
            // InternalVueTxt.g:960:3: rule__Vue__ReleveAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Vue__ReleveAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getVueAccess().getReleveAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__3__Impl"


    // $ANTLR start "rule__Vue__Group__4"
    // InternalVueTxt.g:968:1: rule__Vue__Group__4 : rule__Vue__Group__4__Impl rule__Vue__Group__5 ;
    public final void rule__Vue__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:972:1: ( rule__Vue__Group__4__Impl rule__Vue__Group__5 )
            // InternalVueTxt.g:973:2: rule__Vue__Group__4__Impl rule__Vue__Group__5
            {
            pushFollow(FOLLOW_6);
            rule__Vue__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__4"


    // $ANTLR start "rule__Vue__Group__4__Impl"
    // InternalVueTxt.g:980:1: rule__Vue__Group__4__Impl : ( ( rule__Vue__Group_4__0 )? ) ;
    public final void rule__Vue__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:984:1: ( ( ( rule__Vue__Group_4__0 )? ) )
            // InternalVueTxt.g:985:1: ( ( rule__Vue__Group_4__0 )? )
            {
            // InternalVueTxt.g:985:1: ( ( rule__Vue__Group_4__0 )? )
            // InternalVueTxt.g:986:2: ( rule__Vue__Group_4__0 )?
            {
             before(grammarAccess.getVueAccess().getGroup_4()); 
            // InternalVueTxt.g:987:2: ( rule__Vue__Group_4__0 )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==41) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalVueTxt.g:987:3: rule__Vue__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Vue__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getVueAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__4__Impl"


    // $ANTLR start "rule__Vue__Group__5"
    // InternalVueTxt.g:995:1: rule__Vue__Group__5 : rule__Vue__Group__5__Impl rule__Vue__Group__6 ;
    public final void rule__Vue__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:999:1: ( rule__Vue__Group__5__Impl rule__Vue__Group__6 )
            // InternalVueTxt.g:1000:2: rule__Vue__Group__5__Impl rule__Vue__Group__6
            {
            pushFollow(FOLLOW_6);
            rule__Vue__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__5"


    // $ANTLR start "rule__Vue__Group__5__Impl"
    // InternalVueTxt.g:1007:1: rule__Vue__Group__5__Impl : ( ( rule__Vue__Group_5__0 )? ) ;
    public final void rule__Vue__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1011:1: ( ( ( rule__Vue__Group_5__0 )? ) )
            // InternalVueTxt.g:1012:1: ( ( rule__Vue__Group_5__0 )? )
            {
            // InternalVueTxt.g:1012:1: ( ( rule__Vue__Group_5__0 )? )
            // InternalVueTxt.g:1013:2: ( rule__Vue__Group_5__0 )?
            {
             before(grammarAccess.getVueAccess().getGroup_5()); 
            // InternalVueTxt.g:1014:2: ( rule__Vue__Group_5__0 )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==44) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalVueTxt.g:1014:3: rule__Vue__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Vue__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getVueAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__5__Impl"


    // $ANTLR start "rule__Vue__Group__6"
    // InternalVueTxt.g:1022:1: rule__Vue__Group__6 : rule__Vue__Group__6__Impl rule__Vue__Group__7 ;
    public final void rule__Vue__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1026:1: ( rule__Vue__Group__6__Impl rule__Vue__Group__7 )
            // InternalVueTxt.g:1027:2: rule__Vue__Group__6__Impl rule__Vue__Group__7
            {
            pushFollow(FOLLOW_6);
            rule__Vue__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__6"


    // $ANTLR start "rule__Vue__Group__6__Impl"
    // InternalVueTxt.g:1034:1: rule__Vue__Group__6__Impl : ( ( rule__Vue__Group_6__0 )? ) ;
    public final void rule__Vue__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1038:1: ( ( ( rule__Vue__Group_6__0 )? ) )
            // InternalVueTxt.g:1039:1: ( ( rule__Vue__Group_6__0 )? )
            {
            // InternalVueTxt.g:1039:1: ( ( rule__Vue__Group_6__0 )? )
            // InternalVueTxt.g:1040:2: ( rule__Vue__Group_6__0 )?
            {
             before(grammarAccess.getVueAccess().getGroup_6()); 
            // InternalVueTxt.g:1041:2: ( rule__Vue__Group_6__0 )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==45) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalVueTxt.g:1041:3: rule__Vue__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Vue__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getVueAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__6__Impl"


    // $ANTLR start "rule__Vue__Group__7"
    // InternalVueTxt.g:1049:1: rule__Vue__Group__7 : rule__Vue__Group__7__Impl ;
    public final void rule__Vue__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1053:1: ( rule__Vue__Group__7__Impl )
            // InternalVueTxt.g:1054:2: rule__Vue__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__7"


    // $ANTLR start "rule__Vue__Group__7__Impl"
    // InternalVueTxt.g:1060:1: rule__Vue__Group__7__Impl : ( ( rule__Vue__Group_7__0 )? ) ;
    public final void rule__Vue__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1064:1: ( ( ( rule__Vue__Group_7__0 )? ) )
            // InternalVueTxt.g:1065:1: ( ( rule__Vue__Group_7__0 )? )
            {
            // InternalVueTxt.g:1065:1: ( ( rule__Vue__Group_7__0 )? )
            // InternalVueTxt.g:1066:2: ( rule__Vue__Group_7__0 )?
            {
             before(grammarAccess.getVueAccess().getGroup_7()); 
            // InternalVueTxt.g:1067:2: ( rule__Vue__Group_7__0 )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==46) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalVueTxt.g:1067:3: rule__Vue__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Vue__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getVueAccess().getGroup_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group__7__Impl"


    // $ANTLR start "rule__Vue__Group_4__0"
    // InternalVueTxt.g:1076:1: rule__Vue__Group_4__0 : rule__Vue__Group_4__0__Impl rule__Vue__Group_4__1 ;
    public final void rule__Vue__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1080:1: ( rule__Vue__Group_4__0__Impl rule__Vue__Group_4__1 )
            // InternalVueTxt.g:1081:2: rule__Vue__Group_4__0__Impl rule__Vue__Group_4__1
            {
            pushFollow(FOLLOW_7);
            rule__Vue__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__0"


    // $ANTLR start "rule__Vue__Group_4__0__Impl"
    // InternalVueTxt.g:1088:1: rule__Vue__Group_4__0__Impl : ( 'requetes' ) ;
    public final void rule__Vue__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1092:1: ( ( 'requetes' ) )
            // InternalVueTxt.g:1093:1: ( 'requetes' )
            {
            // InternalVueTxt.g:1093:1: ( 'requetes' )
            // InternalVueTxt.g:1094:2: 'requetes'
            {
             before(grammarAccess.getVueAccess().getRequetesKeyword_4_0()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getRequetesKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__0__Impl"


    // $ANTLR start "rule__Vue__Group_4__1"
    // InternalVueTxt.g:1103:1: rule__Vue__Group_4__1 : rule__Vue__Group_4__1__Impl rule__Vue__Group_4__2 ;
    public final void rule__Vue__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1107:1: ( rule__Vue__Group_4__1__Impl rule__Vue__Group_4__2 )
            // InternalVueTxt.g:1108:2: rule__Vue__Group_4__1__Impl rule__Vue__Group_4__2
            {
            pushFollow(FOLLOW_8);
            rule__Vue__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__1"


    // $ANTLR start "rule__Vue__Group_4__1__Impl"
    // InternalVueTxt.g:1115:1: rule__Vue__Group_4__1__Impl : ( '{' ) ;
    public final void rule__Vue__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1119:1: ( ( '{' ) )
            // InternalVueTxt.g:1120:1: ( '{' )
            {
            // InternalVueTxt.g:1120:1: ( '{' )
            // InternalVueTxt.g:1121:2: '{'
            {
             before(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_4_1()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__1__Impl"


    // $ANTLR start "rule__Vue__Group_4__2"
    // InternalVueTxt.g:1130:1: rule__Vue__Group_4__2 : rule__Vue__Group_4__2__Impl rule__Vue__Group_4__3 ;
    public final void rule__Vue__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1134:1: ( rule__Vue__Group_4__2__Impl rule__Vue__Group_4__3 )
            // InternalVueTxt.g:1135:2: rule__Vue__Group_4__2__Impl rule__Vue__Group_4__3
            {
            pushFollow(FOLLOW_8);
            rule__Vue__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_4__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__2"


    // $ANTLR start "rule__Vue__Group_4__2__Impl"
    // InternalVueTxt.g:1142:1: rule__Vue__Group_4__2__Impl : ( ( rule__Vue__RequetesAssignment_4_2 )* ) ;
    public final void rule__Vue__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1146:1: ( ( ( rule__Vue__RequetesAssignment_4_2 )* ) )
            // InternalVueTxt.g:1147:1: ( ( rule__Vue__RequetesAssignment_4_2 )* )
            {
            // InternalVueTxt.g:1147:1: ( ( rule__Vue__RequetesAssignment_4_2 )* )
            // InternalVueTxt.g:1148:2: ( rule__Vue__RequetesAssignment_4_2 )*
            {
             before(grammarAccess.getVueAccess().getRequetesAssignment_4_2()); 
            // InternalVueTxt.g:1149:2: ( rule__Vue__RequetesAssignment_4_2 )*
            loop15:
            do {
                int alt15=2;
                int LA15_0 = input.LA(1);

                if ( (LA15_0==32||LA15_0==34||(LA15_0>=47 && LA15_0<=48)||LA15_0==50) ) {
                    alt15=1;
                }


                switch (alt15) {
            	case 1 :
            	    // InternalVueTxt.g:1149:3: rule__Vue__RequetesAssignment_4_2
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__Vue__RequetesAssignment_4_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop15;
                }
            } while (true);

             after(grammarAccess.getVueAccess().getRequetesAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__2__Impl"


    // $ANTLR start "rule__Vue__Group_4__3"
    // InternalVueTxt.g:1157:1: rule__Vue__Group_4__3 : rule__Vue__Group_4__3__Impl ;
    public final void rule__Vue__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1161:1: ( rule__Vue__Group_4__3__Impl )
            // InternalVueTxt.g:1162:2: rule__Vue__Group_4__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group_4__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__3"


    // $ANTLR start "rule__Vue__Group_4__3__Impl"
    // InternalVueTxt.g:1168:1: rule__Vue__Group_4__3__Impl : ( '}' ) ;
    public final void rule__Vue__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1172:1: ( ( '}' ) )
            // InternalVueTxt.g:1173:1: ( '}' )
            {
            // InternalVueTxt.g:1173:1: ( '}' )
            // InternalVueTxt.g:1174:2: '}'
            {
             before(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_4_3()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_4_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_4__3__Impl"


    // $ANTLR start "rule__Vue__Group_5__0"
    // InternalVueTxt.g:1184:1: rule__Vue__Group_5__0 : rule__Vue__Group_5__0__Impl rule__Vue__Group_5__1 ;
    public final void rule__Vue__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1188:1: ( rule__Vue__Group_5__0__Impl rule__Vue__Group_5__1 )
            // InternalVueTxt.g:1189:2: rule__Vue__Group_5__0__Impl rule__Vue__Group_5__1
            {
            pushFollow(FOLLOW_7);
            rule__Vue__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__0"


    // $ANTLR start "rule__Vue__Group_5__0__Impl"
    // InternalVueTxt.g:1196:1: rule__Vue__Group_5__0__Impl : ( 'miseEnEvidence' ) ;
    public final void rule__Vue__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1200:1: ( ( 'miseEnEvidence' ) )
            // InternalVueTxt.g:1201:1: ( 'miseEnEvidence' )
            {
            // InternalVueTxt.g:1201:1: ( 'miseEnEvidence' )
            // InternalVueTxt.g:1202:2: 'miseEnEvidence'
            {
             before(grammarAccess.getVueAccess().getMiseEnEvidenceKeyword_5_0()); 
            match(input,44,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getMiseEnEvidenceKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__0__Impl"


    // $ANTLR start "rule__Vue__Group_5__1"
    // InternalVueTxt.g:1211:1: rule__Vue__Group_5__1 : rule__Vue__Group_5__1__Impl rule__Vue__Group_5__2 ;
    public final void rule__Vue__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1215:1: ( rule__Vue__Group_5__1__Impl rule__Vue__Group_5__2 )
            // InternalVueTxt.g:1216:2: rule__Vue__Group_5__1__Impl rule__Vue__Group_5__2
            {
            pushFollow(FOLLOW_10);
            rule__Vue__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__1"


    // $ANTLR start "rule__Vue__Group_5__1__Impl"
    // InternalVueTxt.g:1223:1: rule__Vue__Group_5__1__Impl : ( '{' ) ;
    public final void rule__Vue__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1227:1: ( ( '{' ) )
            // InternalVueTxt.g:1228:1: ( '{' )
            {
            // InternalVueTxt.g:1228:1: ( '{' )
            // InternalVueTxt.g:1229:2: '{'
            {
             before(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_5_1()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__1__Impl"


    // $ANTLR start "rule__Vue__Group_5__2"
    // InternalVueTxt.g:1238:1: rule__Vue__Group_5__2 : rule__Vue__Group_5__2__Impl rule__Vue__Group_5__3 ;
    public final void rule__Vue__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1242:1: ( rule__Vue__Group_5__2__Impl rule__Vue__Group_5__3 )
            // InternalVueTxt.g:1243:2: rule__Vue__Group_5__2__Impl rule__Vue__Group_5__3
            {
            pushFollow(FOLLOW_10);
            rule__Vue__Group_5__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_5__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__2"


    // $ANTLR start "rule__Vue__Group_5__2__Impl"
    // InternalVueTxt.g:1250:1: rule__Vue__Group_5__2__Impl : ( ( rule__Vue__MiseEnEvidenceAssignment_5_2 )* ) ;
    public final void rule__Vue__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1254:1: ( ( ( rule__Vue__MiseEnEvidenceAssignment_5_2 )* ) )
            // InternalVueTxt.g:1255:1: ( ( rule__Vue__MiseEnEvidenceAssignment_5_2 )* )
            {
            // InternalVueTxt.g:1255:1: ( ( rule__Vue__MiseEnEvidenceAssignment_5_2 )* )
            // InternalVueTxt.g:1256:2: ( rule__Vue__MiseEnEvidenceAssignment_5_2 )*
            {
             before(grammarAccess.getVueAccess().getMiseEnEvidenceAssignment_5_2()); 
            // InternalVueTxt.g:1257:2: ( rule__Vue__MiseEnEvidenceAssignment_5_2 )*
            loop16:
            do {
                int alt16=2;
                int LA16_0 = input.LA(1);

                if ( (LA16_0==54) ) {
                    alt16=1;
                }


                switch (alt16) {
            	case 1 :
            	    // InternalVueTxt.g:1257:3: rule__Vue__MiseEnEvidenceAssignment_5_2
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__Vue__MiseEnEvidenceAssignment_5_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop16;
                }
            } while (true);

             after(grammarAccess.getVueAccess().getMiseEnEvidenceAssignment_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__2__Impl"


    // $ANTLR start "rule__Vue__Group_5__3"
    // InternalVueTxt.g:1265:1: rule__Vue__Group_5__3 : rule__Vue__Group_5__3__Impl ;
    public final void rule__Vue__Group_5__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1269:1: ( rule__Vue__Group_5__3__Impl )
            // InternalVueTxt.g:1270:2: rule__Vue__Group_5__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group_5__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__3"


    // $ANTLR start "rule__Vue__Group_5__3__Impl"
    // InternalVueTxt.g:1276:1: rule__Vue__Group_5__3__Impl : ( '}' ) ;
    public final void rule__Vue__Group_5__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1280:1: ( ( '}' ) )
            // InternalVueTxt.g:1281:1: ( '}' )
            {
            // InternalVueTxt.g:1281:1: ( '}' )
            // InternalVueTxt.g:1282:2: '}'
            {
             before(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_5_3()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_5_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_5__3__Impl"


    // $ANTLR start "rule__Vue__Group_6__0"
    // InternalVueTxt.g:1292:1: rule__Vue__Group_6__0 : rule__Vue__Group_6__0__Impl rule__Vue__Group_6__1 ;
    public final void rule__Vue__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1296:1: ( rule__Vue__Group_6__0__Impl rule__Vue__Group_6__1 )
            // InternalVueTxt.g:1297:2: rule__Vue__Group_6__0__Impl rule__Vue__Group_6__1
            {
            pushFollow(FOLLOW_7);
            rule__Vue__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__0"


    // $ANTLR start "rule__Vue__Group_6__0__Impl"
    // InternalVueTxt.g:1304:1: rule__Vue__Group_6__0__Impl : ( 'graphiques' ) ;
    public final void rule__Vue__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1308:1: ( ( 'graphiques' ) )
            // InternalVueTxt.g:1309:1: ( 'graphiques' )
            {
            // InternalVueTxt.g:1309:1: ( 'graphiques' )
            // InternalVueTxt.g:1310:2: 'graphiques'
            {
             before(grammarAccess.getVueAccess().getGraphiquesKeyword_6_0()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getGraphiquesKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__0__Impl"


    // $ANTLR start "rule__Vue__Group_6__1"
    // InternalVueTxt.g:1319:1: rule__Vue__Group_6__1 : rule__Vue__Group_6__1__Impl rule__Vue__Group_6__2 ;
    public final void rule__Vue__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1323:1: ( rule__Vue__Group_6__1__Impl rule__Vue__Group_6__2 )
            // InternalVueTxt.g:1324:2: rule__Vue__Group_6__1__Impl rule__Vue__Group_6__2
            {
            pushFollow(FOLLOW_12);
            rule__Vue__Group_6__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_6__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__1"


    // $ANTLR start "rule__Vue__Group_6__1__Impl"
    // InternalVueTxt.g:1331:1: rule__Vue__Group_6__1__Impl : ( '{' ) ;
    public final void rule__Vue__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1335:1: ( ( '{' ) )
            // InternalVueTxt.g:1336:1: ( '{' )
            {
            // InternalVueTxt.g:1336:1: ( '{' )
            // InternalVueTxt.g:1337:2: '{'
            {
             before(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_6_1()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__1__Impl"


    // $ANTLR start "rule__Vue__Group_6__2"
    // InternalVueTxt.g:1346:1: rule__Vue__Group_6__2 : rule__Vue__Group_6__2__Impl rule__Vue__Group_6__3 ;
    public final void rule__Vue__Group_6__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1350:1: ( rule__Vue__Group_6__2__Impl rule__Vue__Group_6__3 )
            // InternalVueTxt.g:1351:2: rule__Vue__Group_6__2__Impl rule__Vue__Group_6__3
            {
            pushFollow(FOLLOW_12);
            rule__Vue__Group_6__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_6__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__2"


    // $ANTLR start "rule__Vue__Group_6__2__Impl"
    // InternalVueTxt.g:1358:1: rule__Vue__Group_6__2__Impl : ( ( rule__Vue__GraphiquesAssignment_6_2 )* ) ;
    public final void rule__Vue__Group_6__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1362:1: ( ( ( rule__Vue__GraphiquesAssignment_6_2 )* ) )
            // InternalVueTxt.g:1363:1: ( ( rule__Vue__GraphiquesAssignment_6_2 )* )
            {
            // InternalVueTxt.g:1363:1: ( ( rule__Vue__GraphiquesAssignment_6_2 )* )
            // InternalVueTxt.g:1364:2: ( rule__Vue__GraphiquesAssignment_6_2 )*
            {
             before(grammarAccess.getVueAccess().getGraphiquesAssignment_6_2()); 
            // InternalVueTxt.g:1365:2: ( rule__Vue__GraphiquesAssignment_6_2 )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==56||LA17_0==62) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalVueTxt.g:1365:3: rule__Vue__GraphiquesAssignment_6_2
            	    {
            	    pushFollow(FOLLOW_13);
            	    rule__Vue__GraphiquesAssignment_6_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

             after(grammarAccess.getVueAccess().getGraphiquesAssignment_6_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__2__Impl"


    // $ANTLR start "rule__Vue__Group_6__3"
    // InternalVueTxt.g:1373:1: rule__Vue__Group_6__3 : rule__Vue__Group_6__3__Impl ;
    public final void rule__Vue__Group_6__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1377:1: ( rule__Vue__Group_6__3__Impl )
            // InternalVueTxt.g:1378:2: rule__Vue__Group_6__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group_6__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__3"


    // $ANTLR start "rule__Vue__Group_6__3__Impl"
    // InternalVueTxt.g:1384:1: rule__Vue__Group_6__3__Impl : ( '}' ) ;
    public final void rule__Vue__Group_6__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1388:1: ( ( '}' ) )
            // InternalVueTxt.g:1389:1: ( '}' )
            {
            // InternalVueTxt.g:1389:1: ( '}' )
            // InternalVueTxt.g:1390:2: '}'
            {
             before(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_6_3()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_6_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_6__3__Impl"


    // $ANTLR start "rule__Vue__Group_7__0"
    // InternalVueTxt.g:1400:1: rule__Vue__Group_7__0 : rule__Vue__Group_7__0__Impl rule__Vue__Group_7__1 ;
    public final void rule__Vue__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1404:1: ( rule__Vue__Group_7__0__Impl rule__Vue__Group_7__1 )
            // InternalVueTxt.g:1405:2: rule__Vue__Group_7__0__Impl rule__Vue__Group_7__1
            {
            pushFollow(FOLLOW_7);
            rule__Vue__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_7__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__0"


    // $ANTLR start "rule__Vue__Group_7__0__Impl"
    // InternalVueTxt.g:1412:1: rule__Vue__Group_7__0__Impl : ( 'exports' ) ;
    public final void rule__Vue__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1416:1: ( ( 'exports' ) )
            // InternalVueTxt.g:1417:1: ( 'exports' )
            {
            // InternalVueTxt.g:1417:1: ( 'exports' )
            // InternalVueTxt.g:1418:2: 'exports'
            {
             before(grammarAccess.getVueAccess().getExportsKeyword_7_0()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getExportsKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__0__Impl"


    // $ANTLR start "rule__Vue__Group_7__1"
    // InternalVueTxt.g:1427:1: rule__Vue__Group_7__1 : rule__Vue__Group_7__1__Impl rule__Vue__Group_7__2 ;
    public final void rule__Vue__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1431:1: ( rule__Vue__Group_7__1__Impl rule__Vue__Group_7__2 )
            // InternalVueTxt.g:1432:2: rule__Vue__Group_7__1__Impl rule__Vue__Group_7__2
            {
            pushFollow(FOLLOW_14);
            rule__Vue__Group_7__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_7__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__1"


    // $ANTLR start "rule__Vue__Group_7__1__Impl"
    // InternalVueTxt.g:1439:1: rule__Vue__Group_7__1__Impl : ( '{' ) ;
    public final void rule__Vue__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1443:1: ( ( '{' ) )
            // InternalVueTxt.g:1444:1: ( '{' )
            {
            // InternalVueTxt.g:1444:1: ( '{' )
            // InternalVueTxt.g:1445:2: '{'
            {
             before(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_7_1()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_7_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__1__Impl"


    // $ANTLR start "rule__Vue__Group_7__2"
    // InternalVueTxt.g:1454:1: rule__Vue__Group_7__2 : rule__Vue__Group_7__2__Impl rule__Vue__Group_7__3 ;
    public final void rule__Vue__Group_7__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1458:1: ( rule__Vue__Group_7__2__Impl rule__Vue__Group_7__3 )
            // InternalVueTxt.g:1459:2: rule__Vue__Group_7__2__Impl rule__Vue__Group_7__3
            {
            pushFollow(FOLLOW_14);
            rule__Vue__Group_7__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Vue__Group_7__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__2"


    // $ANTLR start "rule__Vue__Group_7__2__Impl"
    // InternalVueTxt.g:1466:1: rule__Vue__Group_7__2__Impl : ( ( rule__Vue__FormatsExportAssignment_7_2 )* ) ;
    public final void rule__Vue__Group_7__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1470:1: ( ( ( rule__Vue__FormatsExportAssignment_7_2 )* ) )
            // InternalVueTxt.g:1471:1: ( ( rule__Vue__FormatsExportAssignment_7_2 )* )
            {
            // InternalVueTxt.g:1471:1: ( ( rule__Vue__FormatsExportAssignment_7_2 )* )
            // InternalVueTxt.g:1472:2: ( rule__Vue__FormatsExportAssignment_7_2 )*
            {
             before(grammarAccess.getVueAccess().getFormatsExportAssignment_7_2()); 
            // InternalVueTxt.g:1473:2: ( rule__Vue__FormatsExportAssignment_7_2 )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==64) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalVueTxt.g:1473:3: rule__Vue__FormatsExportAssignment_7_2
            	    {
            	    pushFollow(FOLLOW_15);
            	    rule__Vue__FormatsExportAssignment_7_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

             after(grammarAccess.getVueAccess().getFormatsExportAssignment_7_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__2__Impl"


    // $ANTLR start "rule__Vue__Group_7__3"
    // InternalVueTxt.g:1481:1: rule__Vue__Group_7__3 : rule__Vue__Group_7__3__Impl ;
    public final void rule__Vue__Group_7__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1485:1: ( rule__Vue__Group_7__3__Impl )
            // InternalVueTxt.g:1486:2: rule__Vue__Group_7__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Vue__Group_7__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__3"


    // $ANTLR start "rule__Vue__Group_7__3__Impl"
    // InternalVueTxt.g:1492:1: rule__Vue__Group_7__3__Impl : ( '}' ) ;
    public final void rule__Vue__Group_7__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1496:1: ( ( '}' ) )
            // InternalVueTxt.g:1497:1: ( '}' )
            {
            // InternalVueTxt.g:1497:1: ( '}' )
            // InternalVueTxt.g:1498:2: '}'
            {
             before(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_7_3()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getRightCurlyBracketKeyword_7_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__Group_7__3__Impl"


    // $ANTLR start "rule__RequeteSeuil__Group__0"
    // InternalVueTxt.g:1508:1: rule__RequeteSeuil__Group__0 : rule__RequeteSeuil__Group__0__Impl rule__RequeteSeuil__Group__1 ;
    public final void rule__RequeteSeuil__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1512:1: ( rule__RequeteSeuil__Group__0__Impl rule__RequeteSeuil__Group__1 )
            // InternalVueTxt.g:1513:2: rule__RequeteSeuil__Group__0__Impl rule__RequeteSeuil__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteSeuil__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__0"


    // $ANTLR start "rule__RequeteSeuil__Group__0__Impl"
    // InternalVueTxt.g:1520:1: rule__RequeteSeuil__Group__0__Impl : ( 'seuil' ) ;
    public final void rule__RequeteSeuil__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1524:1: ( ( 'seuil' ) )
            // InternalVueTxt.g:1525:1: ( 'seuil' )
            {
            // InternalVueTxt.g:1525:1: ( 'seuil' )
            // InternalVueTxt.g:1526:2: 'seuil'
            {
             before(grammarAccess.getRequeteSeuilAccess().getSeuilKeyword_0()); 
            match(input,47,FOLLOW_2); 
             after(grammarAccess.getRequeteSeuilAccess().getSeuilKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__0__Impl"


    // $ANTLR start "rule__RequeteSeuil__Group__1"
    // InternalVueTxt.g:1535:1: rule__RequeteSeuil__Group__1 : rule__RequeteSeuil__Group__1__Impl rule__RequeteSeuil__Group__2 ;
    public final void rule__RequeteSeuil__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1539:1: ( rule__RequeteSeuil__Group__1__Impl rule__RequeteSeuil__Group__2 )
            // InternalVueTxt.g:1540:2: rule__RequeteSeuil__Group__1__Impl rule__RequeteSeuil__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__RequeteSeuil__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__1"


    // $ANTLR start "rule__RequeteSeuil__Group__1__Impl"
    // InternalVueTxt.g:1547:1: rule__RequeteSeuil__Group__1__Impl : ( ( rule__RequeteSeuil__NomAssignment_1 ) ) ;
    public final void rule__RequeteSeuil__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1551:1: ( ( ( rule__RequeteSeuil__NomAssignment_1 ) ) )
            // InternalVueTxt.g:1552:1: ( ( rule__RequeteSeuil__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:1552:1: ( ( rule__RequeteSeuil__NomAssignment_1 ) )
            // InternalVueTxt.g:1553:2: ( rule__RequeteSeuil__NomAssignment_1 )
            {
             before(grammarAccess.getRequeteSeuilAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:1554:2: ( rule__RequeteSeuil__NomAssignment_1 )
            // InternalVueTxt.g:1554:3: rule__RequeteSeuil__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteSeuilAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__1__Impl"


    // $ANTLR start "rule__RequeteSeuil__Group__2"
    // InternalVueTxt.g:1562:1: rule__RequeteSeuil__Group__2 : rule__RequeteSeuil__Group__2__Impl rule__RequeteSeuil__Group__3 ;
    public final void rule__RequeteSeuil__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1566:1: ( rule__RequeteSeuil__Group__2__Impl rule__RequeteSeuil__Group__3 )
            // InternalVueTxt.g:1567:2: rule__RequeteSeuil__Group__2__Impl rule__RequeteSeuil__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__RequeteSeuil__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__2"


    // $ANTLR start "rule__RequeteSeuil__Group__2__Impl"
    // InternalVueTxt.g:1574:1: rule__RequeteSeuil__Group__2__Impl : ( ( rule__RequeteSeuil__SourceAssignment_2 ) ) ;
    public final void rule__RequeteSeuil__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1578:1: ( ( ( rule__RequeteSeuil__SourceAssignment_2 ) ) )
            // InternalVueTxt.g:1579:1: ( ( rule__RequeteSeuil__SourceAssignment_2 ) )
            {
            // InternalVueTxt.g:1579:1: ( ( rule__RequeteSeuil__SourceAssignment_2 ) )
            // InternalVueTxt.g:1580:2: ( rule__RequeteSeuil__SourceAssignment_2 )
            {
             before(grammarAccess.getRequeteSeuilAccess().getSourceAssignment_2()); 
            // InternalVueTxt.g:1581:2: ( rule__RequeteSeuil__SourceAssignment_2 )
            // InternalVueTxt.g:1581:3: rule__RequeteSeuil__SourceAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__SourceAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRequeteSeuilAccess().getSourceAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__2__Impl"


    // $ANTLR start "rule__RequeteSeuil__Group__3"
    // InternalVueTxt.g:1589:1: rule__RequeteSeuil__Group__3 : rule__RequeteSeuil__Group__3__Impl rule__RequeteSeuil__Group__4 ;
    public final void rule__RequeteSeuil__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1593:1: ( rule__RequeteSeuil__Group__3__Impl rule__RequeteSeuil__Group__4 )
            // InternalVueTxt.g:1594:2: rule__RequeteSeuil__Group__3__Impl rule__RequeteSeuil__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__RequeteSeuil__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__3"


    // $ANTLR start "rule__RequeteSeuil__Group__3__Impl"
    // InternalVueTxt.g:1601:1: rule__RequeteSeuil__Group__3__Impl : ( ( rule__RequeteSeuil__ComparateurAssignment_3 ) ) ;
    public final void rule__RequeteSeuil__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1605:1: ( ( ( rule__RequeteSeuil__ComparateurAssignment_3 ) ) )
            // InternalVueTxt.g:1606:1: ( ( rule__RequeteSeuil__ComparateurAssignment_3 ) )
            {
            // InternalVueTxt.g:1606:1: ( ( rule__RequeteSeuil__ComparateurAssignment_3 ) )
            // InternalVueTxt.g:1607:2: ( rule__RequeteSeuil__ComparateurAssignment_3 )
            {
             before(grammarAccess.getRequeteSeuilAccess().getComparateurAssignment_3()); 
            // InternalVueTxt.g:1608:2: ( rule__RequeteSeuil__ComparateurAssignment_3 )
            // InternalVueTxt.g:1608:3: rule__RequeteSeuil__ComparateurAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__ComparateurAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getRequeteSeuilAccess().getComparateurAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__3__Impl"


    // $ANTLR start "rule__RequeteSeuil__Group__4"
    // InternalVueTxt.g:1616:1: rule__RequeteSeuil__Group__4 : rule__RequeteSeuil__Group__4__Impl ;
    public final void rule__RequeteSeuil__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1620:1: ( rule__RequeteSeuil__Group__4__Impl )
            // InternalVueTxt.g:1621:2: rule__RequeteSeuil__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__4"


    // $ANTLR start "rule__RequeteSeuil__Group__4__Impl"
    // InternalVueTxt.g:1627:1: rule__RequeteSeuil__Group__4__Impl : ( ( rule__RequeteSeuil__SeuilAssignment_4 ) ) ;
    public final void rule__RequeteSeuil__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1631:1: ( ( ( rule__RequeteSeuil__SeuilAssignment_4 ) ) )
            // InternalVueTxt.g:1632:1: ( ( rule__RequeteSeuil__SeuilAssignment_4 ) )
            {
            // InternalVueTxt.g:1632:1: ( ( rule__RequeteSeuil__SeuilAssignment_4 ) )
            // InternalVueTxt.g:1633:2: ( rule__RequeteSeuil__SeuilAssignment_4 )
            {
             before(grammarAccess.getRequeteSeuilAccess().getSeuilAssignment_4()); 
            // InternalVueTxt.g:1634:2: ( rule__RequeteSeuil__SeuilAssignment_4 )
            // InternalVueTxt.g:1634:3: rule__RequeteSeuil__SeuilAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__RequeteSeuil__SeuilAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getRequeteSeuilAccess().getSeuilAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__Group__4__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__0"
    // InternalVueTxt.g:1643:1: rule__RequeteEcartMoyenne__Group__0 : rule__RequeteEcartMoyenne__Group__0__Impl rule__RequeteEcartMoyenne__Group__1 ;
    public final void rule__RequeteEcartMoyenne__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1647:1: ( rule__RequeteEcartMoyenne__Group__0__Impl rule__RequeteEcartMoyenne__Group__1 )
            // InternalVueTxt.g:1648:2: rule__RequeteEcartMoyenne__Group__0__Impl rule__RequeteEcartMoyenne__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteEcartMoyenne__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__0"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__0__Impl"
    // InternalVueTxt.g:1655:1: rule__RequeteEcartMoyenne__Group__0__Impl : ( 'ecartMoyenne' ) ;
    public final void rule__RequeteEcartMoyenne__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1659:1: ( ( 'ecartMoyenne' ) )
            // InternalVueTxt.g:1660:1: ( 'ecartMoyenne' )
            {
            // InternalVueTxt.g:1660:1: ( 'ecartMoyenne' )
            // InternalVueTxt.g:1661:2: 'ecartMoyenne'
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getEcartMoyenneKeyword_0()); 
            match(input,48,FOLLOW_2); 
             after(grammarAccess.getRequeteEcartMoyenneAccess().getEcartMoyenneKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__0__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__1"
    // InternalVueTxt.g:1670:1: rule__RequeteEcartMoyenne__Group__1 : rule__RequeteEcartMoyenne__Group__1__Impl rule__RequeteEcartMoyenne__Group__2 ;
    public final void rule__RequeteEcartMoyenne__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1674:1: ( rule__RequeteEcartMoyenne__Group__1__Impl rule__RequeteEcartMoyenne__Group__2 )
            // InternalVueTxt.g:1675:2: rule__RequeteEcartMoyenne__Group__1__Impl rule__RequeteEcartMoyenne__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__RequeteEcartMoyenne__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__1"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__1__Impl"
    // InternalVueTxt.g:1682:1: rule__RequeteEcartMoyenne__Group__1__Impl : ( ( rule__RequeteEcartMoyenne__NomAssignment_1 ) ) ;
    public final void rule__RequeteEcartMoyenne__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1686:1: ( ( ( rule__RequeteEcartMoyenne__NomAssignment_1 ) ) )
            // InternalVueTxt.g:1687:1: ( ( rule__RequeteEcartMoyenne__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:1687:1: ( ( rule__RequeteEcartMoyenne__NomAssignment_1 ) )
            // InternalVueTxt.g:1688:2: ( rule__RequeteEcartMoyenne__NomAssignment_1 )
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:1689:2: ( rule__RequeteEcartMoyenne__NomAssignment_1 )
            // InternalVueTxt.g:1689:3: rule__RequeteEcartMoyenne__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteEcartMoyenneAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__1__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__2"
    // InternalVueTxt.g:1697:1: rule__RequeteEcartMoyenne__Group__2 : rule__RequeteEcartMoyenne__Group__2__Impl rule__RequeteEcartMoyenne__Group__3 ;
    public final void rule__RequeteEcartMoyenne__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1701:1: ( rule__RequeteEcartMoyenne__Group__2__Impl rule__RequeteEcartMoyenne__Group__3 )
            // InternalVueTxt.g:1702:2: rule__RequeteEcartMoyenne__Group__2__Impl rule__RequeteEcartMoyenne__Group__3
            {
            pushFollow(FOLLOW_20);
            rule__RequeteEcartMoyenne__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__2"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__2__Impl"
    // InternalVueTxt.g:1709:1: rule__RequeteEcartMoyenne__Group__2__Impl : ( ( rule__RequeteEcartMoyenne__SourceAssignment_2 ) ) ;
    public final void rule__RequeteEcartMoyenne__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1713:1: ( ( ( rule__RequeteEcartMoyenne__SourceAssignment_2 ) ) )
            // InternalVueTxt.g:1714:1: ( ( rule__RequeteEcartMoyenne__SourceAssignment_2 ) )
            {
            // InternalVueTxt.g:1714:1: ( ( rule__RequeteEcartMoyenne__SourceAssignment_2 ) )
            // InternalVueTxt.g:1715:2: ( rule__RequeteEcartMoyenne__SourceAssignment_2 )
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getSourceAssignment_2()); 
            // InternalVueTxt.g:1716:2: ( rule__RequeteEcartMoyenne__SourceAssignment_2 )
            // InternalVueTxt.g:1716:3: rule__RequeteEcartMoyenne__SourceAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__SourceAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRequeteEcartMoyenneAccess().getSourceAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__2__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__3"
    // InternalVueTxt.g:1724:1: rule__RequeteEcartMoyenne__Group__3 : rule__RequeteEcartMoyenne__Group__3__Impl ;
    public final void rule__RequeteEcartMoyenne__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1728:1: ( rule__RequeteEcartMoyenne__Group__3__Impl )
            // InternalVueTxt.g:1729:2: rule__RequeteEcartMoyenne__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__3"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group__3__Impl"
    // InternalVueTxt.g:1735:1: rule__RequeteEcartMoyenne__Group__3__Impl : ( ( rule__RequeteEcartMoyenne__Group_3__0 )? ) ;
    public final void rule__RequeteEcartMoyenne__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1739:1: ( ( ( rule__RequeteEcartMoyenne__Group_3__0 )? ) )
            // InternalVueTxt.g:1740:1: ( ( rule__RequeteEcartMoyenne__Group_3__0 )? )
            {
            // InternalVueTxt.g:1740:1: ( ( rule__RequeteEcartMoyenne__Group_3__0 )? )
            // InternalVueTxt.g:1741:2: ( rule__RequeteEcartMoyenne__Group_3__0 )?
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getGroup_3()); 
            // InternalVueTxt.g:1742:2: ( rule__RequeteEcartMoyenne__Group_3__0 )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==49) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalVueTxt.g:1742:3: rule__RequeteEcartMoyenne__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__RequeteEcartMoyenne__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getRequeteEcartMoyenneAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group__3__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group_3__0"
    // InternalVueTxt.g:1751:1: rule__RequeteEcartMoyenne__Group_3__0 : rule__RequeteEcartMoyenne__Group_3__0__Impl rule__RequeteEcartMoyenne__Group_3__1 ;
    public final void rule__RequeteEcartMoyenne__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1755:1: ( rule__RequeteEcartMoyenne__Group_3__0__Impl rule__RequeteEcartMoyenne__Group_3__1 )
            // InternalVueTxt.g:1756:2: rule__RequeteEcartMoyenne__Group_3__0__Impl rule__RequeteEcartMoyenne__Group_3__1
            {
            pushFollow(FOLLOW_19);
            rule__RequeteEcartMoyenne__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group_3__0"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group_3__0__Impl"
    // InternalVueTxt.g:1763:1: rule__RequeteEcartMoyenne__Group_3__0__Impl : ( 'multiple' ) ;
    public final void rule__RequeteEcartMoyenne__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1767:1: ( ( 'multiple' ) )
            // InternalVueTxt.g:1768:1: ( 'multiple' )
            {
            // InternalVueTxt.g:1768:1: ( 'multiple' )
            // InternalVueTxt.g:1769:2: 'multiple'
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleKeyword_3_0()); 
            match(input,49,FOLLOW_2); 
             after(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group_3__0__Impl"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group_3__1"
    // InternalVueTxt.g:1778:1: rule__RequeteEcartMoyenne__Group_3__1 : rule__RequeteEcartMoyenne__Group_3__1__Impl ;
    public final void rule__RequeteEcartMoyenne__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1782:1: ( rule__RequeteEcartMoyenne__Group_3__1__Impl )
            // InternalVueTxt.g:1783:2: rule__RequeteEcartMoyenne__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group_3__1"


    // $ANTLR start "rule__RequeteEcartMoyenne__Group_3__1__Impl"
    // InternalVueTxt.g:1789:1: rule__RequeteEcartMoyenne__Group_3__1__Impl : ( ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 ) ) ;
    public final void rule__RequeteEcartMoyenne__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1793:1: ( ( ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 ) ) )
            // InternalVueTxt.g:1794:1: ( ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 ) )
            {
            // InternalVueTxt.g:1794:1: ( ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 ) )
            // InternalVueTxt.g:1795:2: ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 )
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleEcartTypeAssignment_3_1()); 
            // InternalVueTxt.g:1796:2: ( rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 )
            // InternalVueTxt.g:1796:3: rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleEcartTypeAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__Group_3__1__Impl"


    // $ANTLR start "rule__RequeteGroupe__Group__0"
    // InternalVueTxt.g:1805:1: rule__RequeteGroupe__Group__0 : rule__RequeteGroupe__Group__0__Impl rule__RequeteGroupe__Group__1 ;
    public final void rule__RequeteGroupe__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1809:1: ( rule__RequeteGroupe__Group__0__Impl rule__RequeteGroupe__Group__1 )
            // InternalVueTxt.g:1810:2: rule__RequeteGroupe__Group__0__Impl rule__RequeteGroupe__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteGroupe__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__0"


    // $ANTLR start "rule__RequeteGroupe__Group__0__Impl"
    // InternalVueTxt.g:1817:1: rule__RequeteGroupe__Group__0__Impl : ( 'groupe' ) ;
    public final void rule__RequeteGroupe__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1821:1: ( ( 'groupe' ) )
            // InternalVueTxt.g:1822:1: ( 'groupe' )
            {
            // InternalVueTxt.g:1822:1: ( 'groupe' )
            // InternalVueTxt.g:1823:2: 'groupe'
            {
             before(grammarAccess.getRequeteGroupeAccess().getGroupeKeyword_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getRequeteGroupeAccess().getGroupeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__0__Impl"


    // $ANTLR start "rule__RequeteGroupe__Group__1"
    // InternalVueTxt.g:1832:1: rule__RequeteGroupe__Group__1 : rule__RequeteGroupe__Group__1__Impl rule__RequeteGroupe__Group__2 ;
    public final void rule__RequeteGroupe__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1836:1: ( rule__RequeteGroupe__Group__1__Impl rule__RequeteGroupe__Group__2 )
            // InternalVueTxt.g:1837:2: rule__RequeteGroupe__Group__1__Impl rule__RequeteGroupe__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__RequeteGroupe__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__1"


    // $ANTLR start "rule__RequeteGroupe__Group__1__Impl"
    // InternalVueTxt.g:1844:1: rule__RequeteGroupe__Group__1__Impl : ( ( rule__RequeteGroupe__NomAssignment_1 ) ) ;
    public final void rule__RequeteGroupe__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1848:1: ( ( ( rule__RequeteGroupe__NomAssignment_1 ) ) )
            // InternalVueTxt.g:1849:1: ( ( rule__RequeteGroupe__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:1849:1: ( ( rule__RequeteGroupe__NomAssignment_1 ) )
            // InternalVueTxt.g:1850:2: ( rule__RequeteGroupe__NomAssignment_1 )
            {
             before(grammarAccess.getRequeteGroupeAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:1851:2: ( rule__RequeteGroupe__NomAssignment_1 )
            // InternalVueTxt.g:1851:3: rule__RequeteGroupe__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteGroupeAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__1__Impl"


    // $ANTLR start "rule__RequeteGroupe__Group__2"
    // InternalVueTxt.g:1859:1: rule__RequeteGroupe__Group__2 : rule__RequeteGroupe__Group__2__Impl ;
    public final void rule__RequeteGroupe__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1863:1: ( rule__RequeteGroupe__Group__2__Impl )
            // InternalVueTxt.g:1864:2: rule__RequeteGroupe__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__2"


    // $ANTLR start "rule__RequeteGroupe__Group__2__Impl"
    // InternalVueTxt.g:1870:1: rule__RequeteGroupe__Group__2__Impl : ( ( rule__RequeteGroupe__GroupeAssignment_2 ) ) ;
    public final void rule__RequeteGroupe__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1874:1: ( ( ( rule__RequeteGroupe__GroupeAssignment_2 ) ) )
            // InternalVueTxt.g:1875:1: ( ( rule__RequeteGroupe__GroupeAssignment_2 ) )
            {
            // InternalVueTxt.g:1875:1: ( ( rule__RequeteGroupe__GroupeAssignment_2 ) )
            // InternalVueTxt.g:1876:2: ( rule__RequeteGroupe__GroupeAssignment_2 )
            {
             before(grammarAccess.getRequeteGroupeAccess().getGroupeAssignment_2()); 
            // InternalVueTxt.g:1877:2: ( rule__RequeteGroupe__GroupeAssignment_2 )
            // InternalVueTxt.g:1877:3: rule__RequeteGroupe__GroupeAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RequeteGroupe__GroupeAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRequeteGroupeAccess().getGroupeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__Group__2__Impl"


    // $ANTLR start "rule__RequeteAbsence__Group__0"
    // InternalVueTxt.g:1886:1: rule__RequeteAbsence__Group__0 : rule__RequeteAbsence__Group__0__Impl rule__RequeteAbsence__Group__1 ;
    public final void rule__RequeteAbsence__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1890:1: ( rule__RequeteAbsence__Group__0__Impl rule__RequeteAbsence__Group__1 )
            // InternalVueTxt.g:1891:2: rule__RequeteAbsence__Group__0__Impl rule__RequeteAbsence__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteAbsence__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__0"


    // $ANTLR start "rule__RequeteAbsence__Group__0__Impl"
    // InternalVueTxt.g:1898:1: rule__RequeteAbsence__Group__0__Impl : ( 'absence' ) ;
    public final void rule__RequeteAbsence__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1902:1: ( ( 'absence' ) )
            // InternalVueTxt.g:1903:1: ( 'absence' )
            {
            // InternalVueTxt.g:1903:1: ( 'absence' )
            // InternalVueTxt.g:1904:2: 'absence'
            {
             before(grammarAccess.getRequeteAbsenceAccess().getAbsenceKeyword_0()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getRequeteAbsenceAccess().getAbsenceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__0__Impl"


    // $ANTLR start "rule__RequeteAbsence__Group__1"
    // InternalVueTxt.g:1913:1: rule__RequeteAbsence__Group__1 : rule__RequeteAbsence__Group__1__Impl rule__RequeteAbsence__Group__2 ;
    public final void rule__RequeteAbsence__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1917:1: ( rule__RequeteAbsence__Group__1__Impl rule__RequeteAbsence__Group__2 )
            // InternalVueTxt.g:1918:2: rule__RequeteAbsence__Group__1__Impl rule__RequeteAbsence__Group__2
            {
            pushFollow(FOLLOW_21);
            rule__RequeteAbsence__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__1"


    // $ANTLR start "rule__RequeteAbsence__Group__1__Impl"
    // InternalVueTxt.g:1925:1: rule__RequeteAbsence__Group__1__Impl : ( ( rule__RequeteAbsence__NomAssignment_1 ) ) ;
    public final void rule__RequeteAbsence__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1929:1: ( ( ( rule__RequeteAbsence__NomAssignment_1 ) ) )
            // InternalVueTxt.g:1930:1: ( ( rule__RequeteAbsence__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:1930:1: ( ( rule__RequeteAbsence__NomAssignment_1 ) )
            // InternalVueTxt.g:1931:2: ( rule__RequeteAbsence__NomAssignment_1 )
            {
             before(grammarAccess.getRequeteAbsenceAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:1932:2: ( rule__RequeteAbsence__NomAssignment_1 )
            // InternalVueTxt.g:1932:3: rule__RequeteAbsence__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteAbsenceAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__1__Impl"


    // $ANTLR start "rule__RequeteAbsence__Group__2"
    // InternalVueTxt.g:1940:1: rule__RequeteAbsence__Group__2 : rule__RequeteAbsence__Group__2__Impl ;
    public final void rule__RequeteAbsence__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1944:1: ( rule__RequeteAbsence__Group__2__Impl )
            // InternalVueTxt.g:1945:2: rule__RequeteAbsence__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__2"


    // $ANTLR start "rule__RequeteAbsence__Group__2__Impl"
    // InternalVueTxt.g:1951:1: rule__RequeteAbsence__Group__2__Impl : ( ( rule__RequeteAbsence__AbsenceAssignment_2 ) ) ;
    public final void rule__RequeteAbsence__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1955:1: ( ( ( rule__RequeteAbsence__AbsenceAssignment_2 ) ) )
            // InternalVueTxt.g:1956:1: ( ( rule__RequeteAbsence__AbsenceAssignment_2 ) )
            {
            // InternalVueTxt.g:1956:1: ( ( rule__RequeteAbsence__AbsenceAssignment_2 ) )
            // InternalVueTxt.g:1957:2: ( rule__RequeteAbsence__AbsenceAssignment_2 )
            {
             before(grammarAccess.getRequeteAbsenceAccess().getAbsenceAssignment_2()); 
            // InternalVueTxt.g:1958:2: ( rule__RequeteAbsence__AbsenceAssignment_2 )
            // InternalVueTxt.g:1958:3: rule__RequeteAbsence__AbsenceAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RequeteAbsence__AbsenceAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRequeteAbsenceAccess().getAbsenceAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__Group__2__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__0"
    // InternalVueTxt.g:1967:1: rule__RequeteComposee__Group__0 : rule__RequeteComposee__Group__0__Impl rule__RequeteComposee__Group__1 ;
    public final void rule__RequeteComposee__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1971:1: ( rule__RequeteComposee__Group__0__Impl rule__RequeteComposee__Group__1 )
            // InternalVueTxt.g:1972:2: rule__RequeteComposee__Group__0__Impl rule__RequeteComposee__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteComposee__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__0"


    // $ANTLR start "rule__RequeteComposee__Group__0__Impl"
    // InternalVueTxt.g:1979:1: rule__RequeteComposee__Group__0__Impl : ( 'composee' ) ;
    public final void rule__RequeteComposee__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1983:1: ( ( 'composee' ) )
            // InternalVueTxt.g:1984:1: ( 'composee' )
            {
            // InternalVueTxt.g:1984:1: ( 'composee' )
            // InternalVueTxt.g:1985:2: 'composee'
            {
             before(grammarAccess.getRequeteComposeeAccess().getComposeeKeyword_0()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getComposeeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__0__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__1"
    // InternalVueTxt.g:1994:1: rule__RequeteComposee__Group__1 : rule__RequeteComposee__Group__1__Impl rule__RequeteComposee__Group__2 ;
    public final void rule__RequeteComposee__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:1998:1: ( rule__RequeteComposee__Group__1__Impl rule__RequeteComposee__Group__2 )
            // InternalVueTxt.g:1999:2: rule__RequeteComposee__Group__1__Impl rule__RequeteComposee__Group__2
            {
            pushFollow(FOLLOW_22);
            rule__RequeteComposee__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__1"


    // $ANTLR start "rule__RequeteComposee__Group__1__Impl"
    // InternalVueTxt.g:2006:1: rule__RequeteComposee__Group__1__Impl : ( ( rule__RequeteComposee__NomAssignment_1 ) ) ;
    public final void rule__RequeteComposee__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2010:1: ( ( ( rule__RequeteComposee__NomAssignment_1 ) ) )
            // InternalVueTxt.g:2011:1: ( ( rule__RequeteComposee__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:2011:1: ( ( rule__RequeteComposee__NomAssignment_1 ) )
            // InternalVueTxt.g:2012:2: ( rule__RequeteComposee__NomAssignment_1 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:2013:2: ( rule__RequeteComposee__NomAssignment_1 )
            // InternalVueTxt.g:2013:3: rule__RequeteComposee__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__1__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__2"
    // InternalVueTxt.g:2021:1: rule__RequeteComposee__Group__2 : rule__RequeteComposee__Group__2__Impl rule__RequeteComposee__Group__3 ;
    public final void rule__RequeteComposee__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2025:1: ( rule__RequeteComposee__Group__2__Impl rule__RequeteComposee__Group__3 )
            // InternalVueTxt.g:2026:2: rule__RequeteComposee__Group__2__Impl rule__RequeteComposee__Group__3
            {
            pushFollow(FOLLOW_23);
            rule__RequeteComposee__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__2"


    // $ANTLR start "rule__RequeteComposee__Group__2__Impl"
    // InternalVueTxt.g:2033:1: rule__RequeteComposee__Group__2__Impl : ( ( rule__RequeteComposee__OperateurAssignment_2 ) ) ;
    public final void rule__RequeteComposee__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2037:1: ( ( ( rule__RequeteComposee__OperateurAssignment_2 ) ) )
            // InternalVueTxt.g:2038:1: ( ( rule__RequeteComposee__OperateurAssignment_2 ) )
            {
            // InternalVueTxt.g:2038:1: ( ( rule__RequeteComposee__OperateurAssignment_2 ) )
            // InternalVueTxt.g:2039:2: ( rule__RequeteComposee__OperateurAssignment_2 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperateurAssignment_2()); 
            // InternalVueTxt.g:2040:2: ( rule__RequeteComposee__OperateurAssignment_2 )
            // InternalVueTxt.g:2040:3: rule__RequeteComposee__OperateurAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__OperateurAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getOperateurAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__2__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__3"
    // InternalVueTxt.g:2048:1: rule__RequeteComposee__Group__3 : rule__RequeteComposee__Group__3__Impl rule__RequeteComposee__Group__4 ;
    public final void rule__RequeteComposee__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2052:1: ( rule__RequeteComposee__Group__3__Impl rule__RequeteComposee__Group__4 )
            // InternalVueTxt.g:2053:2: rule__RequeteComposee__Group__3__Impl rule__RequeteComposee__Group__4
            {
            pushFollow(FOLLOW_16);
            rule__RequeteComposee__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__3"


    // $ANTLR start "rule__RequeteComposee__Group__3__Impl"
    // InternalVueTxt.g:2060:1: rule__RequeteComposee__Group__3__Impl : ( '(' ) ;
    public final void rule__RequeteComposee__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2064:1: ( ( '(' ) )
            // InternalVueTxt.g:2065:1: ( '(' )
            {
            // InternalVueTxt.g:2065:1: ( '(' )
            // InternalVueTxt.g:2066:2: '('
            {
             before(grammarAccess.getRequeteComposeeAccess().getLeftParenthesisKeyword_3()); 
            match(input,51,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getLeftParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__3__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__4"
    // InternalVueTxt.g:2075:1: rule__RequeteComposee__Group__4 : rule__RequeteComposee__Group__4__Impl rule__RequeteComposee__Group__5 ;
    public final void rule__RequeteComposee__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2079:1: ( rule__RequeteComposee__Group__4__Impl rule__RequeteComposee__Group__5 )
            // InternalVueTxt.g:2080:2: rule__RequeteComposee__Group__4__Impl rule__RequeteComposee__Group__5
            {
            pushFollow(FOLLOW_24);
            rule__RequeteComposee__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__4"


    // $ANTLR start "rule__RequeteComposee__Group__4__Impl"
    // InternalVueTxt.g:2087:1: rule__RequeteComposee__Group__4__Impl : ( ( rule__RequeteComposee__OperandesAssignment_4 ) ) ;
    public final void rule__RequeteComposee__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2091:1: ( ( ( rule__RequeteComposee__OperandesAssignment_4 ) ) )
            // InternalVueTxt.g:2092:1: ( ( rule__RequeteComposee__OperandesAssignment_4 ) )
            {
            // InternalVueTxt.g:2092:1: ( ( rule__RequeteComposee__OperandesAssignment_4 ) )
            // InternalVueTxt.g:2093:2: ( rule__RequeteComposee__OperandesAssignment_4 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesAssignment_4()); 
            // InternalVueTxt.g:2094:2: ( rule__RequeteComposee__OperandesAssignment_4 )
            // InternalVueTxt.g:2094:3: rule__RequeteComposee__OperandesAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__OperandesAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getOperandesAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__4__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__5"
    // InternalVueTxt.g:2102:1: rule__RequeteComposee__Group__5 : rule__RequeteComposee__Group__5__Impl rule__RequeteComposee__Group__6 ;
    public final void rule__RequeteComposee__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2106:1: ( rule__RequeteComposee__Group__5__Impl rule__RequeteComposee__Group__6 )
            // InternalVueTxt.g:2107:2: rule__RequeteComposee__Group__5__Impl rule__RequeteComposee__Group__6
            {
            pushFollow(FOLLOW_25);
            rule__RequeteComposee__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__5"


    // $ANTLR start "rule__RequeteComposee__Group__5__Impl"
    // InternalVueTxt.g:2114:1: rule__RequeteComposee__Group__5__Impl : ( ( ( rule__RequeteComposee__Group_5__0 ) ) ( ( rule__RequeteComposee__Group_5__0 )* ) ) ;
    public final void rule__RequeteComposee__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2118:1: ( ( ( ( rule__RequeteComposee__Group_5__0 ) ) ( ( rule__RequeteComposee__Group_5__0 )* ) ) )
            // InternalVueTxt.g:2119:1: ( ( ( rule__RequeteComposee__Group_5__0 ) ) ( ( rule__RequeteComposee__Group_5__0 )* ) )
            {
            // InternalVueTxt.g:2119:1: ( ( ( rule__RequeteComposee__Group_5__0 ) ) ( ( rule__RequeteComposee__Group_5__0 )* ) )
            // InternalVueTxt.g:2120:2: ( ( rule__RequeteComposee__Group_5__0 ) ) ( ( rule__RequeteComposee__Group_5__0 )* )
            {
            // InternalVueTxt.g:2120:2: ( ( rule__RequeteComposee__Group_5__0 ) )
            // InternalVueTxt.g:2121:3: ( rule__RequeteComposee__Group_5__0 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getGroup_5()); 
            // InternalVueTxt.g:2122:3: ( rule__RequeteComposee__Group_5__0 )
            // InternalVueTxt.g:2122:4: rule__RequeteComposee__Group_5__0
            {
            pushFollow(FOLLOW_26);
            rule__RequeteComposee__Group_5__0();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getGroup_5()); 

            }

            // InternalVueTxt.g:2125:2: ( ( rule__RequeteComposee__Group_5__0 )* )
            // InternalVueTxt.g:2126:3: ( rule__RequeteComposee__Group_5__0 )*
            {
             before(grammarAccess.getRequeteComposeeAccess().getGroup_5()); 
            // InternalVueTxt.g:2127:3: ( rule__RequeteComposee__Group_5__0 )*
            loop20:
            do {
                int alt20=2;
                int LA20_0 = input.LA(1);

                if ( (LA20_0==53) ) {
                    alt20=1;
                }


                switch (alt20) {
            	case 1 :
            	    // InternalVueTxt.g:2127:4: rule__RequeteComposee__Group_5__0
            	    {
            	    pushFollow(FOLLOW_26);
            	    rule__RequeteComposee__Group_5__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop20;
                }
            } while (true);

             after(grammarAccess.getRequeteComposeeAccess().getGroup_5()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__5__Impl"


    // $ANTLR start "rule__RequeteComposee__Group__6"
    // InternalVueTxt.g:2136:1: rule__RequeteComposee__Group__6 : rule__RequeteComposee__Group__6__Impl ;
    public final void rule__RequeteComposee__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2140:1: ( rule__RequeteComposee__Group__6__Impl )
            // InternalVueTxt.g:2141:2: rule__RequeteComposee__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__6"


    // $ANTLR start "rule__RequeteComposee__Group__6__Impl"
    // InternalVueTxt.g:2147:1: rule__RequeteComposee__Group__6__Impl : ( ')' ) ;
    public final void rule__RequeteComposee__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2151:1: ( ( ')' ) )
            // InternalVueTxt.g:2152:1: ( ')' )
            {
            // InternalVueTxt.g:2152:1: ( ')' )
            // InternalVueTxt.g:2153:2: ')'
            {
             before(grammarAccess.getRequeteComposeeAccess().getRightParenthesisKeyword_6()); 
            match(input,52,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getRightParenthesisKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group__6__Impl"


    // $ANTLR start "rule__RequeteComposee__Group_5__0"
    // InternalVueTxt.g:2163:1: rule__RequeteComposee__Group_5__0 : rule__RequeteComposee__Group_5__0__Impl rule__RequeteComposee__Group_5__1 ;
    public final void rule__RequeteComposee__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2167:1: ( rule__RequeteComposee__Group_5__0__Impl rule__RequeteComposee__Group_5__1 )
            // InternalVueTxt.g:2168:2: rule__RequeteComposee__Group_5__0__Impl rule__RequeteComposee__Group_5__1
            {
            pushFollow(FOLLOW_16);
            rule__RequeteComposee__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group_5__0"


    // $ANTLR start "rule__RequeteComposee__Group_5__0__Impl"
    // InternalVueTxt.g:2175:1: rule__RequeteComposee__Group_5__0__Impl : ( ',' ) ;
    public final void rule__RequeteComposee__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2179:1: ( ( ',' ) )
            // InternalVueTxt.g:2180:1: ( ',' )
            {
            // InternalVueTxt.g:2180:1: ( ',' )
            // InternalVueTxt.g:2181:2: ','
            {
             before(grammarAccess.getRequeteComposeeAccess().getCommaKeyword_5_0()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getCommaKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group_5__0__Impl"


    // $ANTLR start "rule__RequeteComposee__Group_5__1"
    // InternalVueTxt.g:2190:1: rule__RequeteComposee__Group_5__1 : rule__RequeteComposee__Group_5__1__Impl ;
    public final void rule__RequeteComposee__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2194:1: ( rule__RequeteComposee__Group_5__1__Impl )
            // InternalVueTxt.g:2195:2: rule__RequeteComposee__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group_5__1"


    // $ANTLR start "rule__RequeteComposee__Group_5__1__Impl"
    // InternalVueTxt.g:2201:1: rule__RequeteComposee__Group_5__1__Impl : ( ( rule__RequeteComposee__OperandesAssignment_5_1 ) ) ;
    public final void rule__RequeteComposee__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2205:1: ( ( ( rule__RequeteComposee__OperandesAssignment_5_1 ) ) )
            // InternalVueTxt.g:2206:1: ( ( rule__RequeteComposee__OperandesAssignment_5_1 ) )
            {
            // InternalVueTxt.g:2206:1: ( ( rule__RequeteComposee__OperandesAssignment_5_1 ) )
            // InternalVueTxt.g:2207:2: ( rule__RequeteComposee__OperandesAssignment_5_1 )
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesAssignment_5_1()); 
            // InternalVueTxt.g:2208:2: ( rule__RequeteComposee__OperandesAssignment_5_1 )
            // InternalVueTxt.g:2208:3: rule__RequeteComposee__OperandesAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__RequeteComposee__OperandesAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getRequeteComposeeAccess().getOperandesAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__Group_5__1__Impl"


    // $ANTLR start "rule__MiseEnEvidence__Group__0"
    // InternalVueTxt.g:2217:1: rule__MiseEnEvidence__Group__0 : rule__MiseEnEvidence__Group__0__Impl rule__MiseEnEvidence__Group__1 ;
    public final void rule__MiseEnEvidence__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2221:1: ( rule__MiseEnEvidence__Group__0__Impl rule__MiseEnEvidence__Group__1 )
            // InternalVueTxt.g:2222:2: rule__MiseEnEvidence__Group__0__Impl rule__MiseEnEvidence__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__MiseEnEvidence__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__0"


    // $ANTLR start "rule__MiseEnEvidence__Group__0__Impl"
    // InternalVueTxt.g:2229:1: rule__MiseEnEvidence__Group__0__Impl : ( 'colorer' ) ;
    public final void rule__MiseEnEvidence__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2233:1: ( ( 'colorer' ) )
            // InternalVueTxt.g:2234:1: ( 'colorer' )
            {
            // InternalVueTxt.g:2234:1: ( 'colorer' )
            // InternalVueTxt.g:2235:2: 'colorer'
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getColorerKeyword_0()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getMiseEnEvidenceAccess().getColorerKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__0__Impl"


    // $ANTLR start "rule__MiseEnEvidence__Group__1"
    // InternalVueTxt.g:2244:1: rule__MiseEnEvidence__Group__1 : rule__MiseEnEvidence__Group__1__Impl rule__MiseEnEvidence__Group__2 ;
    public final void rule__MiseEnEvidence__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2248:1: ( rule__MiseEnEvidence__Group__1__Impl rule__MiseEnEvidence__Group__2 )
            // InternalVueTxt.g:2249:2: rule__MiseEnEvidence__Group__1__Impl rule__MiseEnEvidence__Group__2
            {
            pushFollow(FOLLOW_27);
            rule__MiseEnEvidence__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__1"


    // $ANTLR start "rule__MiseEnEvidence__Group__1__Impl"
    // InternalVueTxt.g:2256:1: rule__MiseEnEvidence__Group__1__Impl : ( ( rule__MiseEnEvidence__RequeteAssignment_1 ) ) ;
    public final void rule__MiseEnEvidence__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2260:1: ( ( ( rule__MiseEnEvidence__RequeteAssignment_1 ) ) )
            // InternalVueTxt.g:2261:1: ( ( rule__MiseEnEvidence__RequeteAssignment_1 ) )
            {
            // InternalVueTxt.g:2261:1: ( ( rule__MiseEnEvidence__RequeteAssignment_1 ) )
            // InternalVueTxt.g:2262:2: ( rule__MiseEnEvidence__RequeteAssignment_1 )
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getRequeteAssignment_1()); 
            // InternalVueTxt.g:2263:2: ( rule__MiseEnEvidence__RequeteAssignment_1 )
            // InternalVueTxt.g:2263:3: rule__MiseEnEvidence__RequeteAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__RequeteAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getMiseEnEvidenceAccess().getRequeteAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__1__Impl"


    // $ANTLR start "rule__MiseEnEvidence__Group__2"
    // InternalVueTxt.g:2271:1: rule__MiseEnEvidence__Group__2 : rule__MiseEnEvidence__Group__2__Impl rule__MiseEnEvidence__Group__3 ;
    public final void rule__MiseEnEvidence__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2275:1: ( rule__MiseEnEvidence__Group__2__Impl rule__MiseEnEvidence__Group__3 )
            // InternalVueTxt.g:2276:2: rule__MiseEnEvidence__Group__2__Impl rule__MiseEnEvidence__Group__3
            {
            pushFollow(FOLLOW_28);
            rule__MiseEnEvidence__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__2"


    // $ANTLR start "rule__MiseEnEvidence__Group__2__Impl"
    // InternalVueTxt.g:2283:1: rule__MiseEnEvidence__Group__2__Impl : ( 'en' ) ;
    public final void rule__MiseEnEvidence__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2287:1: ( ( 'en' ) )
            // InternalVueTxt.g:2288:1: ( 'en' )
            {
            // InternalVueTxt.g:2288:1: ( 'en' )
            // InternalVueTxt.g:2289:2: 'en'
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getEnKeyword_2()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getMiseEnEvidenceAccess().getEnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__2__Impl"


    // $ANTLR start "rule__MiseEnEvidence__Group__3"
    // InternalVueTxt.g:2298:1: rule__MiseEnEvidence__Group__3 : rule__MiseEnEvidence__Group__3__Impl ;
    public final void rule__MiseEnEvidence__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2302:1: ( rule__MiseEnEvidence__Group__3__Impl )
            // InternalVueTxt.g:2303:2: rule__MiseEnEvidence__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__3"


    // $ANTLR start "rule__MiseEnEvidence__Group__3__Impl"
    // InternalVueTxt.g:2309:1: rule__MiseEnEvidence__Group__3__Impl : ( ( rule__MiseEnEvidence__CouleurAssignment_3 ) ) ;
    public final void rule__MiseEnEvidence__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2313:1: ( ( ( rule__MiseEnEvidence__CouleurAssignment_3 ) ) )
            // InternalVueTxt.g:2314:1: ( ( rule__MiseEnEvidence__CouleurAssignment_3 ) )
            {
            // InternalVueTxt.g:2314:1: ( ( rule__MiseEnEvidence__CouleurAssignment_3 ) )
            // InternalVueTxt.g:2315:2: ( rule__MiseEnEvidence__CouleurAssignment_3 )
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getCouleurAssignment_3()); 
            // InternalVueTxt.g:2316:2: ( rule__MiseEnEvidence__CouleurAssignment_3 )
            // InternalVueTxt.g:2316:3: rule__MiseEnEvidence__CouleurAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__MiseEnEvidence__CouleurAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getMiseEnEvidenceAccess().getCouleurAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__Group__3__Impl"


    // $ANTLR start "rule__Histogramme__Group__0"
    // InternalVueTxt.g:2325:1: rule__Histogramme__Group__0 : rule__Histogramme__Group__0__Impl rule__Histogramme__Group__1 ;
    public final void rule__Histogramme__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2329:1: ( rule__Histogramme__Group__0__Impl rule__Histogramme__Group__1 )
            // InternalVueTxt.g:2330:2: rule__Histogramme__Group__0__Impl rule__Histogramme__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__Histogramme__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__0"


    // $ANTLR start "rule__Histogramme__Group__0__Impl"
    // InternalVueTxt.g:2337:1: rule__Histogramme__Group__0__Impl : ( 'histogramme' ) ;
    public final void rule__Histogramme__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2341:1: ( ( 'histogramme' ) )
            // InternalVueTxt.g:2342:1: ( 'histogramme' )
            {
            // InternalVueTxt.g:2342:1: ( 'histogramme' )
            // InternalVueTxt.g:2343:2: 'histogramme'
            {
             before(grammarAccess.getHistogrammeAccess().getHistogrammeKeyword_0()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getHistogrammeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__0__Impl"


    // $ANTLR start "rule__Histogramme__Group__1"
    // InternalVueTxt.g:2352:1: rule__Histogramme__Group__1 : rule__Histogramme__Group__1__Impl rule__Histogramme__Group__2 ;
    public final void rule__Histogramme__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2356:1: ( rule__Histogramme__Group__1__Impl rule__Histogramme__Group__2 )
            // InternalVueTxt.g:2357:2: rule__Histogramme__Group__1__Impl rule__Histogramme__Group__2
            {
            pushFollow(FOLLOW_29);
            rule__Histogramme__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__1"


    // $ANTLR start "rule__Histogramme__Group__1__Impl"
    // InternalVueTxt.g:2364:1: rule__Histogramme__Group__1__Impl : ( ( rule__Histogramme__TitreAssignment_1 ) ) ;
    public final void rule__Histogramme__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2368:1: ( ( ( rule__Histogramme__TitreAssignment_1 ) ) )
            // InternalVueTxt.g:2369:1: ( ( rule__Histogramme__TitreAssignment_1 ) )
            {
            // InternalVueTxt.g:2369:1: ( ( rule__Histogramme__TitreAssignment_1 ) )
            // InternalVueTxt.g:2370:2: ( rule__Histogramme__TitreAssignment_1 )
            {
             before(grammarAccess.getHistogrammeAccess().getTitreAssignment_1()); 
            // InternalVueTxt.g:2371:2: ( rule__Histogramme__TitreAssignment_1 )
            // InternalVueTxt.g:2371:3: rule__Histogramme__TitreAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__TitreAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getTitreAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__1__Impl"


    // $ANTLR start "rule__Histogramme__Group__2"
    // InternalVueTxt.g:2379:1: rule__Histogramme__Group__2 : rule__Histogramme__Group__2__Impl rule__Histogramme__Group__3 ;
    public final void rule__Histogramme__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2383:1: ( rule__Histogramme__Group__2__Impl rule__Histogramme__Group__3 )
            // InternalVueTxt.g:2384:2: rule__Histogramme__Group__2__Impl rule__Histogramme__Group__3
            {
            pushFollow(FOLLOW_17);
            rule__Histogramme__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__2"


    // $ANTLR start "rule__Histogramme__Group__2__Impl"
    // InternalVueTxt.g:2391:1: rule__Histogramme__Group__2__Impl : ( 'source' ) ;
    public final void rule__Histogramme__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2395:1: ( ( 'source' ) )
            // InternalVueTxt.g:2396:1: ( 'source' )
            {
            // InternalVueTxt.g:2396:1: ( 'source' )
            // InternalVueTxt.g:2397:2: 'source'
            {
             before(grammarAccess.getHistogrammeAccess().getSourceKeyword_2()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getSourceKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__2__Impl"


    // $ANTLR start "rule__Histogramme__Group__3"
    // InternalVueTxt.g:2406:1: rule__Histogramme__Group__3 : rule__Histogramme__Group__3__Impl rule__Histogramme__Group__4 ;
    public final void rule__Histogramme__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2410:1: ( rule__Histogramme__Group__3__Impl rule__Histogramme__Group__4 )
            // InternalVueTxt.g:2411:2: rule__Histogramme__Group__3__Impl rule__Histogramme__Group__4
            {
            pushFollow(FOLLOW_30);
            rule__Histogramme__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__3"


    // $ANTLR start "rule__Histogramme__Group__3__Impl"
    // InternalVueTxt.g:2418:1: rule__Histogramme__Group__3__Impl : ( ( rule__Histogramme__SourceAssignment_3 ) ) ;
    public final void rule__Histogramme__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2422:1: ( ( ( rule__Histogramme__SourceAssignment_3 ) ) )
            // InternalVueTxt.g:2423:1: ( ( rule__Histogramme__SourceAssignment_3 ) )
            {
            // InternalVueTxt.g:2423:1: ( ( rule__Histogramme__SourceAssignment_3 ) )
            // InternalVueTxt.g:2424:2: ( rule__Histogramme__SourceAssignment_3 )
            {
             before(grammarAccess.getHistogrammeAccess().getSourceAssignment_3()); 
            // InternalVueTxt.g:2425:2: ( rule__Histogramme__SourceAssignment_3 )
            // InternalVueTxt.g:2425:3: rule__Histogramme__SourceAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__SourceAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getSourceAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__3__Impl"


    // $ANTLR start "rule__Histogramme__Group__4"
    // InternalVueTxt.g:2433:1: rule__Histogramme__Group__4 : rule__Histogramme__Group__4__Impl rule__Histogramme__Group__5 ;
    public final void rule__Histogramme__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2437:1: ( rule__Histogramme__Group__4__Impl rule__Histogramme__Group__5 )
            // InternalVueTxt.g:2438:2: rule__Histogramme__Group__4__Impl rule__Histogramme__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__Histogramme__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__4"


    // $ANTLR start "rule__Histogramme__Group__4__Impl"
    // InternalVueTxt.g:2445:1: rule__Histogramme__Group__4__Impl : ( 'fichier' ) ;
    public final void rule__Histogramme__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2449:1: ( ( 'fichier' ) )
            // InternalVueTxt.g:2450:1: ( 'fichier' )
            {
            // InternalVueTxt.g:2450:1: ( 'fichier' )
            // InternalVueTxt.g:2451:2: 'fichier'
            {
             before(grammarAccess.getHistogrammeAccess().getFichierKeyword_4()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getFichierKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__4__Impl"


    // $ANTLR start "rule__Histogramme__Group__5"
    // InternalVueTxt.g:2460:1: rule__Histogramme__Group__5 : rule__Histogramme__Group__5__Impl rule__Histogramme__Group__6 ;
    public final void rule__Histogramme__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2464:1: ( rule__Histogramme__Group__5__Impl rule__Histogramme__Group__6 )
            // InternalVueTxt.g:2465:2: rule__Histogramme__Group__5__Impl rule__Histogramme__Group__6
            {
            pushFollow(FOLLOW_31);
            rule__Histogramme__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__5"


    // $ANTLR start "rule__Histogramme__Group__5__Impl"
    // InternalVueTxt.g:2472:1: rule__Histogramme__Group__5__Impl : ( ( rule__Histogramme__FichierSortieAssignment_5 ) ) ;
    public final void rule__Histogramme__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2476:1: ( ( ( rule__Histogramme__FichierSortieAssignment_5 ) ) )
            // InternalVueTxt.g:2477:1: ( ( rule__Histogramme__FichierSortieAssignment_5 ) )
            {
            // InternalVueTxt.g:2477:1: ( ( rule__Histogramme__FichierSortieAssignment_5 ) )
            // InternalVueTxt.g:2478:2: ( rule__Histogramme__FichierSortieAssignment_5 )
            {
             before(grammarAccess.getHistogrammeAccess().getFichierSortieAssignment_5()); 
            // InternalVueTxt.g:2479:2: ( rule__Histogramme__FichierSortieAssignment_5 )
            // InternalVueTxt.g:2479:3: rule__Histogramme__FichierSortieAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__FichierSortieAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getFichierSortieAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__5__Impl"


    // $ANTLR start "rule__Histogramme__Group__6"
    // InternalVueTxt.g:2487:1: rule__Histogramme__Group__6 : rule__Histogramme__Group__6__Impl rule__Histogramme__Group__7 ;
    public final void rule__Histogramme__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2491:1: ( rule__Histogramme__Group__6__Impl rule__Histogramme__Group__7 )
            // InternalVueTxt.g:2492:2: rule__Histogramme__Group__6__Impl rule__Histogramme__Group__7
            {
            pushFollow(FOLLOW_31);
            rule__Histogramme__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__6"


    // $ANTLR start "rule__Histogramme__Group__6__Impl"
    // InternalVueTxt.g:2499:1: rule__Histogramme__Group__6__Impl : ( ( rule__Histogramme__Group_6__0 )? ) ;
    public final void rule__Histogramme__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2503:1: ( ( ( rule__Histogramme__Group_6__0 )? ) )
            // InternalVueTxt.g:2504:1: ( ( rule__Histogramme__Group_6__0 )? )
            {
            // InternalVueTxt.g:2504:1: ( ( rule__Histogramme__Group_6__0 )? )
            // InternalVueTxt.g:2505:2: ( rule__Histogramme__Group_6__0 )?
            {
             before(grammarAccess.getHistogrammeAccess().getGroup_6()); 
            // InternalVueTxt.g:2506:2: ( rule__Histogramme__Group_6__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==60) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalVueTxt.g:2506:3: rule__Histogramme__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Histogramme__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getHistogrammeAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__6__Impl"


    // $ANTLR start "rule__Histogramme__Group__7"
    // InternalVueTxt.g:2514:1: rule__Histogramme__Group__7 : rule__Histogramme__Group__7__Impl rule__Histogramme__Group__8 ;
    public final void rule__Histogramme__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2518:1: ( rule__Histogramme__Group__7__Impl rule__Histogramme__Group__8 )
            // InternalVueTxt.g:2519:2: rule__Histogramme__Group__7__Impl rule__Histogramme__Group__8
            {
            pushFollow(FOLLOW_19);
            rule__Histogramme__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__7"


    // $ANTLR start "rule__Histogramme__Group__7__Impl"
    // InternalVueTxt.g:2526:1: rule__Histogramme__Group__7__Impl : ( 'largeur' ) ;
    public final void rule__Histogramme__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2530:1: ( ( 'largeur' ) )
            // InternalVueTxt.g:2531:1: ( 'largeur' )
            {
            // InternalVueTxt.g:2531:1: ( 'largeur' )
            // InternalVueTxt.g:2532:2: 'largeur'
            {
             before(grammarAccess.getHistogrammeAccess().getLargeurKeyword_7()); 
            match(input,59,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getLargeurKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__7__Impl"


    // $ANTLR start "rule__Histogramme__Group__8"
    // InternalVueTxt.g:2541:1: rule__Histogramme__Group__8 : rule__Histogramme__Group__8__Impl rule__Histogramme__Group__9 ;
    public final void rule__Histogramme__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2545:1: ( rule__Histogramme__Group__8__Impl rule__Histogramme__Group__9 )
            // InternalVueTxt.g:2546:2: rule__Histogramme__Group__8__Impl rule__Histogramme__Group__9
            {
            pushFollow(FOLLOW_32);
            rule__Histogramme__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__8"


    // $ANTLR start "rule__Histogramme__Group__8__Impl"
    // InternalVueTxt.g:2553:1: rule__Histogramme__Group__8__Impl : ( ( rule__Histogramme__LargeurIntervalleAssignment_8 ) ) ;
    public final void rule__Histogramme__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2557:1: ( ( ( rule__Histogramme__LargeurIntervalleAssignment_8 ) ) )
            // InternalVueTxt.g:2558:1: ( ( rule__Histogramme__LargeurIntervalleAssignment_8 ) )
            {
            // InternalVueTxt.g:2558:1: ( ( rule__Histogramme__LargeurIntervalleAssignment_8 ) )
            // InternalVueTxt.g:2559:2: ( rule__Histogramme__LargeurIntervalleAssignment_8 )
            {
             before(grammarAccess.getHistogrammeAccess().getLargeurIntervalleAssignment_8()); 
            // InternalVueTxt.g:2560:2: ( rule__Histogramme__LargeurIntervalleAssignment_8 )
            // InternalVueTxt.g:2560:3: rule__Histogramme__LargeurIntervalleAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__LargeurIntervalleAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getLargeurIntervalleAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__8__Impl"


    // $ANTLR start "rule__Histogramme__Group__9"
    // InternalVueTxt.g:2568:1: rule__Histogramme__Group__9 : rule__Histogramme__Group__9__Impl ;
    public final void rule__Histogramme__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2572:1: ( rule__Histogramme__Group__9__Impl )
            // InternalVueTxt.g:2573:2: rule__Histogramme__Group__9__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__Group__9__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__9"


    // $ANTLR start "rule__Histogramme__Group__9__Impl"
    // InternalVueTxt.g:2579:1: rule__Histogramme__Group__9__Impl : ( ( rule__Histogramme__Group_9__0 )? ) ;
    public final void rule__Histogramme__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2583:1: ( ( ( rule__Histogramme__Group_9__0 )? ) )
            // InternalVueTxt.g:2584:1: ( ( rule__Histogramme__Group_9__0 )? )
            {
            // InternalVueTxt.g:2584:1: ( ( rule__Histogramme__Group_9__0 )? )
            // InternalVueTxt.g:2585:2: ( rule__Histogramme__Group_9__0 )?
            {
             before(grammarAccess.getHistogrammeAccess().getGroup_9()); 
            // InternalVueTxt.g:2586:2: ( rule__Histogramme__Group_9__0 )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==61) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalVueTxt.g:2586:3: rule__Histogramme__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Histogramme__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getHistogrammeAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group__9__Impl"


    // $ANTLR start "rule__Histogramme__Group_6__0"
    // InternalVueTxt.g:2595:1: rule__Histogramme__Group_6__0 : rule__Histogramme__Group_6__0__Impl rule__Histogramme__Group_6__1 ;
    public final void rule__Histogramme__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2599:1: ( rule__Histogramme__Group_6__0__Impl rule__Histogramme__Group_6__1 )
            // InternalVueTxt.g:2600:2: rule__Histogramme__Group_6__0__Impl rule__Histogramme__Group_6__1
            {
            pushFollow(FOLLOW_16);
            rule__Histogramme__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_6__0"


    // $ANTLR start "rule__Histogramme__Group_6__0__Impl"
    // InternalVueTxt.g:2607:1: rule__Histogramme__Group_6__0__Impl : ( 'filtre' ) ;
    public final void rule__Histogramme__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2611:1: ( ( 'filtre' ) )
            // InternalVueTxt.g:2612:1: ( 'filtre' )
            {
            // InternalVueTxt.g:2612:1: ( 'filtre' )
            // InternalVueTxt.g:2613:2: 'filtre'
            {
             before(grammarAccess.getHistogrammeAccess().getFiltreKeyword_6_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getFiltreKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_6__0__Impl"


    // $ANTLR start "rule__Histogramme__Group_6__1"
    // InternalVueTxt.g:2622:1: rule__Histogramme__Group_6__1 : rule__Histogramme__Group_6__1__Impl ;
    public final void rule__Histogramme__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2626:1: ( rule__Histogramme__Group_6__1__Impl )
            // InternalVueTxt.g:2627:2: rule__Histogramme__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_6__1"


    // $ANTLR start "rule__Histogramme__Group_6__1__Impl"
    // InternalVueTxt.g:2633:1: rule__Histogramme__Group_6__1__Impl : ( ( rule__Histogramme__FiltreAssignment_6_1 ) ) ;
    public final void rule__Histogramme__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2637:1: ( ( ( rule__Histogramme__FiltreAssignment_6_1 ) ) )
            // InternalVueTxt.g:2638:1: ( ( rule__Histogramme__FiltreAssignment_6_1 ) )
            {
            // InternalVueTxt.g:2638:1: ( ( rule__Histogramme__FiltreAssignment_6_1 ) )
            // InternalVueTxt.g:2639:2: ( rule__Histogramme__FiltreAssignment_6_1 )
            {
             before(grammarAccess.getHistogrammeAccess().getFiltreAssignment_6_1()); 
            // InternalVueTxt.g:2640:2: ( rule__Histogramme__FiltreAssignment_6_1 )
            // InternalVueTxt.g:2640:3: rule__Histogramme__FiltreAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__FiltreAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getFiltreAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_6__1__Impl"


    // $ANTLR start "rule__Histogramme__Group_9__0"
    // InternalVueTxt.g:2649:1: rule__Histogramme__Group_9__0 : rule__Histogramme__Group_9__0__Impl rule__Histogramme__Group_9__1 ;
    public final void rule__Histogramme__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2653:1: ( rule__Histogramme__Group_9__0__Impl rule__Histogramme__Group_9__1 )
            // InternalVueTxt.g:2654:2: rule__Histogramme__Group_9__0__Impl rule__Histogramme__Group_9__1
            {
            pushFollow(FOLLOW_5);
            rule__Histogramme__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Histogramme__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_9__0"


    // $ANTLR start "rule__Histogramme__Group_9__0__Impl"
    // InternalVueTxt.g:2661:1: rule__Histogramme__Group_9__0__Impl : ( 'decoupage' ) ;
    public final void rule__Histogramme__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2665:1: ( ( 'decoupage' ) )
            // InternalVueTxt.g:2666:1: ( 'decoupage' )
            {
            // InternalVueTxt.g:2666:1: ( 'decoupage' )
            // InternalVueTxt.g:2667:2: 'decoupage'
            {
             before(grammarAccess.getHistogrammeAccess().getDecoupageKeyword_9_0()); 
            match(input,61,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getDecoupageKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_9__0__Impl"


    // $ANTLR start "rule__Histogramme__Group_9__1"
    // InternalVueTxt.g:2676:1: rule__Histogramme__Group_9__1 : rule__Histogramme__Group_9__1__Impl ;
    public final void rule__Histogramme__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2680:1: ( rule__Histogramme__Group_9__1__Impl )
            // InternalVueTxt.g:2681:2: rule__Histogramme__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_9__1"


    // $ANTLR start "rule__Histogramme__Group_9__1__Impl"
    // InternalVueTxt.g:2687:1: rule__Histogramme__Group_9__1__Impl : ( ( rule__Histogramme__CategorieDecoupageAssignment_9_1 ) ) ;
    public final void rule__Histogramme__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2691:1: ( ( ( rule__Histogramme__CategorieDecoupageAssignment_9_1 ) ) )
            // InternalVueTxt.g:2692:1: ( ( rule__Histogramme__CategorieDecoupageAssignment_9_1 ) )
            {
            // InternalVueTxt.g:2692:1: ( ( rule__Histogramme__CategorieDecoupageAssignment_9_1 ) )
            // InternalVueTxt.g:2693:2: ( rule__Histogramme__CategorieDecoupageAssignment_9_1 )
            {
             before(grammarAccess.getHistogrammeAccess().getCategorieDecoupageAssignment_9_1()); 
            // InternalVueTxt.g:2694:2: ( rule__Histogramme__CategorieDecoupageAssignment_9_1 )
            // InternalVueTxt.g:2694:3: rule__Histogramme__CategorieDecoupageAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__Histogramme__CategorieDecoupageAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getHistogrammeAccess().getCategorieDecoupageAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__Group_9__1__Impl"


    // $ANTLR start "rule__Secteurs__Group__0"
    // InternalVueTxt.g:2703:1: rule__Secteurs__Group__0 : rule__Secteurs__Group__0__Impl rule__Secteurs__Group__1 ;
    public final void rule__Secteurs__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2707:1: ( rule__Secteurs__Group__0__Impl rule__Secteurs__Group__1 )
            // InternalVueTxt.g:2708:2: rule__Secteurs__Group__0__Impl rule__Secteurs__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__Secteurs__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__0"


    // $ANTLR start "rule__Secteurs__Group__0__Impl"
    // InternalVueTxt.g:2715:1: rule__Secteurs__Group__0__Impl : ( 'secteurs' ) ;
    public final void rule__Secteurs__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2719:1: ( ( 'secteurs' ) )
            // InternalVueTxt.g:2720:1: ( 'secteurs' )
            {
            // InternalVueTxt.g:2720:1: ( 'secteurs' )
            // InternalVueTxt.g:2721:2: 'secteurs'
            {
             before(grammarAccess.getSecteursAccess().getSecteursKeyword_0()); 
            match(input,62,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getSecteursKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__0__Impl"


    // $ANTLR start "rule__Secteurs__Group__1"
    // InternalVueTxt.g:2730:1: rule__Secteurs__Group__1 : rule__Secteurs__Group__1__Impl rule__Secteurs__Group__2 ;
    public final void rule__Secteurs__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2734:1: ( rule__Secteurs__Group__1__Impl rule__Secteurs__Group__2 )
            // InternalVueTxt.g:2735:2: rule__Secteurs__Group__1__Impl rule__Secteurs__Group__2
            {
            pushFollow(FOLLOW_29);
            rule__Secteurs__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__1"


    // $ANTLR start "rule__Secteurs__Group__1__Impl"
    // InternalVueTxt.g:2742:1: rule__Secteurs__Group__1__Impl : ( ( rule__Secteurs__TitreAssignment_1 ) ) ;
    public final void rule__Secteurs__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2746:1: ( ( ( rule__Secteurs__TitreAssignment_1 ) ) )
            // InternalVueTxt.g:2747:1: ( ( rule__Secteurs__TitreAssignment_1 ) )
            {
            // InternalVueTxt.g:2747:1: ( ( rule__Secteurs__TitreAssignment_1 ) )
            // InternalVueTxt.g:2748:2: ( rule__Secteurs__TitreAssignment_1 )
            {
             before(grammarAccess.getSecteursAccess().getTitreAssignment_1()); 
            // InternalVueTxt.g:2749:2: ( rule__Secteurs__TitreAssignment_1 )
            // InternalVueTxt.g:2749:3: rule__Secteurs__TitreAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__TitreAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getTitreAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__1__Impl"


    // $ANTLR start "rule__Secteurs__Group__2"
    // InternalVueTxt.g:2757:1: rule__Secteurs__Group__2 : rule__Secteurs__Group__2__Impl rule__Secteurs__Group__3 ;
    public final void rule__Secteurs__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2761:1: ( rule__Secteurs__Group__2__Impl rule__Secteurs__Group__3 )
            // InternalVueTxt.g:2762:2: rule__Secteurs__Group__2__Impl rule__Secteurs__Group__3
            {
            pushFollow(FOLLOW_17);
            rule__Secteurs__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__2"


    // $ANTLR start "rule__Secteurs__Group__2__Impl"
    // InternalVueTxt.g:2769:1: rule__Secteurs__Group__2__Impl : ( 'source' ) ;
    public final void rule__Secteurs__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2773:1: ( ( 'source' ) )
            // InternalVueTxt.g:2774:1: ( 'source' )
            {
            // InternalVueTxt.g:2774:1: ( 'source' )
            // InternalVueTxt.g:2775:2: 'source'
            {
             before(grammarAccess.getSecteursAccess().getSourceKeyword_2()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getSourceKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__2__Impl"


    // $ANTLR start "rule__Secteurs__Group__3"
    // InternalVueTxt.g:2784:1: rule__Secteurs__Group__3 : rule__Secteurs__Group__3__Impl rule__Secteurs__Group__4 ;
    public final void rule__Secteurs__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2788:1: ( rule__Secteurs__Group__3__Impl rule__Secteurs__Group__4 )
            // InternalVueTxt.g:2789:2: rule__Secteurs__Group__3__Impl rule__Secteurs__Group__4
            {
            pushFollow(FOLLOW_30);
            rule__Secteurs__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__3"


    // $ANTLR start "rule__Secteurs__Group__3__Impl"
    // InternalVueTxt.g:2796:1: rule__Secteurs__Group__3__Impl : ( ( rule__Secteurs__SourceAssignment_3 ) ) ;
    public final void rule__Secteurs__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2800:1: ( ( ( rule__Secteurs__SourceAssignment_3 ) ) )
            // InternalVueTxt.g:2801:1: ( ( rule__Secteurs__SourceAssignment_3 ) )
            {
            // InternalVueTxt.g:2801:1: ( ( rule__Secteurs__SourceAssignment_3 ) )
            // InternalVueTxt.g:2802:2: ( rule__Secteurs__SourceAssignment_3 )
            {
             before(grammarAccess.getSecteursAccess().getSourceAssignment_3()); 
            // InternalVueTxt.g:2803:2: ( rule__Secteurs__SourceAssignment_3 )
            // InternalVueTxt.g:2803:3: rule__Secteurs__SourceAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__SourceAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getSourceAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__3__Impl"


    // $ANTLR start "rule__Secteurs__Group__4"
    // InternalVueTxt.g:2811:1: rule__Secteurs__Group__4 : rule__Secteurs__Group__4__Impl rule__Secteurs__Group__5 ;
    public final void rule__Secteurs__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2815:1: ( rule__Secteurs__Group__4__Impl rule__Secteurs__Group__5 )
            // InternalVueTxt.g:2816:2: rule__Secteurs__Group__4__Impl rule__Secteurs__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__Secteurs__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__4"


    // $ANTLR start "rule__Secteurs__Group__4__Impl"
    // InternalVueTxt.g:2823:1: rule__Secteurs__Group__4__Impl : ( 'fichier' ) ;
    public final void rule__Secteurs__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2827:1: ( ( 'fichier' ) )
            // InternalVueTxt.g:2828:1: ( 'fichier' )
            {
            // InternalVueTxt.g:2828:1: ( 'fichier' )
            // InternalVueTxt.g:2829:2: 'fichier'
            {
             before(grammarAccess.getSecteursAccess().getFichierKeyword_4()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getFichierKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__4__Impl"


    // $ANTLR start "rule__Secteurs__Group__5"
    // InternalVueTxt.g:2838:1: rule__Secteurs__Group__5 : rule__Secteurs__Group__5__Impl rule__Secteurs__Group__6 ;
    public final void rule__Secteurs__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2842:1: ( rule__Secteurs__Group__5__Impl rule__Secteurs__Group__6 )
            // InternalVueTxt.g:2843:2: rule__Secteurs__Group__5__Impl rule__Secteurs__Group__6
            {
            pushFollow(FOLLOW_33);
            rule__Secteurs__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__5"


    // $ANTLR start "rule__Secteurs__Group__5__Impl"
    // InternalVueTxt.g:2850:1: rule__Secteurs__Group__5__Impl : ( ( rule__Secteurs__FichierSortieAssignment_5 ) ) ;
    public final void rule__Secteurs__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2854:1: ( ( ( rule__Secteurs__FichierSortieAssignment_5 ) ) )
            // InternalVueTxt.g:2855:1: ( ( rule__Secteurs__FichierSortieAssignment_5 ) )
            {
            // InternalVueTxt.g:2855:1: ( ( rule__Secteurs__FichierSortieAssignment_5 ) )
            // InternalVueTxt.g:2856:2: ( rule__Secteurs__FichierSortieAssignment_5 )
            {
             before(grammarAccess.getSecteursAccess().getFichierSortieAssignment_5()); 
            // InternalVueTxt.g:2857:2: ( rule__Secteurs__FichierSortieAssignment_5 )
            // InternalVueTxt.g:2857:3: rule__Secteurs__FichierSortieAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__FichierSortieAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getFichierSortieAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__5__Impl"


    // $ANTLR start "rule__Secteurs__Group__6"
    // InternalVueTxt.g:2865:1: rule__Secteurs__Group__6 : rule__Secteurs__Group__6__Impl rule__Secteurs__Group__7 ;
    public final void rule__Secteurs__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2869:1: ( rule__Secteurs__Group__6__Impl rule__Secteurs__Group__7 )
            // InternalVueTxt.g:2870:2: rule__Secteurs__Group__6__Impl rule__Secteurs__Group__7
            {
            pushFollow(FOLLOW_33);
            rule__Secteurs__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__6"


    // $ANTLR start "rule__Secteurs__Group__6__Impl"
    // InternalVueTxt.g:2877:1: rule__Secteurs__Group__6__Impl : ( ( rule__Secteurs__Group_6__0 )? ) ;
    public final void rule__Secteurs__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2881:1: ( ( ( rule__Secteurs__Group_6__0 )? ) )
            // InternalVueTxt.g:2882:1: ( ( rule__Secteurs__Group_6__0 )? )
            {
            // InternalVueTxt.g:2882:1: ( ( rule__Secteurs__Group_6__0 )? )
            // InternalVueTxt.g:2883:2: ( rule__Secteurs__Group_6__0 )?
            {
             before(grammarAccess.getSecteursAccess().getGroup_6()); 
            // InternalVueTxt.g:2884:2: ( rule__Secteurs__Group_6__0 )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==60) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalVueTxt.g:2884:3: rule__Secteurs__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Secteurs__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSecteursAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__6__Impl"


    // $ANTLR start "rule__Secteurs__Group__7"
    // InternalVueTxt.g:2892:1: rule__Secteurs__Group__7 : rule__Secteurs__Group__7__Impl rule__Secteurs__Group__8 ;
    public final void rule__Secteurs__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2896:1: ( rule__Secteurs__Group__7__Impl rule__Secteurs__Group__8 )
            // InternalVueTxt.g:2897:2: rule__Secteurs__Group__7__Impl rule__Secteurs__Group__8
            {
            pushFollow(FOLLOW_19);
            rule__Secteurs__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__7"


    // $ANTLR start "rule__Secteurs__Group__7__Impl"
    // InternalVueTxt.g:2904:1: rule__Secteurs__Group__7__Impl : ( 'seuilReussite' ) ;
    public final void rule__Secteurs__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2908:1: ( ( 'seuilReussite' ) )
            // InternalVueTxt.g:2909:1: ( 'seuilReussite' )
            {
            // InternalVueTxt.g:2909:1: ( 'seuilReussite' )
            // InternalVueTxt.g:2910:2: 'seuilReussite'
            {
             before(grammarAccess.getSecteursAccess().getSeuilReussiteKeyword_7()); 
            match(input,63,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getSeuilReussiteKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__7__Impl"


    // $ANTLR start "rule__Secteurs__Group__8"
    // InternalVueTxt.g:2919:1: rule__Secteurs__Group__8 : rule__Secteurs__Group__8__Impl ;
    public final void rule__Secteurs__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2923:1: ( rule__Secteurs__Group__8__Impl )
            // InternalVueTxt.g:2924:2: rule__Secteurs__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__8"


    // $ANTLR start "rule__Secteurs__Group__8__Impl"
    // InternalVueTxt.g:2930:1: rule__Secteurs__Group__8__Impl : ( ( rule__Secteurs__SeuilReussiteAssignment_8 ) ) ;
    public final void rule__Secteurs__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2934:1: ( ( ( rule__Secteurs__SeuilReussiteAssignment_8 ) ) )
            // InternalVueTxt.g:2935:1: ( ( rule__Secteurs__SeuilReussiteAssignment_8 ) )
            {
            // InternalVueTxt.g:2935:1: ( ( rule__Secteurs__SeuilReussiteAssignment_8 ) )
            // InternalVueTxt.g:2936:2: ( rule__Secteurs__SeuilReussiteAssignment_8 )
            {
             before(grammarAccess.getSecteursAccess().getSeuilReussiteAssignment_8()); 
            // InternalVueTxt.g:2937:2: ( rule__Secteurs__SeuilReussiteAssignment_8 )
            // InternalVueTxt.g:2937:3: rule__Secteurs__SeuilReussiteAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__SeuilReussiteAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getSeuilReussiteAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group__8__Impl"


    // $ANTLR start "rule__Secteurs__Group_6__0"
    // InternalVueTxt.g:2946:1: rule__Secteurs__Group_6__0 : rule__Secteurs__Group_6__0__Impl rule__Secteurs__Group_6__1 ;
    public final void rule__Secteurs__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2950:1: ( rule__Secteurs__Group_6__0__Impl rule__Secteurs__Group_6__1 )
            // InternalVueTxt.g:2951:2: rule__Secteurs__Group_6__0__Impl rule__Secteurs__Group_6__1
            {
            pushFollow(FOLLOW_16);
            rule__Secteurs__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Secteurs__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group_6__0"


    // $ANTLR start "rule__Secteurs__Group_6__0__Impl"
    // InternalVueTxt.g:2958:1: rule__Secteurs__Group_6__0__Impl : ( 'filtre' ) ;
    public final void rule__Secteurs__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2962:1: ( ( 'filtre' ) )
            // InternalVueTxt.g:2963:1: ( 'filtre' )
            {
            // InternalVueTxt.g:2963:1: ( 'filtre' )
            // InternalVueTxt.g:2964:2: 'filtre'
            {
             before(grammarAccess.getSecteursAccess().getFiltreKeyword_6_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getFiltreKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group_6__0__Impl"


    // $ANTLR start "rule__Secteurs__Group_6__1"
    // InternalVueTxt.g:2973:1: rule__Secteurs__Group_6__1 : rule__Secteurs__Group_6__1__Impl ;
    public final void rule__Secteurs__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2977:1: ( rule__Secteurs__Group_6__1__Impl )
            // InternalVueTxt.g:2978:2: rule__Secteurs__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group_6__1"


    // $ANTLR start "rule__Secteurs__Group_6__1__Impl"
    // InternalVueTxt.g:2984:1: rule__Secteurs__Group_6__1__Impl : ( ( rule__Secteurs__FiltreAssignment_6_1 ) ) ;
    public final void rule__Secteurs__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:2988:1: ( ( ( rule__Secteurs__FiltreAssignment_6_1 ) ) )
            // InternalVueTxt.g:2989:1: ( ( rule__Secteurs__FiltreAssignment_6_1 ) )
            {
            // InternalVueTxt.g:2989:1: ( ( rule__Secteurs__FiltreAssignment_6_1 ) )
            // InternalVueTxt.g:2990:2: ( rule__Secteurs__FiltreAssignment_6_1 )
            {
             before(grammarAccess.getSecteursAccess().getFiltreAssignment_6_1()); 
            // InternalVueTxt.g:2991:2: ( rule__Secteurs__FiltreAssignment_6_1 )
            // InternalVueTxt.g:2991:3: rule__Secteurs__FiltreAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__Secteurs__FiltreAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getSecteursAccess().getFiltreAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__Group_6__1__Impl"


    // $ANTLR start "rule__FormatExport__Group__0"
    // InternalVueTxt.g:3000:1: rule__FormatExport__Group__0 : rule__FormatExport__Group__0__Impl rule__FormatExport__Group__1 ;
    public final void rule__FormatExport__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3004:1: ( rule__FormatExport__Group__0__Impl rule__FormatExport__Group__1 )
            // InternalVueTxt.g:3005:2: rule__FormatExport__Group__0__Impl rule__FormatExport__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__FormatExport__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__0"


    // $ANTLR start "rule__FormatExport__Group__0__Impl"
    // InternalVueTxt.g:3012:1: rule__FormatExport__Group__0__Impl : ( 'export' ) ;
    public final void rule__FormatExport__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3016:1: ( ( 'export' ) )
            // InternalVueTxt.g:3017:1: ( 'export' )
            {
            // InternalVueTxt.g:3017:1: ( 'export' )
            // InternalVueTxt.g:3018:2: 'export'
            {
             before(grammarAccess.getFormatExportAccess().getExportKeyword_0()); 
            match(input,64,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getExportKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__0__Impl"


    // $ANTLR start "rule__FormatExport__Group__1"
    // InternalVueTxt.g:3027:1: rule__FormatExport__Group__1 : rule__FormatExport__Group__1__Impl rule__FormatExport__Group__2 ;
    public final void rule__FormatExport__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3031:1: ( rule__FormatExport__Group__1__Impl rule__FormatExport__Group__2 )
            // InternalVueTxt.g:3032:2: rule__FormatExport__Group__1__Impl rule__FormatExport__Group__2
            {
            pushFollow(FOLLOW_30);
            rule__FormatExport__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__1"


    // $ANTLR start "rule__FormatExport__Group__1__Impl"
    // InternalVueTxt.g:3039:1: rule__FormatExport__Group__1__Impl : ( ( rule__FormatExport__NomAssignment_1 ) ) ;
    public final void rule__FormatExport__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3043:1: ( ( ( rule__FormatExport__NomAssignment_1 ) ) )
            // InternalVueTxt.g:3044:1: ( ( rule__FormatExport__NomAssignment_1 ) )
            {
            // InternalVueTxt.g:3044:1: ( ( rule__FormatExport__NomAssignment_1 ) )
            // InternalVueTxt.g:3045:2: ( rule__FormatExport__NomAssignment_1 )
            {
             before(grammarAccess.getFormatExportAccess().getNomAssignment_1()); 
            // InternalVueTxt.g:3046:2: ( rule__FormatExport__NomAssignment_1 )
            // InternalVueTxt.g:3046:3: rule__FormatExport__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__1__Impl"


    // $ANTLR start "rule__FormatExport__Group__2"
    // InternalVueTxt.g:3054:1: rule__FormatExport__Group__2 : rule__FormatExport__Group__2__Impl rule__FormatExport__Group__3 ;
    public final void rule__FormatExport__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3058:1: ( rule__FormatExport__Group__2__Impl rule__FormatExport__Group__3 )
            // InternalVueTxt.g:3059:2: rule__FormatExport__Group__2__Impl rule__FormatExport__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__FormatExport__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__2"


    // $ANTLR start "rule__FormatExport__Group__2__Impl"
    // InternalVueTxt.g:3066:1: rule__FormatExport__Group__2__Impl : ( 'fichier' ) ;
    public final void rule__FormatExport__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3070:1: ( ( 'fichier' ) )
            // InternalVueTxt.g:3071:1: ( 'fichier' )
            {
            // InternalVueTxt.g:3071:1: ( 'fichier' )
            // InternalVueTxt.g:3072:2: 'fichier'
            {
             before(grammarAccess.getFormatExportAccess().getFichierKeyword_2()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getFichierKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__2__Impl"


    // $ANTLR start "rule__FormatExport__Group__3"
    // InternalVueTxt.g:3081:1: rule__FormatExport__Group__3 : rule__FormatExport__Group__3__Impl rule__FormatExport__Group__4 ;
    public final void rule__FormatExport__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3085:1: ( rule__FormatExport__Group__3__Impl rule__FormatExport__Group__4 )
            // InternalVueTxt.g:3086:2: rule__FormatExport__Group__3__Impl rule__FormatExport__Group__4
            {
            pushFollow(FOLLOW_34);
            rule__FormatExport__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__3"


    // $ANTLR start "rule__FormatExport__Group__3__Impl"
    // InternalVueTxt.g:3093:1: rule__FormatExport__Group__3__Impl : ( ( rule__FormatExport__FichierSortieAssignment_3 ) ) ;
    public final void rule__FormatExport__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3097:1: ( ( ( rule__FormatExport__FichierSortieAssignment_3 ) ) )
            // InternalVueTxt.g:3098:1: ( ( rule__FormatExport__FichierSortieAssignment_3 ) )
            {
            // InternalVueTxt.g:3098:1: ( ( rule__FormatExport__FichierSortieAssignment_3 ) )
            // InternalVueTxt.g:3099:2: ( rule__FormatExport__FichierSortieAssignment_3 )
            {
             before(grammarAccess.getFormatExportAccess().getFichierSortieAssignment_3()); 
            // InternalVueTxt.g:3100:2: ( rule__FormatExport__FichierSortieAssignment_3 )
            // InternalVueTxt.g:3100:3: rule__FormatExport__FichierSortieAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__FichierSortieAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getFichierSortieAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__3__Impl"


    // $ANTLR start "rule__FormatExport__Group__4"
    // InternalVueTxt.g:3108:1: rule__FormatExport__Group__4 : rule__FormatExport__Group__4__Impl rule__FormatExport__Group__5 ;
    public final void rule__FormatExport__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3112:1: ( rule__FormatExport__Group__4__Impl rule__FormatExport__Group__5 )
            // InternalVueTxt.g:3113:2: rule__FormatExport__Group__4__Impl rule__FormatExport__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__FormatExport__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__4"


    // $ANTLR start "rule__FormatExport__Group__4__Impl"
    // InternalVueTxt.g:3120:1: rule__FormatExport__Group__4__Impl : ( 'separateur' ) ;
    public final void rule__FormatExport__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3124:1: ( ( 'separateur' ) )
            // InternalVueTxt.g:3125:1: ( 'separateur' )
            {
            // InternalVueTxt.g:3125:1: ( 'separateur' )
            // InternalVueTxt.g:3126:2: 'separateur'
            {
             before(grammarAccess.getFormatExportAccess().getSeparateurKeyword_4()); 
            match(input,65,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getSeparateurKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__4__Impl"


    // $ANTLR start "rule__FormatExport__Group__5"
    // InternalVueTxt.g:3135:1: rule__FormatExport__Group__5 : rule__FormatExport__Group__5__Impl rule__FormatExport__Group__6 ;
    public final void rule__FormatExport__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3139:1: ( rule__FormatExport__Group__5__Impl rule__FormatExport__Group__6 )
            // InternalVueTxt.g:3140:2: rule__FormatExport__Group__5__Impl rule__FormatExport__Group__6
            {
            pushFollow(FOLLOW_35);
            rule__FormatExport__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__5"


    // $ANTLR start "rule__FormatExport__Group__5__Impl"
    // InternalVueTxt.g:3147:1: rule__FormatExport__Group__5__Impl : ( ( rule__FormatExport__SeparateurAssignment_5 ) ) ;
    public final void rule__FormatExport__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3151:1: ( ( ( rule__FormatExport__SeparateurAssignment_5 ) ) )
            // InternalVueTxt.g:3152:1: ( ( rule__FormatExport__SeparateurAssignment_5 ) )
            {
            // InternalVueTxt.g:3152:1: ( ( rule__FormatExport__SeparateurAssignment_5 ) )
            // InternalVueTxt.g:3153:2: ( rule__FormatExport__SeparateurAssignment_5 )
            {
             before(grammarAccess.getFormatExportAccess().getSeparateurAssignment_5()); 
            // InternalVueTxt.g:3154:2: ( rule__FormatExport__SeparateurAssignment_5 )
            // InternalVueTxt.g:3154:3: rule__FormatExport__SeparateurAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__SeparateurAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getSeparateurAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__5__Impl"


    // $ANTLR start "rule__FormatExport__Group__6"
    // InternalVueTxt.g:3162:1: rule__FormatExport__Group__6 : rule__FormatExport__Group__6__Impl rule__FormatExport__Group__7 ;
    public final void rule__FormatExport__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3166:1: ( rule__FormatExport__Group__6__Impl rule__FormatExport__Group__7 )
            // InternalVueTxt.g:3167:2: rule__FormatExport__Group__6__Impl rule__FormatExport__Group__7
            {
            pushFollow(FOLLOW_36);
            rule__FormatExport__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__6"


    // $ANTLR start "rule__FormatExport__Group__6__Impl"
    // InternalVueTxt.g:3174:1: rule__FormatExport__Group__6__Impl : ( 'enTete' ) ;
    public final void rule__FormatExport__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3178:1: ( ( 'enTete' ) )
            // InternalVueTxt.g:3179:1: ( 'enTete' )
            {
            // InternalVueTxt.g:3179:1: ( 'enTete' )
            // InternalVueTxt.g:3180:2: 'enTete'
            {
             before(grammarAccess.getFormatExportAccess().getEnTeteKeyword_6()); 
            match(input,66,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getEnTeteKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__6__Impl"


    // $ANTLR start "rule__FormatExport__Group__7"
    // InternalVueTxt.g:3189:1: rule__FormatExport__Group__7 : rule__FormatExport__Group__7__Impl rule__FormatExport__Group__8 ;
    public final void rule__FormatExport__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3193:1: ( rule__FormatExport__Group__7__Impl rule__FormatExport__Group__8 )
            // InternalVueTxt.g:3194:2: rule__FormatExport__Group__7__Impl rule__FormatExport__Group__8
            {
            pushFollow(FOLLOW_29);
            rule__FormatExport__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__7"


    // $ANTLR start "rule__FormatExport__Group__7__Impl"
    // InternalVueTxt.g:3201:1: rule__FormatExport__Group__7__Impl : ( ( rule__FormatExport__EnTeteAssignment_7 ) ) ;
    public final void rule__FormatExport__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3205:1: ( ( ( rule__FormatExport__EnTeteAssignment_7 ) ) )
            // InternalVueTxt.g:3206:1: ( ( rule__FormatExport__EnTeteAssignment_7 ) )
            {
            // InternalVueTxt.g:3206:1: ( ( rule__FormatExport__EnTeteAssignment_7 ) )
            // InternalVueTxt.g:3207:2: ( rule__FormatExport__EnTeteAssignment_7 )
            {
             before(grammarAccess.getFormatExportAccess().getEnTeteAssignment_7()); 
            // InternalVueTxt.g:3208:2: ( rule__FormatExport__EnTeteAssignment_7 )
            // InternalVueTxt.g:3208:3: rule__FormatExport__EnTeteAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__EnTeteAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getEnTeteAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__7__Impl"


    // $ANTLR start "rule__FormatExport__Group__8"
    // InternalVueTxt.g:3216:1: rule__FormatExport__Group__8 : rule__FormatExport__Group__8__Impl rule__FormatExport__Group__9 ;
    public final void rule__FormatExport__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3220:1: ( rule__FormatExport__Group__8__Impl rule__FormatExport__Group__9 )
            // InternalVueTxt.g:3221:2: rule__FormatExport__Group__8__Impl rule__FormatExport__Group__9
            {
            pushFollow(FOLLOW_17);
            rule__FormatExport__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__8"


    // $ANTLR start "rule__FormatExport__Group__8__Impl"
    // InternalVueTxt.g:3228:1: rule__FormatExport__Group__8__Impl : ( 'source' ) ;
    public final void rule__FormatExport__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3232:1: ( ( 'source' ) )
            // InternalVueTxt.g:3233:1: ( 'source' )
            {
            // InternalVueTxt.g:3233:1: ( 'source' )
            // InternalVueTxt.g:3234:2: 'source'
            {
             before(grammarAccess.getFormatExportAccess().getSourceKeyword_8()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getSourceKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__8__Impl"


    // $ANTLR start "rule__FormatExport__Group__9"
    // InternalVueTxt.g:3243:1: rule__FormatExport__Group__9 : rule__FormatExport__Group__9__Impl rule__FormatExport__Group__10 ;
    public final void rule__FormatExport__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3247:1: ( rule__FormatExport__Group__9__Impl rule__FormatExport__Group__10 )
            // InternalVueTxt.g:3248:2: rule__FormatExport__Group__9__Impl rule__FormatExport__Group__10
            {
            pushFollow(FOLLOW_37);
            rule__FormatExport__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__9"


    // $ANTLR start "rule__FormatExport__Group__9__Impl"
    // InternalVueTxt.g:3255:1: rule__FormatExport__Group__9__Impl : ( ( rule__FormatExport__SourceAssignment_9 ) ) ;
    public final void rule__FormatExport__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3259:1: ( ( ( rule__FormatExport__SourceAssignment_9 ) ) )
            // InternalVueTxt.g:3260:1: ( ( rule__FormatExport__SourceAssignment_9 ) )
            {
            // InternalVueTxt.g:3260:1: ( ( rule__FormatExport__SourceAssignment_9 ) )
            // InternalVueTxt.g:3261:2: ( rule__FormatExport__SourceAssignment_9 )
            {
             before(grammarAccess.getFormatExportAccess().getSourceAssignment_9()); 
            // InternalVueTxt.g:3262:2: ( rule__FormatExport__SourceAssignment_9 )
            // InternalVueTxt.g:3262:3: rule__FormatExport__SourceAssignment_9
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__SourceAssignment_9();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getSourceAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__9__Impl"


    // $ANTLR start "rule__FormatExport__Group__10"
    // InternalVueTxt.g:3270:1: rule__FormatExport__Group__10 : rule__FormatExport__Group__10__Impl rule__FormatExport__Group__11 ;
    public final void rule__FormatExport__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3274:1: ( rule__FormatExport__Group__10__Impl rule__FormatExport__Group__11 )
            // InternalVueTxt.g:3275:2: rule__FormatExport__Group__10__Impl rule__FormatExport__Group__11
            {
            pushFollow(FOLLOW_37);
            rule__FormatExport__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__10"


    // $ANTLR start "rule__FormatExport__Group__10__Impl"
    // InternalVueTxt.g:3282:1: rule__FormatExport__Group__10__Impl : ( ( rule__FormatExport__Group_10__0 )? ) ;
    public final void rule__FormatExport__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3286:1: ( ( ( rule__FormatExport__Group_10__0 )? ) )
            // InternalVueTxt.g:3287:1: ( ( rule__FormatExport__Group_10__0 )? )
            {
            // InternalVueTxt.g:3287:1: ( ( rule__FormatExport__Group_10__0 )? )
            // InternalVueTxt.g:3288:2: ( rule__FormatExport__Group_10__0 )?
            {
             before(grammarAccess.getFormatExportAccess().getGroup_10()); 
            // InternalVueTxt.g:3289:2: ( rule__FormatExport__Group_10__0 )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==60) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalVueTxt.g:3289:3: rule__FormatExport__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__FormatExport__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getFormatExportAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__10__Impl"


    // $ANTLR start "rule__FormatExport__Group__11"
    // InternalVueTxt.g:3297:1: rule__FormatExport__Group__11 : rule__FormatExport__Group__11__Impl rule__FormatExport__Group__12 ;
    public final void rule__FormatExport__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3301:1: ( rule__FormatExport__Group__11__Impl rule__FormatExport__Group__12 )
            // InternalVueTxt.g:3302:2: rule__FormatExport__Group__11__Impl rule__FormatExport__Group__12
            {
            pushFollow(FOLLOW_7);
            rule__FormatExport__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__11"


    // $ANTLR start "rule__FormatExport__Group__11__Impl"
    // InternalVueTxt.g:3309:1: rule__FormatExport__Group__11__Impl : ( 'colonnes' ) ;
    public final void rule__FormatExport__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3313:1: ( ( 'colonnes' ) )
            // InternalVueTxt.g:3314:1: ( 'colonnes' )
            {
            // InternalVueTxt.g:3314:1: ( 'colonnes' )
            // InternalVueTxt.g:3315:2: 'colonnes'
            {
             before(grammarAccess.getFormatExportAccess().getColonnesKeyword_11()); 
            match(input,67,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getColonnesKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__11__Impl"


    // $ANTLR start "rule__FormatExport__Group__12"
    // InternalVueTxt.g:3324:1: rule__FormatExport__Group__12 : rule__FormatExport__Group__12__Impl rule__FormatExport__Group__13 ;
    public final void rule__FormatExport__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3328:1: ( rule__FormatExport__Group__12__Impl rule__FormatExport__Group__13 )
            // InternalVueTxt.g:3329:2: rule__FormatExport__Group__12__Impl rule__FormatExport__Group__13
            {
            pushFollow(FOLLOW_38);
            rule__FormatExport__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__12"


    // $ANTLR start "rule__FormatExport__Group__12__Impl"
    // InternalVueTxt.g:3336:1: rule__FormatExport__Group__12__Impl : ( '{' ) ;
    public final void rule__FormatExport__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3340:1: ( ( '{' ) )
            // InternalVueTxt.g:3341:1: ( '{' )
            {
            // InternalVueTxt.g:3341:1: ( '{' )
            // InternalVueTxt.g:3342:2: '{'
            {
             before(grammarAccess.getFormatExportAccess().getLeftCurlyBracketKeyword_12()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getLeftCurlyBracketKeyword_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__12__Impl"


    // $ANTLR start "rule__FormatExport__Group__13"
    // InternalVueTxt.g:3351:1: rule__FormatExport__Group__13 : rule__FormatExport__Group__13__Impl rule__FormatExport__Group__14 ;
    public final void rule__FormatExport__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3355:1: ( rule__FormatExport__Group__13__Impl rule__FormatExport__Group__14 )
            // InternalVueTxt.g:3356:2: rule__FormatExport__Group__13__Impl rule__FormatExport__Group__14
            {
            pushFollow(FOLLOW_39);
            rule__FormatExport__Group__13__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__14();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__13"


    // $ANTLR start "rule__FormatExport__Group__13__Impl"
    // InternalVueTxt.g:3363:1: rule__FormatExport__Group__13__Impl : ( ( ( rule__FormatExport__ColonnesAssignment_13 ) ) ( ( rule__FormatExport__ColonnesAssignment_13 )* ) ) ;
    public final void rule__FormatExport__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3367:1: ( ( ( ( rule__FormatExport__ColonnesAssignment_13 ) ) ( ( rule__FormatExport__ColonnesAssignment_13 )* ) ) )
            // InternalVueTxt.g:3368:1: ( ( ( rule__FormatExport__ColonnesAssignment_13 ) ) ( ( rule__FormatExport__ColonnesAssignment_13 )* ) )
            {
            // InternalVueTxt.g:3368:1: ( ( ( rule__FormatExport__ColonnesAssignment_13 ) ) ( ( rule__FormatExport__ColonnesAssignment_13 )* ) )
            // InternalVueTxt.g:3369:2: ( ( rule__FormatExport__ColonnesAssignment_13 ) ) ( ( rule__FormatExport__ColonnesAssignment_13 )* )
            {
            // InternalVueTxt.g:3369:2: ( ( rule__FormatExport__ColonnesAssignment_13 ) )
            // InternalVueTxt.g:3370:3: ( rule__FormatExport__ColonnesAssignment_13 )
            {
             before(grammarAccess.getFormatExportAccess().getColonnesAssignment_13()); 
            // InternalVueTxt.g:3371:3: ( rule__FormatExport__ColonnesAssignment_13 )
            // InternalVueTxt.g:3371:4: rule__FormatExport__ColonnesAssignment_13
            {
            pushFollow(FOLLOW_40);
            rule__FormatExport__ColonnesAssignment_13();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getColonnesAssignment_13()); 

            }

            // InternalVueTxt.g:3374:2: ( ( rule__FormatExport__ColonnesAssignment_13 )* )
            // InternalVueTxt.g:3375:3: ( rule__FormatExport__ColonnesAssignment_13 )*
            {
             before(grammarAccess.getFormatExportAccess().getColonnesAssignment_13()); 
            // InternalVueTxt.g:3376:3: ( rule__FormatExport__ColonnesAssignment_13 )*
            loop25:
            do {
                int alt25=2;
                int LA25_0 = input.LA(1);

                if ( (LA25_0==68) ) {
                    alt25=1;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalVueTxt.g:3376:4: rule__FormatExport__ColonnesAssignment_13
            	    {
            	    pushFollow(FOLLOW_40);
            	    rule__FormatExport__ColonnesAssignment_13();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);

             after(grammarAccess.getFormatExportAccess().getColonnesAssignment_13()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__13__Impl"


    // $ANTLR start "rule__FormatExport__Group__14"
    // InternalVueTxt.g:3385:1: rule__FormatExport__Group__14 : rule__FormatExport__Group__14__Impl ;
    public final void rule__FormatExport__Group__14() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3389:1: ( rule__FormatExport__Group__14__Impl )
            // InternalVueTxt.g:3390:2: rule__FormatExport__Group__14__Impl
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__Group__14__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__14"


    // $ANTLR start "rule__FormatExport__Group__14__Impl"
    // InternalVueTxt.g:3396:1: rule__FormatExport__Group__14__Impl : ( '}' ) ;
    public final void rule__FormatExport__Group__14__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3400:1: ( ( '}' ) )
            // InternalVueTxt.g:3401:1: ( '}' )
            {
            // InternalVueTxt.g:3401:1: ( '}' )
            // InternalVueTxt.g:3402:2: '}'
            {
             before(grammarAccess.getFormatExportAccess().getRightCurlyBracketKeyword_14()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getRightCurlyBracketKeyword_14()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group__14__Impl"


    // $ANTLR start "rule__FormatExport__Group_10__0"
    // InternalVueTxt.g:3412:1: rule__FormatExport__Group_10__0 : rule__FormatExport__Group_10__0__Impl rule__FormatExport__Group_10__1 ;
    public final void rule__FormatExport__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3416:1: ( rule__FormatExport__Group_10__0__Impl rule__FormatExport__Group_10__1 )
            // InternalVueTxt.g:3417:2: rule__FormatExport__Group_10__0__Impl rule__FormatExport__Group_10__1
            {
            pushFollow(FOLLOW_16);
            rule__FormatExport__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FormatExport__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group_10__0"


    // $ANTLR start "rule__FormatExport__Group_10__0__Impl"
    // InternalVueTxt.g:3424:1: rule__FormatExport__Group_10__0__Impl : ( 'filtre' ) ;
    public final void rule__FormatExport__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3428:1: ( ( 'filtre' ) )
            // InternalVueTxt.g:3429:1: ( 'filtre' )
            {
            // InternalVueTxt.g:3429:1: ( 'filtre' )
            // InternalVueTxt.g:3430:2: 'filtre'
            {
             before(grammarAccess.getFormatExportAccess().getFiltreKeyword_10_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getFiltreKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group_10__0__Impl"


    // $ANTLR start "rule__FormatExport__Group_10__1"
    // InternalVueTxt.g:3439:1: rule__FormatExport__Group_10__1 : rule__FormatExport__Group_10__1__Impl ;
    public final void rule__FormatExport__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3443:1: ( rule__FormatExport__Group_10__1__Impl )
            // InternalVueTxt.g:3444:2: rule__FormatExport__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group_10__1"


    // $ANTLR start "rule__FormatExport__Group_10__1__Impl"
    // InternalVueTxt.g:3450:1: rule__FormatExport__Group_10__1__Impl : ( ( rule__FormatExport__FiltreAssignment_10_1 ) ) ;
    public final void rule__FormatExport__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3454:1: ( ( ( rule__FormatExport__FiltreAssignment_10_1 ) ) )
            // InternalVueTxt.g:3455:1: ( ( rule__FormatExport__FiltreAssignment_10_1 ) )
            {
            // InternalVueTxt.g:3455:1: ( ( rule__FormatExport__FiltreAssignment_10_1 ) )
            // InternalVueTxt.g:3456:2: ( rule__FormatExport__FiltreAssignment_10_1 )
            {
             before(grammarAccess.getFormatExportAccess().getFiltreAssignment_10_1()); 
            // InternalVueTxt.g:3457:2: ( rule__FormatExport__FiltreAssignment_10_1 )
            // InternalVueTxt.g:3457:3: rule__FormatExport__FiltreAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__FormatExport__FiltreAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getFormatExportAccess().getFiltreAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__Group_10__1__Impl"


    // $ANTLR start "rule__ColonneExport__Group__0"
    // InternalVueTxt.g:3466:1: rule__ColonneExport__Group__0 : rule__ColonneExport__Group__0__Impl rule__ColonneExport__Group__1 ;
    public final void rule__ColonneExport__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3470:1: ( rule__ColonneExport__Group__0__Impl rule__ColonneExport__Group__1 )
            // InternalVueTxt.g:3471:2: rule__ColonneExport__Group__0__Impl rule__ColonneExport__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__ColonneExport__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__0"


    // $ANTLR start "rule__ColonneExport__Group__0__Impl"
    // InternalVueTxt.g:3478:1: rule__ColonneExport__Group__0__Impl : ( 'colonne' ) ;
    public final void rule__ColonneExport__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3482:1: ( ( 'colonne' ) )
            // InternalVueTxt.g:3483:1: ( 'colonne' )
            {
            // InternalVueTxt.g:3483:1: ( 'colonne' )
            // InternalVueTxt.g:3484:2: 'colonne'
            {
             before(grammarAccess.getColonneExportAccess().getColonneKeyword_0()); 
            match(input,68,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getColonneKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__0__Impl"


    // $ANTLR start "rule__ColonneExport__Group__1"
    // InternalVueTxt.g:3493:1: rule__ColonneExport__Group__1 : rule__ColonneExport__Group__1__Impl rule__ColonneExport__Group__2 ;
    public final void rule__ColonneExport__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3497:1: ( rule__ColonneExport__Group__1__Impl rule__ColonneExport__Group__2 )
            // InternalVueTxt.g:3498:2: rule__ColonneExport__Group__1__Impl rule__ColonneExport__Group__2
            {
            pushFollow(FOLLOW_41);
            rule__ColonneExport__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__1"


    // $ANTLR start "rule__ColonneExport__Group__1__Impl"
    // InternalVueTxt.g:3505:1: rule__ColonneExport__Group__1__Impl : ( ( rule__ColonneExport__EnTeteAssignment_1 ) ) ;
    public final void rule__ColonneExport__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3509:1: ( ( ( rule__ColonneExport__EnTeteAssignment_1 ) ) )
            // InternalVueTxt.g:3510:1: ( ( rule__ColonneExport__EnTeteAssignment_1 ) )
            {
            // InternalVueTxt.g:3510:1: ( ( rule__ColonneExport__EnTeteAssignment_1 ) )
            // InternalVueTxt.g:3511:2: ( rule__ColonneExport__EnTeteAssignment_1 )
            {
             before(grammarAccess.getColonneExportAccess().getEnTeteAssignment_1()); 
            // InternalVueTxt.g:3512:2: ( rule__ColonneExport__EnTeteAssignment_1 )
            // InternalVueTxt.g:3512:3: rule__ColonneExport__EnTeteAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__EnTeteAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getColonneExportAccess().getEnTeteAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__1__Impl"


    // $ANTLR start "rule__ColonneExport__Group__2"
    // InternalVueTxt.g:3520:1: rule__ColonneExport__Group__2 : rule__ColonneExport__Group__2__Impl rule__ColonneExport__Group__3 ;
    public final void rule__ColonneExport__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3524:1: ( rule__ColonneExport__Group__2__Impl rule__ColonneExport__Group__3 )
            // InternalVueTxt.g:3525:2: rule__ColonneExport__Group__2__Impl rule__ColonneExport__Group__3
            {
            pushFollow(FOLLOW_42);
            rule__ColonneExport__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__2"


    // $ANTLR start "rule__ColonneExport__Group__2__Impl"
    // InternalVueTxt.g:3532:1: rule__ColonneExport__Group__2__Impl : ( 'type' ) ;
    public final void rule__ColonneExport__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3536:1: ( ( 'type' ) )
            // InternalVueTxt.g:3537:1: ( 'type' )
            {
            // InternalVueTxt.g:3537:1: ( 'type' )
            // InternalVueTxt.g:3538:2: 'type'
            {
             before(grammarAccess.getColonneExportAccess().getTypeKeyword_2()); 
            match(input,69,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getTypeKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__2__Impl"


    // $ANTLR start "rule__ColonneExport__Group__3"
    // InternalVueTxt.g:3547:1: rule__ColonneExport__Group__3 : rule__ColonneExport__Group__3__Impl rule__ColonneExport__Group__4 ;
    public final void rule__ColonneExport__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3551:1: ( rule__ColonneExport__Group__3__Impl rule__ColonneExport__Group__4 )
            // InternalVueTxt.g:3552:2: rule__ColonneExport__Group__3__Impl rule__ColonneExport__Group__4
            {
            pushFollow(FOLLOW_43);
            rule__ColonneExport__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__3"


    // $ANTLR start "rule__ColonneExport__Group__3__Impl"
    // InternalVueTxt.g:3559:1: rule__ColonneExport__Group__3__Impl : ( ( rule__ColonneExport__TypeAssignment_3 ) ) ;
    public final void rule__ColonneExport__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3563:1: ( ( ( rule__ColonneExport__TypeAssignment_3 ) ) )
            // InternalVueTxt.g:3564:1: ( ( rule__ColonneExport__TypeAssignment_3 ) )
            {
            // InternalVueTxt.g:3564:1: ( ( rule__ColonneExport__TypeAssignment_3 ) )
            // InternalVueTxt.g:3565:2: ( rule__ColonneExport__TypeAssignment_3 )
            {
             before(grammarAccess.getColonneExportAccess().getTypeAssignment_3()); 
            // InternalVueTxt.g:3566:2: ( rule__ColonneExport__TypeAssignment_3 )
            // InternalVueTxt.g:3566:3: rule__ColonneExport__TypeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__TypeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getColonneExportAccess().getTypeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__3__Impl"


    // $ANTLR start "rule__ColonneExport__Group__4"
    // InternalVueTxt.g:3574:1: rule__ColonneExport__Group__4 : rule__ColonneExport__Group__4__Impl rule__ColonneExport__Group__5 ;
    public final void rule__ColonneExport__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3578:1: ( rule__ColonneExport__Group__4__Impl rule__ColonneExport__Group__5 )
            // InternalVueTxt.g:3579:2: rule__ColonneExport__Group__4__Impl rule__ColonneExport__Group__5
            {
            pushFollow(FOLLOW_43);
            rule__ColonneExport__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__4"


    // $ANTLR start "rule__ColonneExport__Group__4__Impl"
    // InternalVueTxt.g:3586:1: rule__ColonneExport__Group__4__Impl : ( ( rule__ColonneExport__Group_4__0 )? ) ;
    public final void rule__ColonneExport__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3590:1: ( ( ( rule__ColonneExport__Group_4__0 )? ) )
            // InternalVueTxt.g:3591:1: ( ( rule__ColonneExport__Group_4__0 )? )
            {
            // InternalVueTxt.g:3591:1: ( ( rule__ColonneExport__Group_4__0 )? )
            // InternalVueTxt.g:3592:2: ( rule__ColonneExport__Group_4__0 )?
            {
             before(grammarAccess.getColonneExportAccess().getGroup_4()); 
            // InternalVueTxt.g:3593:2: ( rule__ColonneExport__Group_4__0 )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==70) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // InternalVueTxt.g:3593:3: rule__ColonneExport__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ColonneExport__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getColonneExportAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__4__Impl"


    // $ANTLR start "rule__ColonneExport__Group__5"
    // InternalVueTxt.g:3601:1: rule__ColonneExport__Group__5 : rule__ColonneExport__Group__5__Impl ;
    public final void rule__ColonneExport__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3605:1: ( rule__ColonneExport__Group__5__Impl )
            // InternalVueTxt.g:3606:2: rule__ColonneExport__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__5"


    // $ANTLR start "rule__ColonneExport__Group__5__Impl"
    // InternalVueTxt.g:3612:1: rule__ColonneExport__Group__5__Impl : ( ( rule__ColonneExport__NormaliserAssignment_5 )? ) ;
    public final void rule__ColonneExport__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3616:1: ( ( ( rule__ColonneExport__NormaliserAssignment_5 )? ) )
            // InternalVueTxt.g:3617:1: ( ( rule__ColonneExport__NormaliserAssignment_5 )? )
            {
            // InternalVueTxt.g:3617:1: ( ( rule__ColonneExport__NormaliserAssignment_5 )? )
            // InternalVueTxt.g:3618:2: ( rule__ColonneExport__NormaliserAssignment_5 )?
            {
             before(grammarAccess.getColonneExportAccess().getNormaliserAssignment_5()); 
            // InternalVueTxt.g:3619:2: ( rule__ColonneExport__NormaliserAssignment_5 )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==73) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // InternalVueTxt.g:3619:3: rule__ColonneExport__NormaliserAssignment_5
                    {
                    pushFollow(FOLLOW_2);
                    rule__ColonneExport__NormaliserAssignment_5();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getColonneExportAccess().getNormaliserAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group__5__Impl"


    // $ANTLR start "rule__ColonneExport__Group_4__0"
    // InternalVueTxt.g:3628:1: rule__ColonneExport__Group_4__0 : rule__ColonneExport__Group_4__0__Impl rule__ColonneExport__Group_4__1 ;
    public final void rule__ColonneExport__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3632:1: ( rule__ColonneExport__Group_4__0__Impl rule__ColonneExport__Group_4__1 )
            // InternalVueTxt.g:3633:2: rule__ColonneExport__Group_4__0__Impl rule__ColonneExport__Group_4__1
            {
            pushFollow(FOLLOW_5);
            rule__ColonneExport__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group_4__0"


    // $ANTLR start "rule__ColonneExport__Group_4__0__Impl"
    // InternalVueTxt.g:3640:1: rule__ColonneExport__Group_4__0__Impl : ( 'valeur' ) ;
    public final void rule__ColonneExport__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3644:1: ( ( 'valeur' ) )
            // InternalVueTxt.g:3645:1: ( 'valeur' )
            {
            // InternalVueTxt.g:3645:1: ( 'valeur' )
            // InternalVueTxt.g:3646:2: 'valeur'
            {
             before(grammarAccess.getColonneExportAccess().getValeurKeyword_4_0()); 
            match(input,70,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getValeurKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group_4__0__Impl"


    // $ANTLR start "rule__ColonneExport__Group_4__1"
    // InternalVueTxt.g:3655:1: rule__ColonneExport__Group_4__1 : rule__ColonneExport__Group_4__1__Impl ;
    public final void rule__ColonneExport__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3659:1: ( rule__ColonneExport__Group_4__1__Impl )
            // InternalVueTxt.g:3660:2: rule__ColonneExport__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group_4__1"


    // $ANTLR start "rule__ColonneExport__Group_4__1__Impl"
    // InternalVueTxt.g:3666:1: rule__ColonneExport__Group_4__1__Impl : ( ( rule__ColonneExport__ValeurAssignment_4_1 ) ) ;
    public final void rule__ColonneExport__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3670:1: ( ( ( rule__ColonneExport__ValeurAssignment_4_1 ) ) )
            // InternalVueTxt.g:3671:1: ( ( rule__ColonneExport__ValeurAssignment_4_1 ) )
            {
            // InternalVueTxt.g:3671:1: ( ( rule__ColonneExport__ValeurAssignment_4_1 ) )
            // InternalVueTxt.g:3672:2: ( rule__ColonneExport__ValeurAssignment_4_1 )
            {
             before(grammarAccess.getColonneExportAccess().getValeurAssignment_4_1()); 
            // InternalVueTxt.g:3673:2: ( rule__ColonneExport__ValeurAssignment_4_1 )
            // InternalVueTxt.g:3673:3: rule__ColonneExport__ValeurAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__ColonneExport__ValeurAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getColonneExportAccess().getValeurAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__Group_4__1__Impl"


    // $ANTLR start "rule__Nombre__Group__0"
    // InternalVueTxt.g:3682:1: rule__Nombre__Group__0 : rule__Nombre__Group__0__Impl rule__Nombre__Group__1 ;
    public final void rule__Nombre__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3686:1: ( rule__Nombre__Group__0__Impl rule__Nombre__Group__1 )
            // InternalVueTxt.g:3687:2: rule__Nombre__Group__0__Impl rule__Nombre__Group__1
            {
            pushFollow(FOLLOW_19);
            rule__Nombre__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Nombre__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__0"


    // $ANTLR start "rule__Nombre__Group__0__Impl"
    // InternalVueTxt.g:3694:1: rule__Nombre__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__Nombre__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3698:1: ( ( ( '-' )? ) )
            // InternalVueTxt.g:3699:1: ( ( '-' )? )
            {
            // InternalVueTxt.g:3699:1: ( ( '-' )? )
            // InternalVueTxt.g:3700:2: ( '-' )?
            {
             before(grammarAccess.getNombreAccess().getHyphenMinusKeyword_0()); 
            // InternalVueTxt.g:3701:2: ( '-' )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==71) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalVueTxt.g:3701:3: '-'
                    {
                    match(input,71,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getNombreAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__0__Impl"


    // $ANTLR start "rule__Nombre__Group__1"
    // InternalVueTxt.g:3709:1: rule__Nombre__Group__1 : rule__Nombre__Group__1__Impl rule__Nombre__Group__2 ;
    public final void rule__Nombre__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3713:1: ( rule__Nombre__Group__1__Impl rule__Nombre__Group__2 )
            // InternalVueTxt.g:3714:2: rule__Nombre__Group__1__Impl rule__Nombre__Group__2
            {
            pushFollow(FOLLOW_44);
            rule__Nombre__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Nombre__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__1"


    // $ANTLR start "rule__Nombre__Group__1__Impl"
    // InternalVueTxt.g:3721:1: rule__Nombre__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__Nombre__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3725:1: ( ( RULE_INT ) )
            // InternalVueTxt.g:3726:1: ( RULE_INT )
            {
            // InternalVueTxt.g:3726:1: ( RULE_INT )
            // InternalVueTxt.g:3727:2: RULE_INT
            {
             before(grammarAccess.getNombreAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getNombreAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__1__Impl"


    // $ANTLR start "rule__Nombre__Group__2"
    // InternalVueTxt.g:3736:1: rule__Nombre__Group__2 : rule__Nombre__Group__2__Impl ;
    public final void rule__Nombre__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3740:1: ( rule__Nombre__Group__2__Impl )
            // InternalVueTxt.g:3741:2: rule__Nombre__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Nombre__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__2"


    // $ANTLR start "rule__Nombre__Group__2__Impl"
    // InternalVueTxt.g:3747:1: rule__Nombre__Group__2__Impl : ( ( rule__Nombre__Group_2__0 )? ) ;
    public final void rule__Nombre__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3751:1: ( ( ( rule__Nombre__Group_2__0 )? ) )
            // InternalVueTxt.g:3752:1: ( ( rule__Nombre__Group_2__0 )? )
            {
            // InternalVueTxt.g:3752:1: ( ( rule__Nombre__Group_2__0 )? )
            // InternalVueTxt.g:3753:2: ( rule__Nombre__Group_2__0 )?
            {
             before(grammarAccess.getNombreAccess().getGroup_2()); 
            // InternalVueTxt.g:3754:2: ( rule__Nombre__Group_2__0 )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==72) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalVueTxt.g:3754:3: rule__Nombre__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Nombre__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getNombreAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group__2__Impl"


    // $ANTLR start "rule__Nombre__Group_2__0"
    // InternalVueTxt.g:3763:1: rule__Nombre__Group_2__0 : rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1 ;
    public final void rule__Nombre__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3767:1: ( rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1 )
            // InternalVueTxt.g:3768:2: rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1
            {
            pushFollow(FOLLOW_45);
            rule__Nombre__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Nombre__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group_2__0"


    // $ANTLR start "rule__Nombre__Group_2__0__Impl"
    // InternalVueTxt.g:3775:1: rule__Nombre__Group_2__0__Impl : ( '.' ) ;
    public final void rule__Nombre__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3779:1: ( ( '.' ) )
            // InternalVueTxt.g:3780:1: ( '.' )
            {
            // InternalVueTxt.g:3780:1: ( '.' )
            // InternalVueTxt.g:3781:2: '.'
            {
             before(grammarAccess.getNombreAccess().getFullStopKeyword_2_0()); 
            match(input,72,FOLLOW_2); 
             after(grammarAccess.getNombreAccess().getFullStopKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group_2__0__Impl"


    // $ANTLR start "rule__Nombre__Group_2__1"
    // InternalVueTxt.g:3790:1: rule__Nombre__Group_2__1 : rule__Nombre__Group_2__1__Impl ;
    public final void rule__Nombre__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3794:1: ( rule__Nombre__Group_2__1__Impl )
            // InternalVueTxt.g:3795:2: rule__Nombre__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Nombre__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group_2__1"


    // $ANTLR start "rule__Nombre__Group_2__1__Impl"
    // InternalVueTxt.g:3801:1: rule__Nombre__Group_2__1__Impl : ( RULE_INT ) ;
    public final void rule__Nombre__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3805:1: ( ( RULE_INT ) )
            // InternalVueTxt.g:3806:1: ( RULE_INT )
            {
            // InternalVueTxt.g:3806:1: ( RULE_INT )
            // InternalVueTxt.g:3807:2: RULE_INT
            {
             before(grammarAccess.getNombreAccess().getINTTerminalRuleCall_2_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getNombreAccess().getINTTerminalRuleCall_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Nombre__Group_2__1__Impl"


    // $ANTLR start "rule__Vue__NomAssignment_1"
    // InternalVueTxt.g:3817:1: rule__Vue__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__Vue__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3821:1: ( ( ruleEString ) )
            // InternalVueTxt.g:3822:2: ( ruleEString )
            {
            // InternalVueTxt.g:3822:2: ( ruleEString )
            // InternalVueTxt.g:3823:3: ruleEString
            {
             before(grammarAccess.getVueAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getVueAccess().getNomEStringParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__NomAssignment_1"


    // $ANTLR start "rule__Vue__ReleveAssignment_3"
    // InternalVueTxt.g:3832:1: rule__Vue__ReleveAssignment_3 : ( ( RULE_STRING ) ) ;
    public final void rule__Vue__ReleveAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3836:1: ( ( ( RULE_STRING ) ) )
            // InternalVueTxt.g:3837:2: ( ( RULE_STRING ) )
            {
            // InternalVueTxt.g:3837:2: ( ( RULE_STRING ) )
            // InternalVueTxt.g:3838:3: ( RULE_STRING )
            {
             before(grammarAccess.getVueAccess().getReleveReleveCrossReference_3_0()); 
            // InternalVueTxt.g:3839:3: ( RULE_STRING )
            // InternalVueTxt.g:3840:4: RULE_STRING
            {
             before(grammarAccess.getVueAccess().getReleveReleveSTRINGTerminalRuleCall_3_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getVueAccess().getReleveReleveSTRINGTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getVueAccess().getReleveReleveCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__ReleveAssignment_3"


    // $ANTLR start "rule__Vue__RequetesAssignment_4_2"
    // InternalVueTxt.g:3851:1: rule__Vue__RequetesAssignment_4_2 : ( ruleRequete ) ;
    public final void rule__Vue__RequetesAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3855:1: ( ( ruleRequete ) )
            // InternalVueTxt.g:3856:2: ( ruleRequete )
            {
            // InternalVueTxt.g:3856:2: ( ruleRequete )
            // InternalVueTxt.g:3857:3: ruleRequete
            {
             before(grammarAccess.getVueAccess().getRequetesRequeteParserRuleCall_4_2_0()); 
            pushFollow(FOLLOW_2);
            ruleRequete();

            state._fsp--;

             after(grammarAccess.getVueAccess().getRequetesRequeteParserRuleCall_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__RequetesAssignment_4_2"


    // $ANTLR start "rule__Vue__MiseEnEvidenceAssignment_5_2"
    // InternalVueTxt.g:3866:1: rule__Vue__MiseEnEvidenceAssignment_5_2 : ( ruleMiseEnEvidence ) ;
    public final void rule__Vue__MiseEnEvidenceAssignment_5_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3870:1: ( ( ruleMiseEnEvidence ) )
            // InternalVueTxt.g:3871:2: ( ruleMiseEnEvidence )
            {
            // InternalVueTxt.g:3871:2: ( ruleMiseEnEvidence )
            // InternalVueTxt.g:3872:3: ruleMiseEnEvidence
            {
             before(grammarAccess.getVueAccess().getMiseEnEvidenceMiseEnEvidenceParserRuleCall_5_2_0()); 
            pushFollow(FOLLOW_2);
            ruleMiseEnEvidence();

            state._fsp--;

             after(grammarAccess.getVueAccess().getMiseEnEvidenceMiseEnEvidenceParserRuleCall_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__MiseEnEvidenceAssignment_5_2"


    // $ANTLR start "rule__Vue__GraphiquesAssignment_6_2"
    // InternalVueTxt.g:3881:1: rule__Vue__GraphiquesAssignment_6_2 : ( ruleGraphique ) ;
    public final void rule__Vue__GraphiquesAssignment_6_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3885:1: ( ( ruleGraphique ) )
            // InternalVueTxt.g:3886:2: ( ruleGraphique )
            {
            // InternalVueTxt.g:3886:2: ( ruleGraphique )
            // InternalVueTxt.g:3887:3: ruleGraphique
            {
             before(grammarAccess.getVueAccess().getGraphiquesGraphiqueParserRuleCall_6_2_0()); 
            pushFollow(FOLLOW_2);
            ruleGraphique();

            state._fsp--;

             after(grammarAccess.getVueAccess().getGraphiquesGraphiqueParserRuleCall_6_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__GraphiquesAssignment_6_2"


    // $ANTLR start "rule__Vue__FormatsExportAssignment_7_2"
    // InternalVueTxt.g:3896:1: rule__Vue__FormatsExportAssignment_7_2 : ( ruleFormatExport ) ;
    public final void rule__Vue__FormatsExportAssignment_7_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3900:1: ( ( ruleFormatExport ) )
            // InternalVueTxt.g:3901:2: ( ruleFormatExport )
            {
            // InternalVueTxt.g:3901:2: ( ruleFormatExport )
            // InternalVueTxt.g:3902:3: ruleFormatExport
            {
             before(grammarAccess.getVueAccess().getFormatsExportFormatExportParserRuleCall_7_2_0()); 
            pushFollow(FOLLOW_2);
            ruleFormatExport();

            state._fsp--;

             after(grammarAccess.getVueAccess().getFormatsExportFormatExportParserRuleCall_7_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Vue__FormatsExportAssignment_7_2"


    // $ANTLR start "rule__RequeteSeuil__NomAssignment_1"
    // InternalVueTxt.g:3911:1: rule__RequeteSeuil__NomAssignment_1 : ( RULE_ID ) ;
    public final void rule__RequeteSeuil__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3915:1: ( ( RULE_ID ) )
            // InternalVueTxt.g:3916:2: ( RULE_ID )
            {
            // InternalVueTxt.g:3916:2: ( RULE_ID )
            // InternalVueTxt.g:3917:3: RULE_ID
            {
             before(grammarAccess.getRequeteSeuilAccess().getNomIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteSeuilAccess().getNomIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__NomAssignment_1"


    // $ANTLR start "rule__RequeteSeuil__SourceAssignment_2"
    // InternalVueTxt.g:3926:1: rule__RequeteSeuil__SourceAssignment_2 : ( ruleSourceNote ) ;
    public final void rule__RequeteSeuil__SourceAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3930:1: ( ( ruleSourceNote ) )
            // InternalVueTxt.g:3931:2: ( ruleSourceNote )
            {
            // InternalVueTxt.g:3931:2: ( ruleSourceNote )
            // InternalVueTxt.g:3932:3: ruleSourceNote
            {
             before(grammarAccess.getRequeteSeuilAccess().getSourceSourceNoteEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleSourceNote();

            state._fsp--;

             after(grammarAccess.getRequeteSeuilAccess().getSourceSourceNoteEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__SourceAssignment_2"


    // $ANTLR start "rule__RequeteSeuil__ComparateurAssignment_3"
    // InternalVueTxt.g:3941:1: rule__RequeteSeuil__ComparateurAssignment_3 : ( ruleComparateur ) ;
    public final void rule__RequeteSeuil__ComparateurAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3945:1: ( ( ruleComparateur ) )
            // InternalVueTxt.g:3946:2: ( ruleComparateur )
            {
            // InternalVueTxt.g:3946:2: ( ruleComparateur )
            // InternalVueTxt.g:3947:3: ruleComparateur
            {
             before(grammarAccess.getRequeteSeuilAccess().getComparateurComparateurEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleComparateur();

            state._fsp--;

             after(grammarAccess.getRequeteSeuilAccess().getComparateurComparateurEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__ComparateurAssignment_3"


    // $ANTLR start "rule__RequeteSeuil__SeuilAssignment_4"
    // InternalVueTxt.g:3956:1: rule__RequeteSeuil__SeuilAssignment_4 : ( ruleNombre ) ;
    public final void rule__RequeteSeuil__SeuilAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3960:1: ( ( ruleNombre ) )
            // InternalVueTxt.g:3961:2: ( ruleNombre )
            {
            // InternalVueTxt.g:3961:2: ( ruleNombre )
            // InternalVueTxt.g:3962:3: ruleNombre
            {
             before(grammarAccess.getRequeteSeuilAccess().getSeuilNombreParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getRequeteSeuilAccess().getSeuilNombreParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteSeuil__SeuilAssignment_4"


    // $ANTLR start "rule__RequeteEcartMoyenne__NomAssignment_1"
    // InternalVueTxt.g:3971:1: rule__RequeteEcartMoyenne__NomAssignment_1 : ( RULE_ID ) ;
    public final void rule__RequeteEcartMoyenne__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3975:1: ( ( RULE_ID ) )
            // InternalVueTxt.g:3976:2: ( RULE_ID )
            {
            // InternalVueTxt.g:3976:2: ( RULE_ID )
            // InternalVueTxt.g:3977:3: RULE_ID
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getNomIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteEcartMoyenneAccess().getNomIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__NomAssignment_1"


    // $ANTLR start "rule__RequeteEcartMoyenne__SourceAssignment_2"
    // InternalVueTxt.g:3986:1: rule__RequeteEcartMoyenne__SourceAssignment_2 : ( ruleSourceNote ) ;
    public final void rule__RequeteEcartMoyenne__SourceAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:3990:1: ( ( ruleSourceNote ) )
            // InternalVueTxt.g:3991:2: ( ruleSourceNote )
            {
            // InternalVueTxt.g:3991:2: ( ruleSourceNote )
            // InternalVueTxt.g:3992:3: ruleSourceNote
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getSourceSourceNoteEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleSourceNote();

            state._fsp--;

             after(grammarAccess.getRequeteEcartMoyenneAccess().getSourceSourceNoteEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__SourceAssignment_2"


    // $ANTLR start "rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1"
    // InternalVueTxt.g:4001:1: rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1 : ( ruleNombre ) ;
    public final void rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4005:1: ( ( ruleNombre ) )
            // InternalVueTxt.g:4006:2: ( ruleNombre )
            {
            // InternalVueTxt.g:4006:2: ( ruleNombre )
            // InternalVueTxt.g:4007:3: ruleNombre
            {
             before(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleEcartTypeNombreParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleEcartTypeNombreParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteEcartMoyenne__MultipleEcartTypeAssignment_3_1"


    // $ANTLR start "rule__RequeteGroupe__NomAssignment_1"
    // InternalVueTxt.g:4016:1: rule__RequeteGroupe__NomAssignment_1 : ( RULE_ID ) ;
    public final void rule__RequeteGroupe__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4020:1: ( ( RULE_ID ) )
            // InternalVueTxt.g:4021:2: ( RULE_ID )
            {
            // InternalVueTxt.g:4021:2: ( RULE_ID )
            // InternalVueTxt.g:4022:3: RULE_ID
            {
             before(grammarAccess.getRequeteGroupeAccess().getNomIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteGroupeAccess().getNomIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__NomAssignment_1"


    // $ANTLR start "rule__RequeteGroupe__GroupeAssignment_2"
    // InternalVueTxt.g:4031:1: rule__RequeteGroupe__GroupeAssignment_2 : ( ( RULE_STRING ) ) ;
    public final void rule__RequeteGroupe__GroupeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4035:1: ( ( ( RULE_STRING ) ) )
            // InternalVueTxt.g:4036:2: ( ( RULE_STRING ) )
            {
            // InternalVueTxt.g:4036:2: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4037:3: ( RULE_STRING )
            {
             before(grammarAccess.getRequeteGroupeAccess().getGroupeGroupeCrossReference_2_0()); 
            // InternalVueTxt.g:4038:3: ( RULE_STRING )
            // InternalVueTxt.g:4039:4: RULE_STRING
            {
             before(grammarAccess.getRequeteGroupeAccess().getGroupeGroupeSTRINGTerminalRuleCall_2_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getRequeteGroupeAccess().getGroupeGroupeSTRINGTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getRequeteGroupeAccess().getGroupeGroupeCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteGroupe__GroupeAssignment_2"


    // $ANTLR start "rule__RequeteAbsence__NomAssignment_1"
    // InternalVueTxt.g:4050:1: rule__RequeteAbsence__NomAssignment_1 : ( RULE_ID ) ;
    public final void rule__RequeteAbsence__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4054:1: ( ( RULE_ID ) )
            // InternalVueTxt.g:4055:2: ( RULE_ID )
            {
            // InternalVueTxt.g:4055:2: ( RULE_ID )
            // InternalVueTxt.g:4056:3: RULE_ID
            {
             before(grammarAccess.getRequeteAbsenceAccess().getNomIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteAbsenceAccess().getNomIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__NomAssignment_1"


    // $ANTLR start "rule__RequeteAbsence__AbsenceAssignment_2"
    // InternalVueTxt.g:4065:1: rule__RequeteAbsence__AbsenceAssignment_2 : ( ruleAbsence ) ;
    public final void rule__RequeteAbsence__AbsenceAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4069:1: ( ( ruleAbsence ) )
            // InternalVueTxt.g:4070:2: ( ruleAbsence )
            {
            // InternalVueTxt.g:4070:2: ( ruleAbsence )
            // InternalVueTxt.g:4071:3: ruleAbsence
            {
             before(grammarAccess.getRequeteAbsenceAccess().getAbsenceAbsenceEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleAbsence();

            state._fsp--;

             after(grammarAccess.getRequeteAbsenceAccess().getAbsenceAbsenceEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteAbsence__AbsenceAssignment_2"


    // $ANTLR start "rule__RequeteComposee__NomAssignment_1"
    // InternalVueTxt.g:4080:1: rule__RequeteComposee__NomAssignment_1 : ( RULE_ID ) ;
    public final void rule__RequeteComposee__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4084:1: ( ( RULE_ID ) )
            // InternalVueTxt.g:4085:2: ( RULE_ID )
            {
            // InternalVueTxt.g:4085:2: ( RULE_ID )
            // InternalVueTxt.g:4086:3: RULE_ID
            {
             before(grammarAccess.getRequeteComposeeAccess().getNomIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getNomIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__NomAssignment_1"


    // $ANTLR start "rule__RequeteComposee__OperateurAssignment_2"
    // InternalVueTxt.g:4095:1: rule__RequeteComposee__OperateurAssignment_2 : ( ruleOperateurLogique ) ;
    public final void rule__RequeteComposee__OperateurAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4099:1: ( ( ruleOperateurLogique ) )
            // InternalVueTxt.g:4100:2: ( ruleOperateurLogique )
            {
            // InternalVueTxt.g:4100:2: ( ruleOperateurLogique )
            // InternalVueTxt.g:4101:3: ruleOperateurLogique
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperateurOperateurLogiqueEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleOperateurLogique();

            state._fsp--;

             after(grammarAccess.getRequeteComposeeAccess().getOperateurOperateurLogiqueEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__OperateurAssignment_2"


    // $ANTLR start "rule__RequeteComposee__OperandesAssignment_4"
    // InternalVueTxt.g:4110:1: rule__RequeteComposee__OperandesAssignment_4 : ( ( RULE_ID ) ) ;
    public final void rule__RequeteComposee__OperandesAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4114:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4115:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4115:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4116:3: ( RULE_ID )
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_4_0()); 
            // InternalVueTxt.g:4117:3: ( RULE_ID )
            // InternalVueTxt.g:4118:4: RULE_ID
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteIDTerminalRuleCall_4_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteIDTerminalRuleCall_4_0_1()); 

            }

             after(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__OperandesAssignment_4"


    // $ANTLR start "rule__RequeteComposee__OperandesAssignment_5_1"
    // InternalVueTxt.g:4129:1: rule__RequeteComposee__OperandesAssignment_5_1 : ( ( RULE_ID ) ) ;
    public final void rule__RequeteComposee__OperandesAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4133:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4134:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4134:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4135:3: ( RULE_ID )
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_5_1_0()); 
            // InternalVueTxt.g:4136:3: ( RULE_ID )
            // InternalVueTxt.g:4137:4: RULE_ID
            {
             before(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteIDTerminalRuleCall_5_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteIDTerminalRuleCall_5_1_0_1()); 

            }

             after(grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RequeteComposee__OperandesAssignment_5_1"


    // $ANTLR start "rule__MiseEnEvidence__RequeteAssignment_1"
    // InternalVueTxt.g:4148:1: rule__MiseEnEvidence__RequeteAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__MiseEnEvidence__RequeteAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4152:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4153:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4153:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4154:3: ( RULE_ID )
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getRequeteRequeteCrossReference_1_0()); 
            // InternalVueTxt.g:4155:3: ( RULE_ID )
            // InternalVueTxt.g:4156:4: RULE_ID
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getRequeteRequeteIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getMiseEnEvidenceAccess().getRequeteRequeteIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getMiseEnEvidenceAccess().getRequeteRequeteCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__RequeteAssignment_1"


    // $ANTLR start "rule__MiseEnEvidence__CouleurAssignment_3"
    // InternalVueTxt.g:4167:1: rule__MiseEnEvidence__CouleurAssignment_3 : ( ruleCouleur ) ;
    public final void rule__MiseEnEvidence__CouleurAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4171:1: ( ( ruleCouleur ) )
            // InternalVueTxt.g:4172:2: ( ruleCouleur )
            {
            // InternalVueTxt.g:4172:2: ( ruleCouleur )
            // InternalVueTxt.g:4173:3: ruleCouleur
            {
             before(grammarAccess.getMiseEnEvidenceAccess().getCouleurCouleurEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleCouleur();

            state._fsp--;

             after(grammarAccess.getMiseEnEvidenceAccess().getCouleurCouleurEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MiseEnEvidence__CouleurAssignment_3"


    // $ANTLR start "rule__Histogramme__TitreAssignment_1"
    // InternalVueTxt.g:4182:1: rule__Histogramme__TitreAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Histogramme__TitreAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4186:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4187:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4187:2: ( RULE_STRING )
            // InternalVueTxt.g:4188:3: RULE_STRING
            {
             before(grammarAccess.getHistogrammeAccess().getTitreSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getTitreSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__TitreAssignment_1"


    // $ANTLR start "rule__Histogramme__SourceAssignment_3"
    // InternalVueTxt.g:4197:1: rule__Histogramme__SourceAssignment_3 : ( ruleSourceNote ) ;
    public final void rule__Histogramme__SourceAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4201:1: ( ( ruleSourceNote ) )
            // InternalVueTxt.g:4202:2: ( ruleSourceNote )
            {
            // InternalVueTxt.g:4202:2: ( ruleSourceNote )
            // InternalVueTxt.g:4203:3: ruleSourceNote
            {
             before(grammarAccess.getHistogrammeAccess().getSourceSourceNoteEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleSourceNote();

            state._fsp--;

             after(grammarAccess.getHistogrammeAccess().getSourceSourceNoteEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__SourceAssignment_3"


    // $ANTLR start "rule__Histogramme__FichierSortieAssignment_5"
    // InternalVueTxt.g:4212:1: rule__Histogramme__FichierSortieAssignment_5 : ( RULE_STRING ) ;
    public final void rule__Histogramme__FichierSortieAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4216:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4217:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4217:2: ( RULE_STRING )
            // InternalVueTxt.g:4218:3: RULE_STRING
            {
             before(grammarAccess.getHistogrammeAccess().getFichierSortieSTRINGTerminalRuleCall_5_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getFichierSortieSTRINGTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__FichierSortieAssignment_5"


    // $ANTLR start "rule__Histogramme__FiltreAssignment_6_1"
    // InternalVueTxt.g:4227:1: rule__Histogramme__FiltreAssignment_6_1 : ( ( RULE_ID ) ) ;
    public final void rule__Histogramme__FiltreAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4231:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4232:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4232:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4233:3: ( RULE_ID )
            {
             before(grammarAccess.getHistogrammeAccess().getFiltreRequeteCrossReference_6_1_0()); 
            // InternalVueTxt.g:4234:3: ( RULE_ID )
            // InternalVueTxt.g:4235:4: RULE_ID
            {
             before(grammarAccess.getHistogrammeAccess().getFiltreRequeteIDTerminalRuleCall_6_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getFiltreRequeteIDTerminalRuleCall_6_1_0_1()); 

            }

             after(grammarAccess.getHistogrammeAccess().getFiltreRequeteCrossReference_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__FiltreAssignment_6_1"


    // $ANTLR start "rule__Histogramme__LargeurIntervalleAssignment_8"
    // InternalVueTxt.g:4246:1: rule__Histogramme__LargeurIntervalleAssignment_8 : ( ruleNombre ) ;
    public final void rule__Histogramme__LargeurIntervalleAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4250:1: ( ( ruleNombre ) )
            // InternalVueTxt.g:4251:2: ( ruleNombre )
            {
            // InternalVueTxt.g:4251:2: ( ruleNombre )
            // InternalVueTxt.g:4252:3: ruleNombre
            {
             before(grammarAccess.getHistogrammeAccess().getLargeurIntervalleNombreParserRuleCall_8_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getHistogrammeAccess().getLargeurIntervalleNombreParserRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__LargeurIntervalleAssignment_8"


    // $ANTLR start "rule__Histogramme__CategorieDecoupageAssignment_9_1"
    // InternalVueTxt.g:4261:1: rule__Histogramme__CategorieDecoupageAssignment_9_1 : ( RULE_STRING ) ;
    public final void rule__Histogramme__CategorieDecoupageAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4265:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4266:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4266:2: ( RULE_STRING )
            // InternalVueTxt.g:4267:3: RULE_STRING
            {
             before(grammarAccess.getHistogrammeAccess().getCategorieDecoupageSTRINGTerminalRuleCall_9_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getHistogrammeAccess().getCategorieDecoupageSTRINGTerminalRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Histogramme__CategorieDecoupageAssignment_9_1"


    // $ANTLR start "rule__Secteurs__TitreAssignment_1"
    // InternalVueTxt.g:4276:1: rule__Secteurs__TitreAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Secteurs__TitreAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4280:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4281:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4281:2: ( RULE_STRING )
            // InternalVueTxt.g:4282:3: RULE_STRING
            {
             before(grammarAccess.getSecteursAccess().getTitreSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getTitreSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__TitreAssignment_1"


    // $ANTLR start "rule__Secteurs__SourceAssignment_3"
    // InternalVueTxt.g:4291:1: rule__Secteurs__SourceAssignment_3 : ( ruleSourceNote ) ;
    public final void rule__Secteurs__SourceAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4295:1: ( ( ruleSourceNote ) )
            // InternalVueTxt.g:4296:2: ( ruleSourceNote )
            {
            // InternalVueTxt.g:4296:2: ( ruleSourceNote )
            // InternalVueTxt.g:4297:3: ruleSourceNote
            {
             before(grammarAccess.getSecteursAccess().getSourceSourceNoteEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleSourceNote();

            state._fsp--;

             after(grammarAccess.getSecteursAccess().getSourceSourceNoteEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__SourceAssignment_3"


    // $ANTLR start "rule__Secteurs__FichierSortieAssignment_5"
    // InternalVueTxt.g:4306:1: rule__Secteurs__FichierSortieAssignment_5 : ( RULE_STRING ) ;
    public final void rule__Secteurs__FichierSortieAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4310:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4311:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4311:2: ( RULE_STRING )
            // InternalVueTxt.g:4312:3: RULE_STRING
            {
             before(grammarAccess.getSecteursAccess().getFichierSortieSTRINGTerminalRuleCall_5_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getFichierSortieSTRINGTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__FichierSortieAssignment_5"


    // $ANTLR start "rule__Secteurs__FiltreAssignment_6_1"
    // InternalVueTxt.g:4321:1: rule__Secteurs__FiltreAssignment_6_1 : ( ( RULE_ID ) ) ;
    public final void rule__Secteurs__FiltreAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4325:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4326:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4326:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4327:3: ( RULE_ID )
            {
             before(grammarAccess.getSecteursAccess().getFiltreRequeteCrossReference_6_1_0()); 
            // InternalVueTxt.g:4328:3: ( RULE_ID )
            // InternalVueTxt.g:4329:4: RULE_ID
            {
             before(grammarAccess.getSecteursAccess().getFiltreRequeteIDTerminalRuleCall_6_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSecteursAccess().getFiltreRequeteIDTerminalRuleCall_6_1_0_1()); 

            }

             after(grammarAccess.getSecteursAccess().getFiltreRequeteCrossReference_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__FiltreAssignment_6_1"


    // $ANTLR start "rule__Secteurs__SeuilReussiteAssignment_8"
    // InternalVueTxt.g:4340:1: rule__Secteurs__SeuilReussiteAssignment_8 : ( ruleNombre ) ;
    public final void rule__Secteurs__SeuilReussiteAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4344:1: ( ( ruleNombre ) )
            // InternalVueTxt.g:4345:2: ( ruleNombre )
            {
            // InternalVueTxt.g:4345:2: ( ruleNombre )
            // InternalVueTxt.g:4346:3: ruleNombre
            {
             before(grammarAccess.getSecteursAccess().getSeuilReussiteNombreParserRuleCall_8_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getSecteursAccess().getSeuilReussiteNombreParserRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Secteurs__SeuilReussiteAssignment_8"


    // $ANTLR start "rule__FormatExport__NomAssignment_1"
    // InternalVueTxt.g:4355:1: rule__FormatExport__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__FormatExport__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4359:1: ( ( ruleEString ) )
            // InternalVueTxt.g:4360:2: ( ruleEString )
            {
            // InternalVueTxt.g:4360:2: ( ruleEString )
            // InternalVueTxt.g:4361:3: ruleEString
            {
             before(grammarAccess.getFormatExportAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getFormatExportAccess().getNomEStringParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__NomAssignment_1"


    // $ANTLR start "rule__FormatExport__FichierSortieAssignment_3"
    // InternalVueTxt.g:4370:1: rule__FormatExport__FichierSortieAssignment_3 : ( RULE_STRING ) ;
    public final void rule__FormatExport__FichierSortieAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4374:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4375:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4375:2: ( RULE_STRING )
            // InternalVueTxt.g:4376:3: RULE_STRING
            {
             before(grammarAccess.getFormatExportAccess().getFichierSortieSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getFichierSortieSTRINGTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__FichierSortieAssignment_3"


    // $ANTLR start "rule__FormatExport__SeparateurAssignment_5"
    // InternalVueTxt.g:4385:1: rule__FormatExport__SeparateurAssignment_5 : ( RULE_STRING ) ;
    public final void rule__FormatExport__SeparateurAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4389:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4390:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4390:2: ( RULE_STRING )
            // InternalVueTxt.g:4391:3: RULE_STRING
            {
             before(grammarAccess.getFormatExportAccess().getSeparateurSTRINGTerminalRuleCall_5_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getSeparateurSTRINGTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__SeparateurAssignment_5"


    // $ANTLR start "rule__FormatExport__EnTeteAssignment_7"
    // InternalVueTxt.g:4400:1: rule__FormatExport__EnTeteAssignment_7 : ( ruleEBoolean ) ;
    public final void rule__FormatExport__EnTeteAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4404:1: ( ( ruleEBoolean ) )
            // InternalVueTxt.g:4405:2: ( ruleEBoolean )
            {
            // InternalVueTxt.g:4405:2: ( ruleEBoolean )
            // InternalVueTxt.g:4406:3: ruleEBoolean
            {
             before(grammarAccess.getFormatExportAccess().getEnTeteEBooleanParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleEBoolean();

            state._fsp--;

             after(grammarAccess.getFormatExportAccess().getEnTeteEBooleanParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__EnTeteAssignment_7"


    // $ANTLR start "rule__FormatExport__SourceAssignment_9"
    // InternalVueTxt.g:4415:1: rule__FormatExport__SourceAssignment_9 : ( ruleSourceNote ) ;
    public final void rule__FormatExport__SourceAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4419:1: ( ( ruleSourceNote ) )
            // InternalVueTxt.g:4420:2: ( ruleSourceNote )
            {
            // InternalVueTxt.g:4420:2: ( ruleSourceNote )
            // InternalVueTxt.g:4421:3: ruleSourceNote
            {
             before(grammarAccess.getFormatExportAccess().getSourceSourceNoteEnumRuleCall_9_0()); 
            pushFollow(FOLLOW_2);
            ruleSourceNote();

            state._fsp--;

             after(grammarAccess.getFormatExportAccess().getSourceSourceNoteEnumRuleCall_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__SourceAssignment_9"


    // $ANTLR start "rule__FormatExport__FiltreAssignment_10_1"
    // InternalVueTxt.g:4430:1: rule__FormatExport__FiltreAssignment_10_1 : ( ( RULE_ID ) ) ;
    public final void rule__FormatExport__FiltreAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4434:1: ( ( ( RULE_ID ) ) )
            // InternalVueTxt.g:4435:2: ( ( RULE_ID ) )
            {
            // InternalVueTxt.g:4435:2: ( ( RULE_ID ) )
            // InternalVueTxt.g:4436:3: ( RULE_ID )
            {
             before(grammarAccess.getFormatExportAccess().getFiltreRequeteCrossReference_10_1_0()); 
            // InternalVueTxt.g:4437:3: ( RULE_ID )
            // InternalVueTxt.g:4438:4: RULE_ID
            {
             before(grammarAccess.getFormatExportAccess().getFiltreRequeteIDTerminalRuleCall_10_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getFormatExportAccess().getFiltreRequeteIDTerminalRuleCall_10_1_0_1()); 

            }

             after(grammarAccess.getFormatExportAccess().getFiltreRequeteCrossReference_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__FiltreAssignment_10_1"


    // $ANTLR start "rule__FormatExport__ColonnesAssignment_13"
    // InternalVueTxt.g:4449:1: rule__FormatExport__ColonnesAssignment_13 : ( ruleColonneExport ) ;
    public final void rule__FormatExport__ColonnesAssignment_13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4453:1: ( ( ruleColonneExport ) )
            // InternalVueTxt.g:4454:2: ( ruleColonneExport )
            {
            // InternalVueTxt.g:4454:2: ( ruleColonneExport )
            // InternalVueTxt.g:4455:3: ruleColonneExport
            {
             before(grammarAccess.getFormatExportAccess().getColonnesColonneExportParserRuleCall_13_0()); 
            pushFollow(FOLLOW_2);
            ruleColonneExport();

            state._fsp--;

             after(grammarAccess.getFormatExportAccess().getColonnesColonneExportParserRuleCall_13_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatExport__ColonnesAssignment_13"


    // $ANTLR start "rule__ColonneExport__EnTeteAssignment_1"
    // InternalVueTxt.g:4464:1: rule__ColonneExport__EnTeteAssignment_1 : ( RULE_STRING ) ;
    public final void rule__ColonneExport__EnTeteAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4468:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4469:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4469:2: ( RULE_STRING )
            // InternalVueTxt.g:4470:3: RULE_STRING
            {
             before(grammarAccess.getColonneExportAccess().getEnTeteSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getEnTeteSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__EnTeteAssignment_1"


    // $ANTLR start "rule__ColonneExport__TypeAssignment_3"
    // InternalVueTxt.g:4479:1: rule__ColonneExport__TypeAssignment_3 : ( ruleTypeColonne ) ;
    public final void rule__ColonneExport__TypeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4483:1: ( ( ruleTypeColonne ) )
            // InternalVueTxt.g:4484:2: ( ruleTypeColonne )
            {
            // InternalVueTxt.g:4484:2: ( ruleTypeColonne )
            // InternalVueTxt.g:4485:3: ruleTypeColonne
            {
             before(grammarAccess.getColonneExportAccess().getTypeTypeColonneEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleTypeColonne();

            state._fsp--;

             after(grammarAccess.getColonneExportAccess().getTypeTypeColonneEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__TypeAssignment_3"


    // $ANTLR start "rule__ColonneExport__ValeurAssignment_4_1"
    // InternalVueTxt.g:4494:1: rule__ColonneExport__ValeurAssignment_4_1 : ( RULE_STRING ) ;
    public final void rule__ColonneExport__ValeurAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4498:1: ( ( RULE_STRING ) )
            // InternalVueTxt.g:4499:2: ( RULE_STRING )
            {
            // InternalVueTxt.g:4499:2: ( RULE_STRING )
            // InternalVueTxt.g:4500:3: RULE_STRING
            {
             before(grammarAccess.getColonneExportAccess().getValeurSTRINGTerminalRuleCall_4_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getValeurSTRINGTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__ValeurAssignment_4_1"


    // $ANTLR start "rule__ColonneExport__NormaliserAssignment_5"
    // InternalVueTxt.g:4509:1: rule__ColonneExport__NormaliserAssignment_5 : ( ( 'normaliser' ) ) ;
    public final void rule__ColonneExport__NormaliserAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalVueTxt.g:4513:1: ( ( ( 'normaliser' ) ) )
            // InternalVueTxt.g:4514:2: ( ( 'normaliser' ) )
            {
            // InternalVueTxt.g:4514:2: ( ( 'normaliser' ) )
            // InternalVueTxt.g:4515:3: ( 'normaliser' )
            {
             before(grammarAccess.getColonneExportAccess().getNormaliserNormaliserKeyword_5_0()); 
            // InternalVueTxt.g:4516:3: ( 'normaliser' )
            // InternalVueTxt.g:4517:4: 'normaliser'
            {
             before(grammarAccess.getColonneExportAccess().getNormaliserNormaliserKeyword_5_0()); 
            match(input,73,FOLLOW_2); 
             after(grammarAccess.getColonneExportAccess().getNormaliserNormaliserKeyword_5_0()); 

            }

             after(grammarAccess.getColonneExportAccess().getNormaliserNormaliserKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColonneExport__NormaliserAssignment_5"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000720000000000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0005880500000000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0005800500000002L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0040080000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0040000000000002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x4100080000000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x4100000000000002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000080000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000001L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000006000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x00000000000F8000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000000040L,0x0000000000000080L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000007000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0008000000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0020000000000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0010000000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0020000000000002L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0080000000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x000000000FC00000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0200000000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0400000000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x1800000000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x2000000000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x9000000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000004L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x1000000000000000L,0x0000000000000008L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000010L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000020L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000FF0000000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000240L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000100L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000000000040L});

}