package fr.n7.evaluation.grille.xtext.ide.contentassist.antlr.internal;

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
import fr.n7.evaluation.grille.xtext.services.GrilleTxtGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalGrilleTxtParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'grille'", "'noteMax'", "'epreuve'", "'rubriques'", "'{'", "'}'", "'metaDonnees'", "'echelles'", "'='", "'rubrique'", "'coefficient'", "'critere'", "'echelle'", "'script'", "'trace'", "'regle'", "'booleenne'", "'vrai'", "'faux'", "'enumeree'", "','", "'intervalle'", "'min'", "'max'", "'-'", "'.'", "'automatique'", "'naAutorise'"
    };
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__37=37;
    public static final int T__16=16;
    public static final int T__38=38;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=5;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalGrilleTxtParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalGrilleTxtParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalGrilleTxtParser.tokenNames; }
    public String getGrammarFileName() { return "InternalGrilleTxt.g"; }


    	private GrilleTxtGrammarAccess grammarAccess;

    	public void setGrammarAccess(GrilleTxtGrammarAccess grammarAccess) {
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



    // $ANTLR start "entryRuleGrille"
    // InternalGrilleTxt.g:53:1: entryRuleGrille : ruleGrille EOF ;
    public final void entryRuleGrille() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:54:1: ( ruleGrille EOF )
            // InternalGrilleTxt.g:55:1: ruleGrille EOF
            {
             before(grammarAccess.getGrilleRule()); 
            pushFollow(FOLLOW_1);
            ruleGrille();

            state._fsp--;

             after(grammarAccess.getGrilleRule()); 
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
    // $ANTLR end "entryRuleGrille"


    // $ANTLR start "ruleGrille"
    // InternalGrilleTxt.g:62:1: ruleGrille : ( ( rule__Grille__Group__0 ) ) ;
    public final void ruleGrille() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:66:2: ( ( ( rule__Grille__Group__0 ) ) )
            // InternalGrilleTxt.g:67:2: ( ( rule__Grille__Group__0 ) )
            {
            // InternalGrilleTxt.g:67:2: ( ( rule__Grille__Group__0 ) )
            // InternalGrilleTxt.g:68:3: ( rule__Grille__Group__0 )
            {
             before(grammarAccess.getGrilleAccess().getGroup()); 
            // InternalGrilleTxt.g:69:3: ( rule__Grille__Group__0 )
            // InternalGrilleTxt.g:69:4: rule__Grille__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Grille__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getGrilleAccess().getGroup()); 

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
    // $ANTLR end "ruleGrille"


    // $ANTLR start "entryRuleMetaDonnee"
    // InternalGrilleTxt.g:78:1: entryRuleMetaDonnee : ruleMetaDonnee EOF ;
    public final void entryRuleMetaDonnee() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:79:1: ( ruleMetaDonnee EOF )
            // InternalGrilleTxt.g:80:1: ruleMetaDonnee EOF
            {
             before(grammarAccess.getMetaDonneeRule()); 
            pushFollow(FOLLOW_1);
            ruleMetaDonnee();

            state._fsp--;

             after(grammarAccess.getMetaDonneeRule()); 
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
    // $ANTLR end "entryRuleMetaDonnee"


    // $ANTLR start "ruleMetaDonnee"
    // InternalGrilleTxt.g:87:1: ruleMetaDonnee : ( ( rule__MetaDonnee__Group__0 ) ) ;
    public final void ruleMetaDonnee() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:91:2: ( ( ( rule__MetaDonnee__Group__0 ) ) )
            // InternalGrilleTxt.g:92:2: ( ( rule__MetaDonnee__Group__0 ) )
            {
            // InternalGrilleTxt.g:92:2: ( ( rule__MetaDonnee__Group__0 ) )
            // InternalGrilleTxt.g:93:3: ( rule__MetaDonnee__Group__0 )
            {
             before(grammarAccess.getMetaDonneeAccess().getGroup()); 
            // InternalGrilleTxt.g:94:3: ( rule__MetaDonnee__Group__0 )
            // InternalGrilleTxt.g:94:4: rule__MetaDonnee__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__MetaDonnee__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getMetaDonneeAccess().getGroup()); 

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
    // $ANTLR end "ruleMetaDonnee"


    // $ANTLR start "entryRuleRubrique"
    // InternalGrilleTxt.g:103:1: entryRuleRubrique : ruleRubrique EOF ;
    public final void entryRuleRubrique() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:104:1: ( ruleRubrique EOF )
            // InternalGrilleTxt.g:105:1: ruleRubrique EOF
            {
             before(grammarAccess.getRubriqueRule()); 
            pushFollow(FOLLOW_1);
            ruleRubrique();

            state._fsp--;

             after(grammarAccess.getRubriqueRule()); 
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
    // $ANTLR end "entryRuleRubrique"


    // $ANTLR start "ruleRubrique"
    // InternalGrilleTxt.g:112:1: ruleRubrique : ( ( rule__Rubrique__Group__0 ) ) ;
    public final void ruleRubrique() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:116:2: ( ( ( rule__Rubrique__Group__0 ) ) )
            // InternalGrilleTxt.g:117:2: ( ( rule__Rubrique__Group__0 ) )
            {
            // InternalGrilleTxt.g:117:2: ( ( rule__Rubrique__Group__0 ) )
            // InternalGrilleTxt.g:118:3: ( rule__Rubrique__Group__0 )
            {
             before(grammarAccess.getRubriqueAccess().getGroup()); 
            // InternalGrilleTxt.g:119:3: ( rule__Rubrique__Group__0 )
            // InternalGrilleTxt.g:119:4: rule__Rubrique__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRubriqueAccess().getGroup()); 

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
    // $ANTLR end "ruleRubrique"


    // $ANTLR start "entryRuleCritere"
    // InternalGrilleTxt.g:128:1: entryRuleCritere : ruleCritere EOF ;
    public final void entryRuleCritere() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:129:1: ( ruleCritere EOF )
            // InternalGrilleTxt.g:130:1: ruleCritere EOF
            {
             before(grammarAccess.getCritereRule()); 
            pushFollow(FOLLOW_1);
            ruleCritere();

            state._fsp--;

             after(grammarAccess.getCritereRule()); 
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
    // $ANTLR end "entryRuleCritere"


    // $ANTLR start "ruleCritere"
    // InternalGrilleTxt.g:137:1: ruleCritere : ( ( rule__Critere__Group__0 ) ) ;
    public final void ruleCritere() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:141:2: ( ( ( rule__Critere__Group__0 ) ) )
            // InternalGrilleTxt.g:142:2: ( ( rule__Critere__Group__0 ) )
            {
            // InternalGrilleTxt.g:142:2: ( ( rule__Critere__Group__0 ) )
            // InternalGrilleTxt.g:143:3: ( rule__Critere__Group__0 )
            {
             before(grammarAccess.getCritereAccess().getGroup()); 
            // InternalGrilleTxt.g:144:3: ( rule__Critere__Group__0 )
            // InternalGrilleTxt.g:144:4: rule__Critere__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Critere__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getGroup()); 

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
    // $ANTLR end "ruleCritere"


    // $ANTLR start "entryRuleEvaluationAutomatique"
    // InternalGrilleTxt.g:153:1: entryRuleEvaluationAutomatique : ruleEvaluationAutomatique EOF ;
    public final void entryRuleEvaluationAutomatique() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:154:1: ( ruleEvaluationAutomatique EOF )
            // InternalGrilleTxt.g:155:1: ruleEvaluationAutomatique EOF
            {
             before(grammarAccess.getEvaluationAutomatiqueRule()); 
            pushFollow(FOLLOW_1);
            ruleEvaluationAutomatique();

            state._fsp--;

             after(grammarAccess.getEvaluationAutomatiqueRule()); 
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
    // $ANTLR end "entryRuleEvaluationAutomatique"


    // $ANTLR start "ruleEvaluationAutomatique"
    // InternalGrilleTxt.g:162:1: ruleEvaluationAutomatique : ( ( rule__EvaluationAutomatique__Group__0 ) ) ;
    public final void ruleEvaluationAutomatique() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:166:2: ( ( ( rule__EvaluationAutomatique__Group__0 ) ) )
            // InternalGrilleTxt.g:167:2: ( ( rule__EvaluationAutomatique__Group__0 ) )
            {
            // InternalGrilleTxt.g:167:2: ( ( rule__EvaluationAutomatique__Group__0 ) )
            // InternalGrilleTxt.g:168:3: ( rule__EvaluationAutomatique__Group__0 )
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getGroup()); 
            // InternalGrilleTxt.g:169:3: ( rule__EvaluationAutomatique__Group__0 )
            // InternalGrilleTxt.g:169:4: rule__EvaluationAutomatique__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEvaluationAutomatiqueAccess().getGroup()); 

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
    // $ANTLR end "ruleEvaluationAutomatique"


    // $ANTLR start "entryRuleEchelle"
    // InternalGrilleTxt.g:178:1: entryRuleEchelle : ruleEchelle EOF ;
    public final void entryRuleEchelle() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:179:1: ( ruleEchelle EOF )
            // InternalGrilleTxt.g:180:1: ruleEchelle EOF
            {
             before(grammarAccess.getEchelleRule()); 
            pushFollow(FOLLOW_1);
            ruleEchelle();

            state._fsp--;

             after(grammarAccess.getEchelleRule()); 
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
    // $ANTLR end "entryRuleEchelle"


    // $ANTLR start "ruleEchelle"
    // InternalGrilleTxt.g:187:1: ruleEchelle : ( ( rule__Echelle__Alternatives ) ) ;
    public final void ruleEchelle() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:191:2: ( ( ( rule__Echelle__Alternatives ) ) )
            // InternalGrilleTxt.g:192:2: ( ( rule__Echelle__Alternatives ) )
            {
            // InternalGrilleTxt.g:192:2: ( ( rule__Echelle__Alternatives ) )
            // InternalGrilleTxt.g:193:3: ( rule__Echelle__Alternatives )
            {
             before(grammarAccess.getEchelleAccess().getAlternatives()); 
            // InternalGrilleTxt.g:194:3: ( rule__Echelle__Alternatives )
            // InternalGrilleTxt.g:194:4: rule__Echelle__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Echelle__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEchelleAccess().getAlternatives()); 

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
    // $ANTLR end "ruleEchelle"


    // $ANTLR start "entryRuleEchelleBooleenne"
    // InternalGrilleTxt.g:203:1: entryRuleEchelleBooleenne : ruleEchelleBooleenne EOF ;
    public final void entryRuleEchelleBooleenne() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:204:1: ( ruleEchelleBooleenne EOF )
            // InternalGrilleTxt.g:205:1: ruleEchelleBooleenne EOF
            {
             before(grammarAccess.getEchelleBooleenneRule()); 
            pushFollow(FOLLOW_1);
            ruleEchelleBooleenne();

            state._fsp--;

             after(grammarAccess.getEchelleBooleenneRule()); 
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
    // $ANTLR end "entryRuleEchelleBooleenne"


    // $ANTLR start "ruleEchelleBooleenne"
    // InternalGrilleTxt.g:212:1: ruleEchelleBooleenne : ( ( rule__EchelleBooleenne__Group__0 ) ) ;
    public final void ruleEchelleBooleenne() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:216:2: ( ( ( rule__EchelleBooleenne__Group__0 ) ) )
            // InternalGrilleTxt.g:217:2: ( ( rule__EchelleBooleenne__Group__0 ) )
            {
            // InternalGrilleTxt.g:217:2: ( ( rule__EchelleBooleenne__Group__0 ) )
            // InternalGrilleTxt.g:218:3: ( rule__EchelleBooleenne__Group__0 )
            {
             before(grammarAccess.getEchelleBooleenneAccess().getGroup()); 
            // InternalGrilleTxt.g:219:3: ( rule__EchelleBooleenne__Group__0 )
            // InternalGrilleTxt.g:219:4: rule__EchelleBooleenne__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEchelleBooleenneAccess().getGroup()); 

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
    // $ANTLR end "ruleEchelleBooleenne"


    // $ANTLR start "entryRuleEchelleEnumeree"
    // InternalGrilleTxt.g:228:1: entryRuleEchelleEnumeree : ruleEchelleEnumeree EOF ;
    public final void entryRuleEchelleEnumeree() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:229:1: ( ruleEchelleEnumeree EOF )
            // InternalGrilleTxt.g:230:1: ruleEchelleEnumeree EOF
            {
             before(grammarAccess.getEchelleEnumereeRule()); 
            pushFollow(FOLLOW_1);
            ruleEchelleEnumeree();

            state._fsp--;

             after(grammarAccess.getEchelleEnumereeRule()); 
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
    // $ANTLR end "entryRuleEchelleEnumeree"


    // $ANTLR start "ruleEchelleEnumeree"
    // InternalGrilleTxt.g:237:1: ruleEchelleEnumeree : ( ( rule__EchelleEnumeree__Group__0 ) ) ;
    public final void ruleEchelleEnumeree() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:241:2: ( ( ( rule__EchelleEnumeree__Group__0 ) ) )
            // InternalGrilleTxt.g:242:2: ( ( rule__EchelleEnumeree__Group__0 ) )
            {
            // InternalGrilleTxt.g:242:2: ( ( rule__EchelleEnumeree__Group__0 ) )
            // InternalGrilleTxt.g:243:3: ( rule__EchelleEnumeree__Group__0 )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getGroup()); 
            // InternalGrilleTxt.g:244:3: ( rule__EchelleEnumeree__Group__0 )
            // InternalGrilleTxt.g:244:4: rule__EchelleEnumeree__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEchelleEnumereeAccess().getGroup()); 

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
    // $ANTLR end "ruleEchelleEnumeree"


    // $ANTLR start "entryRuleEchelleIntervalle"
    // InternalGrilleTxt.g:253:1: entryRuleEchelleIntervalle : ruleEchelleIntervalle EOF ;
    public final void entryRuleEchelleIntervalle() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:254:1: ( ruleEchelleIntervalle EOF )
            // InternalGrilleTxt.g:255:1: ruleEchelleIntervalle EOF
            {
             before(grammarAccess.getEchelleIntervalleRule()); 
            pushFollow(FOLLOW_1);
            ruleEchelleIntervalle();

            state._fsp--;

             after(grammarAccess.getEchelleIntervalleRule()); 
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
    // $ANTLR end "entryRuleEchelleIntervalle"


    // $ANTLR start "ruleEchelleIntervalle"
    // InternalGrilleTxt.g:262:1: ruleEchelleIntervalle : ( ( rule__EchelleIntervalle__Group__0 ) ) ;
    public final void ruleEchelleIntervalle() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:266:2: ( ( ( rule__EchelleIntervalle__Group__0 ) ) )
            // InternalGrilleTxt.g:267:2: ( ( rule__EchelleIntervalle__Group__0 ) )
            {
            // InternalGrilleTxt.g:267:2: ( ( rule__EchelleIntervalle__Group__0 ) )
            // InternalGrilleTxt.g:268:3: ( rule__EchelleIntervalle__Group__0 )
            {
             before(grammarAccess.getEchelleIntervalleAccess().getGroup()); 
            // InternalGrilleTxt.g:269:3: ( rule__EchelleIntervalle__Group__0 )
            // InternalGrilleTxt.g:269:4: rule__EchelleIntervalle__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEchelleIntervalleAccess().getGroup()); 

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
    // $ANTLR end "ruleEchelleIntervalle"


    // $ANTLR start "entryRuleNiveau"
    // InternalGrilleTxt.g:278:1: entryRuleNiveau : ruleNiveau EOF ;
    public final void entryRuleNiveau() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:279:1: ( ruleNiveau EOF )
            // InternalGrilleTxt.g:280:1: ruleNiveau EOF
            {
             before(grammarAccess.getNiveauRule()); 
            pushFollow(FOLLOW_1);
            ruleNiveau();

            state._fsp--;

             after(grammarAccess.getNiveauRule()); 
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
    // $ANTLR end "entryRuleNiveau"


    // $ANTLR start "ruleNiveau"
    // InternalGrilleTxt.g:287:1: ruleNiveau : ( ( rule__Niveau__Group__0 ) ) ;
    public final void ruleNiveau() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:291:2: ( ( ( rule__Niveau__Group__0 ) ) )
            // InternalGrilleTxt.g:292:2: ( ( rule__Niveau__Group__0 ) )
            {
            // InternalGrilleTxt.g:292:2: ( ( rule__Niveau__Group__0 ) )
            // InternalGrilleTxt.g:293:3: ( rule__Niveau__Group__0 )
            {
             before(grammarAccess.getNiveauAccess().getGroup()); 
            // InternalGrilleTxt.g:294:3: ( rule__Niveau__Group__0 )
            // InternalGrilleTxt.g:294:4: rule__Niveau__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Niveau__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getNiveauAccess().getGroup()); 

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
    // $ANTLR end "ruleNiveau"


    // $ANTLR start "entryRuleEString"
    // InternalGrilleTxt.g:303:1: entryRuleEString : ruleEString EOF ;
    public final void entryRuleEString() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:304:1: ( ruleEString EOF )
            // InternalGrilleTxt.g:305:1: ruleEString EOF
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
    // InternalGrilleTxt.g:312:1: ruleEString : ( ( rule__EString__Alternatives ) ) ;
    public final void ruleEString() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:316:2: ( ( ( rule__EString__Alternatives ) ) )
            // InternalGrilleTxt.g:317:2: ( ( rule__EString__Alternatives ) )
            {
            // InternalGrilleTxt.g:317:2: ( ( rule__EString__Alternatives ) )
            // InternalGrilleTxt.g:318:3: ( rule__EString__Alternatives )
            {
             before(grammarAccess.getEStringAccess().getAlternatives()); 
            // InternalGrilleTxt.g:319:3: ( rule__EString__Alternatives )
            // InternalGrilleTxt.g:319:4: rule__EString__Alternatives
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


    // $ANTLR start "entryRuleNombre"
    // InternalGrilleTxt.g:328:1: entryRuleNombre : ruleNombre EOF ;
    public final void entryRuleNombre() throws RecognitionException {
        try {
            // InternalGrilleTxt.g:329:1: ( ruleNombre EOF )
            // InternalGrilleTxt.g:330:1: ruleNombre EOF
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
    // InternalGrilleTxt.g:337:1: ruleNombre : ( ( rule__Nombre__Group__0 ) ) ;
    public final void ruleNombre() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:341:2: ( ( ( rule__Nombre__Group__0 ) ) )
            // InternalGrilleTxt.g:342:2: ( ( rule__Nombre__Group__0 ) )
            {
            // InternalGrilleTxt.g:342:2: ( ( rule__Nombre__Group__0 ) )
            // InternalGrilleTxt.g:343:3: ( rule__Nombre__Group__0 )
            {
             before(grammarAccess.getNombreAccess().getGroup()); 
            // InternalGrilleTxt.g:344:3: ( rule__Nombre__Group__0 )
            // InternalGrilleTxt.g:344:4: rule__Nombre__Group__0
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


    // $ANTLR start "rule__Rubrique__Alternatives_5"
    // InternalGrilleTxt.g:352:1: rule__Rubrique__Alternatives_5 : ( ( ( rule__Rubrique__CriteresAssignment_5_0 ) ) | ( ( rule__Rubrique__SousRubriquesAssignment_5_1 ) ) );
    public final void rule__Rubrique__Alternatives_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:356:1: ( ( ( rule__Rubrique__CriteresAssignment_5_0 ) ) | ( ( rule__Rubrique__SousRubriquesAssignment_5_1 ) ) )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==22) ) {
                alt1=1;
            }
            else if ( (LA1_0==20) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalGrilleTxt.g:357:2: ( ( rule__Rubrique__CriteresAssignment_5_0 ) )
                    {
                    // InternalGrilleTxt.g:357:2: ( ( rule__Rubrique__CriteresAssignment_5_0 ) )
                    // InternalGrilleTxt.g:358:3: ( rule__Rubrique__CriteresAssignment_5_0 )
                    {
                     before(grammarAccess.getRubriqueAccess().getCriteresAssignment_5_0()); 
                    // InternalGrilleTxt.g:359:3: ( rule__Rubrique__CriteresAssignment_5_0 )
                    // InternalGrilleTxt.g:359:4: rule__Rubrique__CriteresAssignment_5_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Rubrique__CriteresAssignment_5_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getRubriqueAccess().getCriteresAssignment_5_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalGrilleTxt.g:363:2: ( ( rule__Rubrique__SousRubriquesAssignment_5_1 ) )
                    {
                    // InternalGrilleTxt.g:363:2: ( ( rule__Rubrique__SousRubriquesAssignment_5_1 ) )
                    // InternalGrilleTxt.g:364:3: ( rule__Rubrique__SousRubriquesAssignment_5_1 )
                    {
                     before(grammarAccess.getRubriqueAccess().getSousRubriquesAssignment_5_1()); 
                    // InternalGrilleTxt.g:365:3: ( rule__Rubrique__SousRubriquesAssignment_5_1 )
                    // InternalGrilleTxt.g:365:4: rule__Rubrique__SousRubriquesAssignment_5_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__Rubrique__SousRubriquesAssignment_5_1();

                    state._fsp--;


                    }

                     after(grammarAccess.getRubriqueAccess().getSousRubriquesAssignment_5_1()); 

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
    // $ANTLR end "rule__Rubrique__Alternatives_5"


    // $ANTLR start "rule__Echelle__Alternatives"
    // InternalGrilleTxt.g:373:1: rule__Echelle__Alternatives : ( ( ruleEchelleBooleenne ) | ( ruleEchelleEnumeree ) | ( ruleEchelleIntervalle ) );
    public final void rule__Echelle__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:377:1: ( ( ruleEchelleBooleenne ) | ( ruleEchelleEnumeree ) | ( ruleEchelleIntervalle ) )
            int alt2=3;
            switch ( input.LA(1) ) {
            case 27:
                {
                alt2=1;
                }
                break;
            case 30:
                {
                alt2=2;
                }
                break;
            case 32:
                {
                alt2=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalGrilleTxt.g:378:2: ( ruleEchelleBooleenne )
                    {
                    // InternalGrilleTxt.g:378:2: ( ruleEchelleBooleenne )
                    // InternalGrilleTxt.g:379:3: ruleEchelleBooleenne
                    {
                     before(grammarAccess.getEchelleAccess().getEchelleBooleenneParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleEchelleBooleenne();

                    state._fsp--;

                     after(grammarAccess.getEchelleAccess().getEchelleBooleenneParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalGrilleTxt.g:384:2: ( ruleEchelleEnumeree )
                    {
                    // InternalGrilleTxt.g:384:2: ( ruleEchelleEnumeree )
                    // InternalGrilleTxt.g:385:3: ruleEchelleEnumeree
                    {
                     before(grammarAccess.getEchelleAccess().getEchelleEnumereeParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleEchelleEnumeree();

                    state._fsp--;

                     after(grammarAccess.getEchelleAccess().getEchelleEnumereeParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalGrilleTxt.g:390:2: ( ruleEchelleIntervalle )
                    {
                    // InternalGrilleTxt.g:390:2: ( ruleEchelleIntervalle )
                    // InternalGrilleTxt.g:391:3: ruleEchelleIntervalle
                    {
                     before(grammarAccess.getEchelleAccess().getEchelleIntervalleParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleEchelleIntervalle();

                    state._fsp--;

                     after(grammarAccess.getEchelleAccess().getEchelleIntervalleParserRuleCall_2()); 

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
    // $ANTLR end "rule__Echelle__Alternatives"


    // $ANTLR start "rule__EString__Alternatives"
    // InternalGrilleTxt.g:400:1: rule__EString__Alternatives : ( ( RULE_STRING ) | ( RULE_ID ) );
    public final void rule__EString__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:404:1: ( ( RULE_STRING ) | ( RULE_ID ) )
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
                    // InternalGrilleTxt.g:405:2: ( RULE_STRING )
                    {
                    // InternalGrilleTxt.g:405:2: ( RULE_STRING )
                    // InternalGrilleTxt.g:406:3: RULE_STRING
                    {
                     before(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 
                    match(input,RULE_STRING,FOLLOW_2); 
                     after(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalGrilleTxt.g:411:2: ( RULE_ID )
                    {
                    // InternalGrilleTxt.g:411:2: ( RULE_ID )
                    // InternalGrilleTxt.g:412:3: RULE_ID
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


    // $ANTLR start "rule__Grille__Group__0"
    // InternalGrilleTxt.g:421:1: rule__Grille__Group__0 : rule__Grille__Group__0__Impl rule__Grille__Group__1 ;
    public final void rule__Grille__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:425:1: ( rule__Grille__Group__0__Impl rule__Grille__Group__1 )
            // InternalGrilleTxt.g:426:2: rule__Grille__Group__0__Impl rule__Grille__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Grille__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__1();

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
    // $ANTLR end "rule__Grille__Group__0"


    // $ANTLR start "rule__Grille__Group__0__Impl"
    // InternalGrilleTxt.g:433:1: rule__Grille__Group__0__Impl : ( 'grille' ) ;
    public final void rule__Grille__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:437:1: ( ( 'grille' ) )
            // InternalGrilleTxt.g:438:1: ( 'grille' )
            {
            // InternalGrilleTxt.g:438:1: ( 'grille' )
            // InternalGrilleTxt.g:439:2: 'grille'
            {
             before(grammarAccess.getGrilleAccess().getGrilleKeyword_0()); 
            match(input,11,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getGrilleKeyword_0()); 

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
    // $ANTLR end "rule__Grille__Group__0__Impl"


    // $ANTLR start "rule__Grille__Group__1"
    // InternalGrilleTxt.g:448:1: rule__Grille__Group__1 : rule__Grille__Group__1__Impl rule__Grille__Group__2 ;
    public final void rule__Grille__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:452:1: ( rule__Grille__Group__1__Impl rule__Grille__Group__2 )
            // InternalGrilleTxt.g:453:2: rule__Grille__Group__1__Impl rule__Grille__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Grille__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__2();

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
    // $ANTLR end "rule__Grille__Group__1"


    // $ANTLR start "rule__Grille__Group__1__Impl"
    // InternalGrilleTxt.g:460:1: rule__Grille__Group__1__Impl : ( ( rule__Grille__NomAssignment_1 ) ) ;
    public final void rule__Grille__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:464:1: ( ( ( rule__Grille__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:465:1: ( ( rule__Grille__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:465:1: ( ( rule__Grille__NomAssignment_1 ) )
            // InternalGrilleTxt.g:466:2: ( rule__Grille__NomAssignment_1 )
            {
             before(grammarAccess.getGrilleAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:467:2: ( rule__Grille__NomAssignment_1 )
            // InternalGrilleTxt.g:467:3: rule__Grille__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Grille__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getGrilleAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__Grille__Group__1__Impl"


    // $ANTLR start "rule__Grille__Group__2"
    // InternalGrilleTxt.g:475:1: rule__Grille__Group__2 : rule__Grille__Group__2__Impl rule__Grille__Group__3 ;
    public final void rule__Grille__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:479:1: ( rule__Grille__Group__2__Impl rule__Grille__Group__3 )
            // InternalGrilleTxt.g:480:2: rule__Grille__Group__2__Impl rule__Grille__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Grille__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__3();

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
    // $ANTLR end "rule__Grille__Group__2"


    // $ANTLR start "rule__Grille__Group__2__Impl"
    // InternalGrilleTxt.g:487:1: rule__Grille__Group__2__Impl : ( 'noteMax' ) ;
    public final void rule__Grille__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:491:1: ( ( 'noteMax' ) )
            // InternalGrilleTxt.g:492:1: ( 'noteMax' )
            {
            // InternalGrilleTxt.g:492:1: ( 'noteMax' )
            // InternalGrilleTxt.g:493:2: 'noteMax'
            {
             before(grammarAccess.getGrilleAccess().getNoteMaxKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getNoteMaxKeyword_2()); 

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
    // $ANTLR end "rule__Grille__Group__2__Impl"


    // $ANTLR start "rule__Grille__Group__3"
    // InternalGrilleTxt.g:502:1: rule__Grille__Group__3 : rule__Grille__Group__3__Impl rule__Grille__Group__4 ;
    public final void rule__Grille__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:506:1: ( rule__Grille__Group__3__Impl rule__Grille__Group__4 )
            // InternalGrilleTxt.g:507:2: rule__Grille__Group__3__Impl rule__Grille__Group__4
            {
            pushFollow(FOLLOW_6);
            rule__Grille__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__4();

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
    // $ANTLR end "rule__Grille__Group__3"


    // $ANTLR start "rule__Grille__Group__3__Impl"
    // InternalGrilleTxt.g:514:1: rule__Grille__Group__3__Impl : ( ( rule__Grille__NoteMaxAssignment_3 ) ) ;
    public final void rule__Grille__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:518:1: ( ( ( rule__Grille__NoteMaxAssignment_3 ) ) )
            // InternalGrilleTxt.g:519:1: ( ( rule__Grille__NoteMaxAssignment_3 ) )
            {
            // InternalGrilleTxt.g:519:1: ( ( rule__Grille__NoteMaxAssignment_3 ) )
            // InternalGrilleTxt.g:520:2: ( rule__Grille__NoteMaxAssignment_3 )
            {
             before(grammarAccess.getGrilleAccess().getNoteMaxAssignment_3()); 
            // InternalGrilleTxt.g:521:2: ( rule__Grille__NoteMaxAssignment_3 )
            // InternalGrilleTxt.g:521:3: rule__Grille__NoteMaxAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Grille__NoteMaxAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getGrilleAccess().getNoteMaxAssignment_3()); 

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
    // $ANTLR end "rule__Grille__Group__3__Impl"


    // $ANTLR start "rule__Grille__Group__4"
    // InternalGrilleTxt.g:529:1: rule__Grille__Group__4 : rule__Grille__Group__4__Impl rule__Grille__Group__5 ;
    public final void rule__Grille__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:533:1: ( rule__Grille__Group__4__Impl rule__Grille__Group__5 )
            // InternalGrilleTxt.g:534:2: rule__Grille__Group__4__Impl rule__Grille__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__Grille__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__5();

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
    // $ANTLR end "rule__Grille__Group__4"


    // $ANTLR start "rule__Grille__Group__4__Impl"
    // InternalGrilleTxt.g:541:1: rule__Grille__Group__4__Impl : ( 'epreuve' ) ;
    public final void rule__Grille__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:545:1: ( ( 'epreuve' ) )
            // InternalGrilleTxt.g:546:1: ( 'epreuve' )
            {
            // InternalGrilleTxt.g:546:1: ( 'epreuve' )
            // InternalGrilleTxt.g:547:2: 'epreuve'
            {
             before(grammarAccess.getGrilleAccess().getEpreuveKeyword_4()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getEpreuveKeyword_4()); 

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
    // $ANTLR end "rule__Grille__Group__4__Impl"


    // $ANTLR start "rule__Grille__Group__5"
    // InternalGrilleTxt.g:556:1: rule__Grille__Group__5 : rule__Grille__Group__5__Impl rule__Grille__Group__6 ;
    public final void rule__Grille__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:560:1: ( rule__Grille__Group__5__Impl rule__Grille__Group__6 )
            // InternalGrilleTxt.g:561:2: rule__Grille__Group__5__Impl rule__Grille__Group__6
            {
            pushFollow(FOLLOW_8);
            rule__Grille__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__6();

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
    // $ANTLR end "rule__Grille__Group__5"


    // $ANTLR start "rule__Grille__Group__5__Impl"
    // InternalGrilleTxt.g:568:1: rule__Grille__Group__5__Impl : ( ( rule__Grille__EpreuveAssignment_5 ) ) ;
    public final void rule__Grille__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:572:1: ( ( ( rule__Grille__EpreuveAssignment_5 ) ) )
            // InternalGrilleTxt.g:573:1: ( ( rule__Grille__EpreuveAssignment_5 ) )
            {
            // InternalGrilleTxt.g:573:1: ( ( rule__Grille__EpreuveAssignment_5 ) )
            // InternalGrilleTxt.g:574:2: ( rule__Grille__EpreuveAssignment_5 )
            {
             before(grammarAccess.getGrilleAccess().getEpreuveAssignment_5()); 
            // InternalGrilleTxt.g:575:2: ( rule__Grille__EpreuveAssignment_5 )
            // InternalGrilleTxt.g:575:3: rule__Grille__EpreuveAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Grille__EpreuveAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getGrilleAccess().getEpreuveAssignment_5()); 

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
    // $ANTLR end "rule__Grille__Group__5__Impl"


    // $ANTLR start "rule__Grille__Group__6"
    // InternalGrilleTxt.g:583:1: rule__Grille__Group__6 : rule__Grille__Group__6__Impl rule__Grille__Group__7 ;
    public final void rule__Grille__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:587:1: ( rule__Grille__Group__6__Impl rule__Grille__Group__7 )
            // InternalGrilleTxt.g:588:2: rule__Grille__Group__6__Impl rule__Grille__Group__7
            {
            pushFollow(FOLLOW_8);
            rule__Grille__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__7();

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
    // $ANTLR end "rule__Grille__Group__6"


    // $ANTLR start "rule__Grille__Group__6__Impl"
    // InternalGrilleTxt.g:595:1: rule__Grille__Group__6__Impl : ( ( rule__Grille__Group_6__0 )? ) ;
    public final void rule__Grille__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:599:1: ( ( ( rule__Grille__Group_6__0 )? ) )
            // InternalGrilleTxt.g:600:1: ( ( rule__Grille__Group_6__0 )? )
            {
            // InternalGrilleTxt.g:600:1: ( ( rule__Grille__Group_6__0 )? )
            // InternalGrilleTxt.g:601:2: ( rule__Grille__Group_6__0 )?
            {
             before(grammarAccess.getGrilleAccess().getGroup_6()); 
            // InternalGrilleTxt.g:602:2: ( rule__Grille__Group_6__0 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==17) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalGrilleTxt.g:602:3: rule__Grille__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Grille__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getGrilleAccess().getGroup_6()); 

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
    // $ANTLR end "rule__Grille__Group__6__Impl"


    // $ANTLR start "rule__Grille__Group__7"
    // InternalGrilleTxt.g:610:1: rule__Grille__Group__7 : rule__Grille__Group__7__Impl rule__Grille__Group__8 ;
    public final void rule__Grille__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:614:1: ( rule__Grille__Group__7__Impl rule__Grille__Group__8 )
            // InternalGrilleTxt.g:615:2: rule__Grille__Group__7__Impl rule__Grille__Group__8
            {
            pushFollow(FOLLOW_8);
            rule__Grille__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__8();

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
    // $ANTLR end "rule__Grille__Group__7"


    // $ANTLR start "rule__Grille__Group__7__Impl"
    // InternalGrilleTxt.g:622:1: rule__Grille__Group__7__Impl : ( ( rule__Grille__Group_7__0 )? ) ;
    public final void rule__Grille__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:626:1: ( ( ( rule__Grille__Group_7__0 )? ) )
            // InternalGrilleTxt.g:627:1: ( ( rule__Grille__Group_7__0 )? )
            {
            // InternalGrilleTxt.g:627:1: ( ( rule__Grille__Group_7__0 )? )
            // InternalGrilleTxt.g:628:2: ( rule__Grille__Group_7__0 )?
            {
             before(grammarAccess.getGrilleAccess().getGroup_7()); 
            // InternalGrilleTxt.g:629:2: ( rule__Grille__Group_7__0 )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalGrilleTxt.g:629:3: rule__Grille__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Grille__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getGrilleAccess().getGroup_7()); 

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
    // $ANTLR end "rule__Grille__Group__7__Impl"


    // $ANTLR start "rule__Grille__Group__8"
    // InternalGrilleTxt.g:637:1: rule__Grille__Group__8 : rule__Grille__Group__8__Impl rule__Grille__Group__9 ;
    public final void rule__Grille__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:641:1: ( rule__Grille__Group__8__Impl rule__Grille__Group__9 )
            // InternalGrilleTxt.g:642:2: rule__Grille__Group__8__Impl rule__Grille__Group__9
            {
            pushFollow(FOLLOW_9);
            rule__Grille__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__9();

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
    // $ANTLR end "rule__Grille__Group__8"


    // $ANTLR start "rule__Grille__Group__8__Impl"
    // InternalGrilleTxt.g:649:1: rule__Grille__Group__8__Impl : ( 'rubriques' ) ;
    public final void rule__Grille__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:653:1: ( ( 'rubriques' ) )
            // InternalGrilleTxt.g:654:1: ( 'rubriques' )
            {
            // InternalGrilleTxt.g:654:1: ( 'rubriques' )
            // InternalGrilleTxt.g:655:2: 'rubriques'
            {
             before(grammarAccess.getGrilleAccess().getRubriquesKeyword_8()); 
            match(input,14,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getRubriquesKeyword_8()); 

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
    // $ANTLR end "rule__Grille__Group__8__Impl"


    // $ANTLR start "rule__Grille__Group__9"
    // InternalGrilleTxt.g:664:1: rule__Grille__Group__9 : rule__Grille__Group__9__Impl rule__Grille__Group__10 ;
    public final void rule__Grille__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:668:1: ( rule__Grille__Group__9__Impl rule__Grille__Group__10 )
            // InternalGrilleTxt.g:669:2: rule__Grille__Group__9__Impl rule__Grille__Group__10
            {
            pushFollow(FOLLOW_10);
            rule__Grille__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__10();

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
    // $ANTLR end "rule__Grille__Group__9"


    // $ANTLR start "rule__Grille__Group__9__Impl"
    // InternalGrilleTxt.g:676:1: rule__Grille__Group__9__Impl : ( '{' ) ;
    public final void rule__Grille__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:680:1: ( ( '{' ) )
            // InternalGrilleTxt.g:681:1: ( '{' )
            {
            // InternalGrilleTxt.g:681:1: ( '{' )
            // InternalGrilleTxt.g:682:2: '{'
            {
             before(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_9()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_9()); 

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
    // $ANTLR end "rule__Grille__Group__9__Impl"


    // $ANTLR start "rule__Grille__Group__10"
    // InternalGrilleTxt.g:691:1: rule__Grille__Group__10 : rule__Grille__Group__10__Impl rule__Grille__Group__11 ;
    public final void rule__Grille__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:695:1: ( rule__Grille__Group__10__Impl rule__Grille__Group__11 )
            // InternalGrilleTxt.g:696:2: rule__Grille__Group__10__Impl rule__Grille__Group__11
            {
            pushFollow(FOLLOW_11);
            rule__Grille__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group__11();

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
    // $ANTLR end "rule__Grille__Group__10"


    // $ANTLR start "rule__Grille__Group__10__Impl"
    // InternalGrilleTxt.g:703:1: rule__Grille__Group__10__Impl : ( ( ( rule__Grille__RubriquesAssignment_10 ) ) ( ( rule__Grille__RubriquesAssignment_10 )* ) ) ;
    public final void rule__Grille__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:707:1: ( ( ( ( rule__Grille__RubriquesAssignment_10 ) ) ( ( rule__Grille__RubriquesAssignment_10 )* ) ) )
            // InternalGrilleTxt.g:708:1: ( ( ( rule__Grille__RubriquesAssignment_10 ) ) ( ( rule__Grille__RubriquesAssignment_10 )* ) )
            {
            // InternalGrilleTxt.g:708:1: ( ( ( rule__Grille__RubriquesAssignment_10 ) ) ( ( rule__Grille__RubriquesAssignment_10 )* ) )
            // InternalGrilleTxt.g:709:2: ( ( rule__Grille__RubriquesAssignment_10 ) ) ( ( rule__Grille__RubriquesAssignment_10 )* )
            {
            // InternalGrilleTxt.g:709:2: ( ( rule__Grille__RubriquesAssignment_10 ) )
            // InternalGrilleTxt.g:710:3: ( rule__Grille__RubriquesAssignment_10 )
            {
             before(grammarAccess.getGrilleAccess().getRubriquesAssignment_10()); 
            // InternalGrilleTxt.g:711:3: ( rule__Grille__RubriquesAssignment_10 )
            // InternalGrilleTxt.g:711:4: rule__Grille__RubriquesAssignment_10
            {
            pushFollow(FOLLOW_12);
            rule__Grille__RubriquesAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getGrilleAccess().getRubriquesAssignment_10()); 

            }

            // InternalGrilleTxt.g:714:2: ( ( rule__Grille__RubriquesAssignment_10 )* )
            // InternalGrilleTxt.g:715:3: ( rule__Grille__RubriquesAssignment_10 )*
            {
             before(grammarAccess.getGrilleAccess().getRubriquesAssignment_10()); 
            // InternalGrilleTxt.g:716:3: ( rule__Grille__RubriquesAssignment_10 )*
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==20) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalGrilleTxt.g:716:4: rule__Grille__RubriquesAssignment_10
            	    {
            	    pushFollow(FOLLOW_12);
            	    rule__Grille__RubriquesAssignment_10();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop6;
                }
            } while (true);

             after(grammarAccess.getGrilleAccess().getRubriquesAssignment_10()); 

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
    // $ANTLR end "rule__Grille__Group__10__Impl"


    // $ANTLR start "rule__Grille__Group__11"
    // InternalGrilleTxt.g:725:1: rule__Grille__Group__11 : rule__Grille__Group__11__Impl ;
    public final void rule__Grille__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:729:1: ( rule__Grille__Group__11__Impl )
            // InternalGrilleTxt.g:730:2: rule__Grille__Group__11__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Grille__Group__11__Impl();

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
    // $ANTLR end "rule__Grille__Group__11"


    // $ANTLR start "rule__Grille__Group__11__Impl"
    // InternalGrilleTxt.g:736:1: rule__Grille__Group__11__Impl : ( '}' ) ;
    public final void rule__Grille__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:740:1: ( ( '}' ) )
            // InternalGrilleTxt.g:741:1: ( '}' )
            {
            // InternalGrilleTxt.g:741:1: ( '}' )
            // InternalGrilleTxt.g:742:2: '}'
            {
             before(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_11()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_11()); 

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
    // $ANTLR end "rule__Grille__Group__11__Impl"


    // $ANTLR start "rule__Grille__Group_6__0"
    // InternalGrilleTxt.g:752:1: rule__Grille__Group_6__0 : rule__Grille__Group_6__0__Impl rule__Grille__Group_6__1 ;
    public final void rule__Grille__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:756:1: ( rule__Grille__Group_6__0__Impl rule__Grille__Group_6__1 )
            // InternalGrilleTxt.g:757:2: rule__Grille__Group_6__0__Impl rule__Grille__Group_6__1
            {
            pushFollow(FOLLOW_9);
            rule__Grille__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_6__1();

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
    // $ANTLR end "rule__Grille__Group_6__0"


    // $ANTLR start "rule__Grille__Group_6__0__Impl"
    // InternalGrilleTxt.g:764:1: rule__Grille__Group_6__0__Impl : ( 'metaDonnees' ) ;
    public final void rule__Grille__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:768:1: ( ( 'metaDonnees' ) )
            // InternalGrilleTxt.g:769:1: ( 'metaDonnees' )
            {
            // InternalGrilleTxt.g:769:1: ( 'metaDonnees' )
            // InternalGrilleTxt.g:770:2: 'metaDonnees'
            {
             before(grammarAccess.getGrilleAccess().getMetaDonneesKeyword_6_0()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getMetaDonneesKeyword_6_0()); 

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
    // $ANTLR end "rule__Grille__Group_6__0__Impl"


    // $ANTLR start "rule__Grille__Group_6__1"
    // InternalGrilleTxt.g:779:1: rule__Grille__Group_6__1 : rule__Grille__Group_6__1__Impl rule__Grille__Group_6__2 ;
    public final void rule__Grille__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:783:1: ( rule__Grille__Group_6__1__Impl rule__Grille__Group_6__2 )
            // InternalGrilleTxt.g:784:2: rule__Grille__Group_6__1__Impl rule__Grille__Group_6__2
            {
            pushFollow(FOLLOW_13);
            rule__Grille__Group_6__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_6__2();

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
    // $ANTLR end "rule__Grille__Group_6__1"


    // $ANTLR start "rule__Grille__Group_6__1__Impl"
    // InternalGrilleTxt.g:791:1: rule__Grille__Group_6__1__Impl : ( '{' ) ;
    public final void rule__Grille__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:795:1: ( ( '{' ) )
            // InternalGrilleTxt.g:796:1: ( '{' )
            {
            // InternalGrilleTxt.g:796:1: ( '{' )
            // InternalGrilleTxt.g:797:2: '{'
            {
             before(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_6_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_6_1()); 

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
    // $ANTLR end "rule__Grille__Group_6__1__Impl"


    // $ANTLR start "rule__Grille__Group_6__2"
    // InternalGrilleTxt.g:806:1: rule__Grille__Group_6__2 : rule__Grille__Group_6__2__Impl rule__Grille__Group_6__3 ;
    public final void rule__Grille__Group_6__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:810:1: ( rule__Grille__Group_6__2__Impl rule__Grille__Group_6__3 )
            // InternalGrilleTxt.g:811:2: rule__Grille__Group_6__2__Impl rule__Grille__Group_6__3
            {
            pushFollow(FOLLOW_13);
            rule__Grille__Group_6__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_6__3();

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
    // $ANTLR end "rule__Grille__Group_6__2"


    // $ANTLR start "rule__Grille__Group_6__2__Impl"
    // InternalGrilleTxt.g:818:1: rule__Grille__Group_6__2__Impl : ( ( rule__Grille__MetaDonneesAssignment_6_2 )* ) ;
    public final void rule__Grille__Group_6__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:822:1: ( ( ( rule__Grille__MetaDonneesAssignment_6_2 )* ) )
            // InternalGrilleTxt.g:823:1: ( ( rule__Grille__MetaDonneesAssignment_6_2 )* )
            {
            // InternalGrilleTxt.g:823:1: ( ( rule__Grille__MetaDonneesAssignment_6_2 )* )
            // InternalGrilleTxt.g:824:2: ( rule__Grille__MetaDonneesAssignment_6_2 )*
            {
             before(grammarAccess.getGrilleAccess().getMetaDonneesAssignment_6_2()); 
            // InternalGrilleTxt.g:825:2: ( rule__Grille__MetaDonneesAssignment_6_2 )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0==RULE_STRING) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalGrilleTxt.g:825:3: rule__Grille__MetaDonneesAssignment_6_2
            	    {
            	    pushFollow(FOLLOW_14);
            	    rule__Grille__MetaDonneesAssignment_6_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

             after(grammarAccess.getGrilleAccess().getMetaDonneesAssignment_6_2()); 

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
    // $ANTLR end "rule__Grille__Group_6__2__Impl"


    // $ANTLR start "rule__Grille__Group_6__3"
    // InternalGrilleTxt.g:833:1: rule__Grille__Group_6__3 : rule__Grille__Group_6__3__Impl ;
    public final void rule__Grille__Group_6__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:837:1: ( rule__Grille__Group_6__3__Impl )
            // InternalGrilleTxt.g:838:2: rule__Grille__Group_6__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Grille__Group_6__3__Impl();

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
    // $ANTLR end "rule__Grille__Group_6__3"


    // $ANTLR start "rule__Grille__Group_6__3__Impl"
    // InternalGrilleTxt.g:844:1: rule__Grille__Group_6__3__Impl : ( '}' ) ;
    public final void rule__Grille__Group_6__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:848:1: ( ( '}' ) )
            // InternalGrilleTxt.g:849:1: ( '}' )
            {
            // InternalGrilleTxt.g:849:1: ( '}' )
            // InternalGrilleTxt.g:850:2: '}'
            {
             before(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_6_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_6_3()); 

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
    // $ANTLR end "rule__Grille__Group_6__3__Impl"


    // $ANTLR start "rule__Grille__Group_7__0"
    // InternalGrilleTxt.g:860:1: rule__Grille__Group_7__0 : rule__Grille__Group_7__0__Impl rule__Grille__Group_7__1 ;
    public final void rule__Grille__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:864:1: ( rule__Grille__Group_7__0__Impl rule__Grille__Group_7__1 )
            // InternalGrilleTxt.g:865:2: rule__Grille__Group_7__0__Impl rule__Grille__Group_7__1
            {
            pushFollow(FOLLOW_9);
            rule__Grille__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_7__1();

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
    // $ANTLR end "rule__Grille__Group_7__0"


    // $ANTLR start "rule__Grille__Group_7__0__Impl"
    // InternalGrilleTxt.g:872:1: rule__Grille__Group_7__0__Impl : ( 'echelles' ) ;
    public final void rule__Grille__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:876:1: ( ( 'echelles' ) )
            // InternalGrilleTxt.g:877:1: ( 'echelles' )
            {
            // InternalGrilleTxt.g:877:1: ( 'echelles' )
            // InternalGrilleTxt.g:878:2: 'echelles'
            {
             before(grammarAccess.getGrilleAccess().getEchellesKeyword_7_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getEchellesKeyword_7_0()); 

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
    // $ANTLR end "rule__Grille__Group_7__0__Impl"


    // $ANTLR start "rule__Grille__Group_7__1"
    // InternalGrilleTxt.g:887:1: rule__Grille__Group_7__1 : rule__Grille__Group_7__1__Impl rule__Grille__Group_7__2 ;
    public final void rule__Grille__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:891:1: ( rule__Grille__Group_7__1__Impl rule__Grille__Group_7__2 )
            // InternalGrilleTxt.g:892:2: rule__Grille__Group_7__1__Impl rule__Grille__Group_7__2
            {
            pushFollow(FOLLOW_15);
            rule__Grille__Group_7__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_7__2();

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
    // $ANTLR end "rule__Grille__Group_7__1"


    // $ANTLR start "rule__Grille__Group_7__1__Impl"
    // InternalGrilleTxt.g:899:1: rule__Grille__Group_7__1__Impl : ( '{' ) ;
    public final void rule__Grille__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:903:1: ( ( '{' ) )
            // InternalGrilleTxt.g:904:1: ( '{' )
            {
            // InternalGrilleTxt.g:904:1: ( '{' )
            // InternalGrilleTxt.g:905:2: '{'
            {
             before(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_7_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_7_1()); 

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
    // $ANTLR end "rule__Grille__Group_7__1__Impl"


    // $ANTLR start "rule__Grille__Group_7__2"
    // InternalGrilleTxt.g:914:1: rule__Grille__Group_7__2 : rule__Grille__Group_7__2__Impl rule__Grille__Group_7__3 ;
    public final void rule__Grille__Group_7__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:918:1: ( rule__Grille__Group_7__2__Impl rule__Grille__Group_7__3 )
            // InternalGrilleTxt.g:919:2: rule__Grille__Group_7__2__Impl rule__Grille__Group_7__3
            {
            pushFollow(FOLLOW_15);
            rule__Grille__Group_7__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Grille__Group_7__3();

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
    // $ANTLR end "rule__Grille__Group_7__2"


    // $ANTLR start "rule__Grille__Group_7__2__Impl"
    // InternalGrilleTxt.g:926:1: rule__Grille__Group_7__2__Impl : ( ( rule__Grille__EchellesAssignment_7_2 )* ) ;
    public final void rule__Grille__Group_7__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:930:1: ( ( ( rule__Grille__EchellesAssignment_7_2 )* ) )
            // InternalGrilleTxt.g:931:1: ( ( rule__Grille__EchellesAssignment_7_2 )* )
            {
            // InternalGrilleTxt.g:931:1: ( ( rule__Grille__EchellesAssignment_7_2 )* )
            // InternalGrilleTxt.g:932:2: ( rule__Grille__EchellesAssignment_7_2 )*
            {
             before(grammarAccess.getGrilleAccess().getEchellesAssignment_7_2()); 
            // InternalGrilleTxt.g:933:2: ( rule__Grille__EchellesAssignment_7_2 )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==27||LA8_0==30||LA8_0==32) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalGrilleTxt.g:933:3: rule__Grille__EchellesAssignment_7_2
            	    {
            	    pushFollow(FOLLOW_16);
            	    rule__Grille__EchellesAssignment_7_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

             after(grammarAccess.getGrilleAccess().getEchellesAssignment_7_2()); 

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
    // $ANTLR end "rule__Grille__Group_7__2__Impl"


    // $ANTLR start "rule__Grille__Group_7__3"
    // InternalGrilleTxt.g:941:1: rule__Grille__Group_7__3 : rule__Grille__Group_7__3__Impl ;
    public final void rule__Grille__Group_7__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:945:1: ( rule__Grille__Group_7__3__Impl )
            // InternalGrilleTxt.g:946:2: rule__Grille__Group_7__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Grille__Group_7__3__Impl();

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
    // $ANTLR end "rule__Grille__Group_7__3"


    // $ANTLR start "rule__Grille__Group_7__3__Impl"
    // InternalGrilleTxt.g:952:1: rule__Grille__Group_7__3__Impl : ( '}' ) ;
    public final void rule__Grille__Group_7__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:956:1: ( ( '}' ) )
            // InternalGrilleTxt.g:957:1: ( '}' )
            {
            // InternalGrilleTxt.g:957:1: ( '}' )
            // InternalGrilleTxt.g:958:2: '}'
            {
             before(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_7_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_7_3()); 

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
    // $ANTLR end "rule__Grille__Group_7__3__Impl"


    // $ANTLR start "rule__MetaDonnee__Group__0"
    // InternalGrilleTxt.g:968:1: rule__MetaDonnee__Group__0 : rule__MetaDonnee__Group__0__Impl rule__MetaDonnee__Group__1 ;
    public final void rule__MetaDonnee__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:972:1: ( rule__MetaDonnee__Group__0__Impl rule__MetaDonnee__Group__1 )
            // InternalGrilleTxt.g:973:2: rule__MetaDonnee__Group__0__Impl rule__MetaDonnee__Group__1
            {
            pushFollow(FOLLOW_17);
            rule__MetaDonnee__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__MetaDonnee__Group__1();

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
    // $ANTLR end "rule__MetaDonnee__Group__0"


    // $ANTLR start "rule__MetaDonnee__Group__0__Impl"
    // InternalGrilleTxt.g:980:1: rule__MetaDonnee__Group__0__Impl : ( ( rule__MetaDonnee__CleAssignment_0 ) ) ;
    public final void rule__MetaDonnee__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:984:1: ( ( ( rule__MetaDonnee__CleAssignment_0 ) ) )
            // InternalGrilleTxt.g:985:1: ( ( rule__MetaDonnee__CleAssignment_0 ) )
            {
            // InternalGrilleTxt.g:985:1: ( ( rule__MetaDonnee__CleAssignment_0 ) )
            // InternalGrilleTxt.g:986:2: ( rule__MetaDonnee__CleAssignment_0 )
            {
             before(grammarAccess.getMetaDonneeAccess().getCleAssignment_0()); 
            // InternalGrilleTxt.g:987:2: ( rule__MetaDonnee__CleAssignment_0 )
            // InternalGrilleTxt.g:987:3: rule__MetaDonnee__CleAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__MetaDonnee__CleAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getMetaDonneeAccess().getCleAssignment_0()); 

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
    // $ANTLR end "rule__MetaDonnee__Group__0__Impl"


    // $ANTLR start "rule__MetaDonnee__Group__1"
    // InternalGrilleTxt.g:995:1: rule__MetaDonnee__Group__1 : rule__MetaDonnee__Group__1__Impl rule__MetaDonnee__Group__2 ;
    public final void rule__MetaDonnee__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:999:1: ( rule__MetaDonnee__Group__1__Impl rule__MetaDonnee__Group__2 )
            // InternalGrilleTxt.g:1000:2: rule__MetaDonnee__Group__1__Impl rule__MetaDonnee__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__MetaDonnee__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__MetaDonnee__Group__2();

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
    // $ANTLR end "rule__MetaDonnee__Group__1"


    // $ANTLR start "rule__MetaDonnee__Group__1__Impl"
    // InternalGrilleTxt.g:1007:1: rule__MetaDonnee__Group__1__Impl : ( '=' ) ;
    public final void rule__MetaDonnee__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1011:1: ( ( '=' ) )
            // InternalGrilleTxt.g:1012:1: ( '=' )
            {
            // InternalGrilleTxt.g:1012:1: ( '=' )
            // InternalGrilleTxt.g:1013:2: '='
            {
             before(grammarAccess.getMetaDonneeAccess().getEqualsSignKeyword_1()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getMetaDonneeAccess().getEqualsSignKeyword_1()); 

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
    // $ANTLR end "rule__MetaDonnee__Group__1__Impl"


    // $ANTLR start "rule__MetaDonnee__Group__2"
    // InternalGrilleTxt.g:1022:1: rule__MetaDonnee__Group__2 : rule__MetaDonnee__Group__2__Impl ;
    public final void rule__MetaDonnee__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1026:1: ( rule__MetaDonnee__Group__2__Impl )
            // InternalGrilleTxt.g:1027:2: rule__MetaDonnee__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__MetaDonnee__Group__2__Impl();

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
    // $ANTLR end "rule__MetaDonnee__Group__2"


    // $ANTLR start "rule__MetaDonnee__Group__2__Impl"
    // InternalGrilleTxt.g:1033:1: rule__MetaDonnee__Group__2__Impl : ( ( rule__MetaDonnee__ValeurAssignment_2 ) ) ;
    public final void rule__MetaDonnee__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1037:1: ( ( ( rule__MetaDonnee__ValeurAssignment_2 ) ) )
            // InternalGrilleTxt.g:1038:1: ( ( rule__MetaDonnee__ValeurAssignment_2 ) )
            {
            // InternalGrilleTxt.g:1038:1: ( ( rule__MetaDonnee__ValeurAssignment_2 ) )
            // InternalGrilleTxt.g:1039:2: ( rule__MetaDonnee__ValeurAssignment_2 )
            {
             before(grammarAccess.getMetaDonneeAccess().getValeurAssignment_2()); 
            // InternalGrilleTxt.g:1040:2: ( rule__MetaDonnee__ValeurAssignment_2 )
            // InternalGrilleTxt.g:1040:3: rule__MetaDonnee__ValeurAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__MetaDonnee__ValeurAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getMetaDonneeAccess().getValeurAssignment_2()); 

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
    // $ANTLR end "rule__MetaDonnee__Group__2__Impl"


    // $ANTLR start "rule__Rubrique__Group__0"
    // InternalGrilleTxt.g:1049:1: rule__Rubrique__Group__0 : rule__Rubrique__Group__0__Impl rule__Rubrique__Group__1 ;
    public final void rule__Rubrique__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1053:1: ( rule__Rubrique__Group__0__Impl rule__Rubrique__Group__1 )
            // InternalGrilleTxt.g:1054:2: rule__Rubrique__Group__0__Impl rule__Rubrique__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Rubrique__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__1();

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
    // $ANTLR end "rule__Rubrique__Group__0"


    // $ANTLR start "rule__Rubrique__Group__0__Impl"
    // InternalGrilleTxt.g:1061:1: rule__Rubrique__Group__0__Impl : ( 'rubrique' ) ;
    public final void rule__Rubrique__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1065:1: ( ( 'rubrique' ) )
            // InternalGrilleTxt.g:1066:1: ( 'rubrique' )
            {
            // InternalGrilleTxt.g:1066:1: ( 'rubrique' )
            // InternalGrilleTxt.g:1067:2: 'rubrique'
            {
             before(grammarAccess.getRubriqueAccess().getRubriqueKeyword_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getRubriqueKeyword_0()); 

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
    // $ANTLR end "rule__Rubrique__Group__0__Impl"


    // $ANTLR start "rule__Rubrique__Group__1"
    // InternalGrilleTxt.g:1076:1: rule__Rubrique__Group__1 : rule__Rubrique__Group__1__Impl rule__Rubrique__Group__2 ;
    public final void rule__Rubrique__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1080:1: ( rule__Rubrique__Group__1__Impl rule__Rubrique__Group__2 )
            // InternalGrilleTxt.g:1081:2: rule__Rubrique__Group__1__Impl rule__Rubrique__Group__2
            {
            pushFollow(FOLLOW_18);
            rule__Rubrique__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__2();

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
    // $ANTLR end "rule__Rubrique__Group__1"


    // $ANTLR start "rule__Rubrique__Group__1__Impl"
    // InternalGrilleTxt.g:1088:1: rule__Rubrique__Group__1__Impl : ( ( rule__Rubrique__NomAssignment_1 ) ) ;
    public final void rule__Rubrique__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1092:1: ( ( ( rule__Rubrique__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:1093:1: ( ( rule__Rubrique__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:1093:1: ( ( rule__Rubrique__NomAssignment_1 ) )
            // InternalGrilleTxt.g:1094:2: ( rule__Rubrique__NomAssignment_1 )
            {
             before(grammarAccess.getRubriqueAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:1095:2: ( rule__Rubrique__NomAssignment_1 )
            // InternalGrilleTxt.g:1095:3: rule__Rubrique__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRubriqueAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__Rubrique__Group__1__Impl"


    // $ANTLR start "rule__Rubrique__Group__2"
    // InternalGrilleTxt.g:1103:1: rule__Rubrique__Group__2 : rule__Rubrique__Group__2__Impl rule__Rubrique__Group__3 ;
    public final void rule__Rubrique__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1107:1: ( rule__Rubrique__Group__2__Impl rule__Rubrique__Group__3 )
            // InternalGrilleTxt.g:1108:2: rule__Rubrique__Group__2__Impl rule__Rubrique__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__Rubrique__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__3();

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
    // $ANTLR end "rule__Rubrique__Group__2"


    // $ANTLR start "rule__Rubrique__Group__2__Impl"
    // InternalGrilleTxt.g:1115:1: rule__Rubrique__Group__2__Impl : ( ( rule__Rubrique__Group_2__0 )? ) ;
    public final void rule__Rubrique__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1119:1: ( ( ( rule__Rubrique__Group_2__0 )? ) )
            // InternalGrilleTxt.g:1120:1: ( ( rule__Rubrique__Group_2__0 )? )
            {
            // InternalGrilleTxt.g:1120:1: ( ( rule__Rubrique__Group_2__0 )? )
            // InternalGrilleTxt.g:1121:2: ( rule__Rubrique__Group_2__0 )?
            {
             before(grammarAccess.getRubriqueAccess().getGroup_2()); 
            // InternalGrilleTxt.g:1122:2: ( rule__Rubrique__Group_2__0 )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==21) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalGrilleTxt.g:1122:3: rule__Rubrique__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Rubrique__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getRubriqueAccess().getGroup_2()); 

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
    // $ANTLR end "rule__Rubrique__Group__2__Impl"


    // $ANTLR start "rule__Rubrique__Group__3"
    // InternalGrilleTxt.g:1130:1: rule__Rubrique__Group__3 : rule__Rubrique__Group__3__Impl rule__Rubrique__Group__4 ;
    public final void rule__Rubrique__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1134:1: ( rule__Rubrique__Group__3__Impl rule__Rubrique__Group__4 )
            // InternalGrilleTxt.g:1135:2: rule__Rubrique__Group__3__Impl rule__Rubrique__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__Rubrique__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__4();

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
    // $ANTLR end "rule__Rubrique__Group__3"


    // $ANTLR start "rule__Rubrique__Group__3__Impl"
    // InternalGrilleTxt.g:1142:1: rule__Rubrique__Group__3__Impl : ( '{' ) ;
    public final void rule__Rubrique__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1146:1: ( ( '{' ) )
            // InternalGrilleTxt.g:1147:1: ( '{' )
            {
            // InternalGrilleTxt.g:1147:1: ( '{' )
            // InternalGrilleTxt.g:1148:2: '{'
            {
             before(grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_3()); 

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
    // $ANTLR end "rule__Rubrique__Group__3__Impl"


    // $ANTLR start "rule__Rubrique__Group__4"
    // InternalGrilleTxt.g:1157:1: rule__Rubrique__Group__4 : rule__Rubrique__Group__4__Impl rule__Rubrique__Group__5 ;
    public final void rule__Rubrique__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1161:1: ( rule__Rubrique__Group__4__Impl rule__Rubrique__Group__5 )
            // InternalGrilleTxt.g:1162:2: rule__Rubrique__Group__4__Impl rule__Rubrique__Group__5
            {
            pushFollow(FOLLOW_19);
            rule__Rubrique__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__5();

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
    // $ANTLR end "rule__Rubrique__Group__4"


    // $ANTLR start "rule__Rubrique__Group__4__Impl"
    // InternalGrilleTxt.g:1169:1: rule__Rubrique__Group__4__Impl : ( ( rule__Rubrique__Group_4__0 )? ) ;
    public final void rule__Rubrique__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1173:1: ( ( ( rule__Rubrique__Group_4__0 )? ) )
            // InternalGrilleTxt.g:1174:1: ( ( rule__Rubrique__Group_4__0 )? )
            {
            // InternalGrilleTxt.g:1174:1: ( ( rule__Rubrique__Group_4__0 )? )
            // InternalGrilleTxt.g:1175:2: ( rule__Rubrique__Group_4__0 )?
            {
             before(grammarAccess.getRubriqueAccess().getGroup_4()); 
            // InternalGrilleTxt.g:1176:2: ( rule__Rubrique__Group_4__0 )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==17) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalGrilleTxt.g:1176:3: rule__Rubrique__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Rubrique__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getRubriqueAccess().getGroup_4()); 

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
    // $ANTLR end "rule__Rubrique__Group__4__Impl"


    // $ANTLR start "rule__Rubrique__Group__5"
    // InternalGrilleTxt.g:1184:1: rule__Rubrique__Group__5 : rule__Rubrique__Group__5__Impl rule__Rubrique__Group__6 ;
    public final void rule__Rubrique__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1188:1: ( rule__Rubrique__Group__5__Impl rule__Rubrique__Group__6 )
            // InternalGrilleTxt.g:1189:2: rule__Rubrique__Group__5__Impl rule__Rubrique__Group__6
            {
            pushFollow(FOLLOW_19);
            rule__Rubrique__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__6();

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
    // $ANTLR end "rule__Rubrique__Group__5"


    // $ANTLR start "rule__Rubrique__Group__5__Impl"
    // InternalGrilleTxt.g:1196:1: rule__Rubrique__Group__5__Impl : ( ( rule__Rubrique__Alternatives_5 )* ) ;
    public final void rule__Rubrique__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1200:1: ( ( ( rule__Rubrique__Alternatives_5 )* ) )
            // InternalGrilleTxt.g:1201:1: ( ( rule__Rubrique__Alternatives_5 )* )
            {
            // InternalGrilleTxt.g:1201:1: ( ( rule__Rubrique__Alternatives_5 )* )
            // InternalGrilleTxt.g:1202:2: ( rule__Rubrique__Alternatives_5 )*
            {
             before(grammarAccess.getRubriqueAccess().getAlternatives_5()); 
            // InternalGrilleTxt.g:1203:2: ( rule__Rubrique__Alternatives_5 )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==20||LA11_0==22) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalGrilleTxt.g:1203:3: rule__Rubrique__Alternatives_5
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__Rubrique__Alternatives_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

             after(grammarAccess.getRubriqueAccess().getAlternatives_5()); 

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
    // $ANTLR end "rule__Rubrique__Group__5__Impl"


    // $ANTLR start "rule__Rubrique__Group__6"
    // InternalGrilleTxt.g:1211:1: rule__Rubrique__Group__6 : rule__Rubrique__Group__6__Impl ;
    public final void rule__Rubrique__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1215:1: ( rule__Rubrique__Group__6__Impl )
            // InternalGrilleTxt.g:1216:2: rule__Rubrique__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__Group__6__Impl();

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
    // $ANTLR end "rule__Rubrique__Group__6"


    // $ANTLR start "rule__Rubrique__Group__6__Impl"
    // InternalGrilleTxt.g:1222:1: rule__Rubrique__Group__6__Impl : ( '}' ) ;
    public final void rule__Rubrique__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1226:1: ( ( '}' ) )
            // InternalGrilleTxt.g:1227:1: ( '}' )
            {
            // InternalGrilleTxt.g:1227:1: ( '}' )
            // InternalGrilleTxt.g:1228:2: '}'
            {
             before(grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_6()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_6()); 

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
    // $ANTLR end "rule__Rubrique__Group__6__Impl"


    // $ANTLR start "rule__Rubrique__Group_2__0"
    // InternalGrilleTxt.g:1238:1: rule__Rubrique__Group_2__0 : rule__Rubrique__Group_2__0__Impl rule__Rubrique__Group_2__1 ;
    public final void rule__Rubrique__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1242:1: ( rule__Rubrique__Group_2__0__Impl rule__Rubrique__Group_2__1 )
            // InternalGrilleTxt.g:1243:2: rule__Rubrique__Group_2__0__Impl rule__Rubrique__Group_2__1
            {
            pushFollow(FOLLOW_5);
            rule__Rubrique__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_2__1();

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
    // $ANTLR end "rule__Rubrique__Group_2__0"


    // $ANTLR start "rule__Rubrique__Group_2__0__Impl"
    // InternalGrilleTxt.g:1250:1: rule__Rubrique__Group_2__0__Impl : ( 'coefficient' ) ;
    public final void rule__Rubrique__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1254:1: ( ( 'coefficient' ) )
            // InternalGrilleTxt.g:1255:1: ( 'coefficient' )
            {
            // InternalGrilleTxt.g:1255:1: ( 'coefficient' )
            // InternalGrilleTxt.g:1256:2: 'coefficient'
            {
             before(grammarAccess.getRubriqueAccess().getCoefficientKeyword_2_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getCoefficientKeyword_2_0()); 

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
    // $ANTLR end "rule__Rubrique__Group_2__0__Impl"


    // $ANTLR start "rule__Rubrique__Group_2__1"
    // InternalGrilleTxt.g:1265:1: rule__Rubrique__Group_2__1 : rule__Rubrique__Group_2__1__Impl ;
    public final void rule__Rubrique__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1269:1: ( rule__Rubrique__Group_2__1__Impl )
            // InternalGrilleTxt.g:1270:2: rule__Rubrique__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_2__1__Impl();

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
    // $ANTLR end "rule__Rubrique__Group_2__1"


    // $ANTLR start "rule__Rubrique__Group_2__1__Impl"
    // InternalGrilleTxt.g:1276:1: rule__Rubrique__Group_2__1__Impl : ( ( rule__Rubrique__CoefficientAssignment_2_1 ) ) ;
    public final void rule__Rubrique__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1280:1: ( ( ( rule__Rubrique__CoefficientAssignment_2_1 ) ) )
            // InternalGrilleTxt.g:1281:1: ( ( rule__Rubrique__CoefficientAssignment_2_1 ) )
            {
            // InternalGrilleTxt.g:1281:1: ( ( rule__Rubrique__CoefficientAssignment_2_1 ) )
            // InternalGrilleTxt.g:1282:2: ( rule__Rubrique__CoefficientAssignment_2_1 )
            {
             before(grammarAccess.getRubriqueAccess().getCoefficientAssignment_2_1()); 
            // InternalGrilleTxt.g:1283:2: ( rule__Rubrique__CoefficientAssignment_2_1 )
            // InternalGrilleTxt.g:1283:3: rule__Rubrique__CoefficientAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__CoefficientAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getRubriqueAccess().getCoefficientAssignment_2_1()); 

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
    // $ANTLR end "rule__Rubrique__Group_2__1__Impl"


    // $ANTLR start "rule__Rubrique__Group_4__0"
    // InternalGrilleTxt.g:1292:1: rule__Rubrique__Group_4__0 : rule__Rubrique__Group_4__0__Impl rule__Rubrique__Group_4__1 ;
    public final void rule__Rubrique__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1296:1: ( rule__Rubrique__Group_4__0__Impl rule__Rubrique__Group_4__1 )
            // InternalGrilleTxt.g:1297:2: rule__Rubrique__Group_4__0__Impl rule__Rubrique__Group_4__1
            {
            pushFollow(FOLLOW_9);
            rule__Rubrique__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_4__1();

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
    // $ANTLR end "rule__Rubrique__Group_4__0"


    // $ANTLR start "rule__Rubrique__Group_4__0__Impl"
    // InternalGrilleTxt.g:1304:1: rule__Rubrique__Group_4__0__Impl : ( 'metaDonnees' ) ;
    public final void rule__Rubrique__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1308:1: ( ( 'metaDonnees' ) )
            // InternalGrilleTxt.g:1309:1: ( 'metaDonnees' )
            {
            // InternalGrilleTxt.g:1309:1: ( 'metaDonnees' )
            // InternalGrilleTxt.g:1310:2: 'metaDonnees'
            {
             before(grammarAccess.getRubriqueAccess().getMetaDonneesKeyword_4_0()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getMetaDonneesKeyword_4_0()); 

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
    // $ANTLR end "rule__Rubrique__Group_4__0__Impl"


    // $ANTLR start "rule__Rubrique__Group_4__1"
    // InternalGrilleTxt.g:1319:1: rule__Rubrique__Group_4__1 : rule__Rubrique__Group_4__1__Impl rule__Rubrique__Group_4__2 ;
    public final void rule__Rubrique__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1323:1: ( rule__Rubrique__Group_4__1__Impl rule__Rubrique__Group_4__2 )
            // InternalGrilleTxt.g:1324:2: rule__Rubrique__Group_4__1__Impl rule__Rubrique__Group_4__2
            {
            pushFollow(FOLLOW_13);
            rule__Rubrique__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_4__2();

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
    // $ANTLR end "rule__Rubrique__Group_4__1"


    // $ANTLR start "rule__Rubrique__Group_4__1__Impl"
    // InternalGrilleTxt.g:1331:1: rule__Rubrique__Group_4__1__Impl : ( '{' ) ;
    public final void rule__Rubrique__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1335:1: ( ( '{' ) )
            // InternalGrilleTxt.g:1336:1: ( '{' )
            {
            // InternalGrilleTxt.g:1336:1: ( '{' )
            // InternalGrilleTxt.g:1337:2: '{'
            {
             before(grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_4_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_4_1()); 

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
    // $ANTLR end "rule__Rubrique__Group_4__1__Impl"


    // $ANTLR start "rule__Rubrique__Group_4__2"
    // InternalGrilleTxt.g:1346:1: rule__Rubrique__Group_4__2 : rule__Rubrique__Group_4__2__Impl rule__Rubrique__Group_4__3 ;
    public final void rule__Rubrique__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1350:1: ( rule__Rubrique__Group_4__2__Impl rule__Rubrique__Group_4__3 )
            // InternalGrilleTxt.g:1351:2: rule__Rubrique__Group_4__2__Impl rule__Rubrique__Group_4__3
            {
            pushFollow(FOLLOW_13);
            rule__Rubrique__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_4__3();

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
    // $ANTLR end "rule__Rubrique__Group_4__2"


    // $ANTLR start "rule__Rubrique__Group_4__2__Impl"
    // InternalGrilleTxt.g:1358:1: rule__Rubrique__Group_4__2__Impl : ( ( rule__Rubrique__MetaDonneesAssignment_4_2 )* ) ;
    public final void rule__Rubrique__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1362:1: ( ( ( rule__Rubrique__MetaDonneesAssignment_4_2 )* ) )
            // InternalGrilleTxt.g:1363:1: ( ( rule__Rubrique__MetaDonneesAssignment_4_2 )* )
            {
            // InternalGrilleTxt.g:1363:1: ( ( rule__Rubrique__MetaDonneesAssignment_4_2 )* )
            // InternalGrilleTxt.g:1364:2: ( rule__Rubrique__MetaDonneesAssignment_4_2 )*
            {
             before(grammarAccess.getRubriqueAccess().getMetaDonneesAssignment_4_2()); 
            // InternalGrilleTxt.g:1365:2: ( rule__Rubrique__MetaDonneesAssignment_4_2 )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==RULE_STRING) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // InternalGrilleTxt.g:1365:3: rule__Rubrique__MetaDonneesAssignment_4_2
            	    {
            	    pushFollow(FOLLOW_14);
            	    rule__Rubrique__MetaDonneesAssignment_4_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);

             after(grammarAccess.getRubriqueAccess().getMetaDonneesAssignment_4_2()); 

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
    // $ANTLR end "rule__Rubrique__Group_4__2__Impl"


    // $ANTLR start "rule__Rubrique__Group_4__3"
    // InternalGrilleTxt.g:1373:1: rule__Rubrique__Group_4__3 : rule__Rubrique__Group_4__3__Impl ;
    public final void rule__Rubrique__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1377:1: ( rule__Rubrique__Group_4__3__Impl )
            // InternalGrilleTxt.g:1378:2: rule__Rubrique__Group_4__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Rubrique__Group_4__3__Impl();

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
    // $ANTLR end "rule__Rubrique__Group_4__3"


    // $ANTLR start "rule__Rubrique__Group_4__3__Impl"
    // InternalGrilleTxt.g:1384:1: rule__Rubrique__Group_4__3__Impl : ( '}' ) ;
    public final void rule__Rubrique__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1388:1: ( ( '}' ) )
            // InternalGrilleTxt.g:1389:1: ( '}' )
            {
            // InternalGrilleTxt.g:1389:1: ( '}' )
            // InternalGrilleTxt.g:1390:2: '}'
            {
             before(grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_4_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_4_3()); 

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
    // $ANTLR end "rule__Rubrique__Group_4__3__Impl"


    // $ANTLR start "rule__Critere__Group__0"
    // InternalGrilleTxt.g:1400:1: rule__Critere__Group__0 : rule__Critere__Group__0__Impl rule__Critere__Group__1 ;
    public final void rule__Critere__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1404:1: ( rule__Critere__Group__0__Impl rule__Critere__Group__1 )
            // InternalGrilleTxt.g:1405:2: rule__Critere__Group__0__Impl rule__Critere__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Critere__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__1();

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
    // $ANTLR end "rule__Critere__Group__0"


    // $ANTLR start "rule__Critere__Group__0__Impl"
    // InternalGrilleTxt.g:1412:1: rule__Critere__Group__0__Impl : ( 'critere' ) ;
    public final void rule__Critere__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1416:1: ( ( 'critere' ) )
            // InternalGrilleTxt.g:1417:1: ( 'critere' )
            {
            // InternalGrilleTxt.g:1417:1: ( 'critere' )
            // InternalGrilleTxt.g:1418:2: 'critere'
            {
             before(grammarAccess.getCritereAccess().getCritereKeyword_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getCritereAccess().getCritereKeyword_0()); 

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
    // $ANTLR end "rule__Critere__Group__0__Impl"


    // $ANTLR start "rule__Critere__Group__1"
    // InternalGrilleTxt.g:1427:1: rule__Critere__Group__1 : rule__Critere__Group__1__Impl rule__Critere__Group__2 ;
    public final void rule__Critere__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1431:1: ( rule__Critere__Group__1__Impl rule__Critere__Group__2 )
            // InternalGrilleTxt.g:1432:2: rule__Critere__Group__1__Impl rule__Critere__Group__2
            {
            pushFollow(FOLLOW_21);
            rule__Critere__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__2();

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
    // $ANTLR end "rule__Critere__Group__1"


    // $ANTLR start "rule__Critere__Group__1__Impl"
    // InternalGrilleTxt.g:1439:1: rule__Critere__Group__1__Impl : ( ( rule__Critere__NomAssignment_1 ) ) ;
    public final void rule__Critere__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1443:1: ( ( ( rule__Critere__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:1444:1: ( ( rule__Critere__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:1444:1: ( ( rule__Critere__NomAssignment_1 ) )
            // InternalGrilleTxt.g:1445:2: ( rule__Critere__NomAssignment_1 )
            {
             before(grammarAccess.getCritereAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:1446:2: ( rule__Critere__NomAssignment_1 )
            // InternalGrilleTxt.g:1446:3: rule__Critere__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Critere__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__Critere__Group__1__Impl"


    // $ANTLR start "rule__Critere__Group__2"
    // InternalGrilleTxt.g:1454:1: rule__Critere__Group__2 : rule__Critere__Group__2__Impl rule__Critere__Group__3 ;
    public final void rule__Critere__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1458:1: ( rule__Critere__Group__2__Impl rule__Critere__Group__3 )
            // InternalGrilleTxt.g:1459:2: rule__Critere__Group__2__Impl rule__Critere__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Critere__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__3();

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
    // $ANTLR end "rule__Critere__Group__2"


    // $ANTLR start "rule__Critere__Group__2__Impl"
    // InternalGrilleTxt.g:1466:1: rule__Critere__Group__2__Impl : ( 'coefficient' ) ;
    public final void rule__Critere__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1470:1: ( ( 'coefficient' ) )
            // InternalGrilleTxt.g:1471:1: ( 'coefficient' )
            {
            // InternalGrilleTxt.g:1471:1: ( 'coefficient' )
            // InternalGrilleTxt.g:1472:2: 'coefficient'
            {
             before(grammarAccess.getCritereAccess().getCoefficientKeyword_2()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getCritereAccess().getCoefficientKeyword_2()); 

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
    // $ANTLR end "rule__Critere__Group__2__Impl"


    // $ANTLR start "rule__Critere__Group__3"
    // InternalGrilleTxt.g:1481:1: rule__Critere__Group__3 : rule__Critere__Group__3__Impl rule__Critere__Group__4 ;
    public final void rule__Critere__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1485:1: ( rule__Critere__Group__3__Impl rule__Critere__Group__4 )
            // InternalGrilleTxt.g:1486:2: rule__Critere__Group__3__Impl rule__Critere__Group__4
            {
            pushFollow(FOLLOW_22);
            rule__Critere__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__4();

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
    // $ANTLR end "rule__Critere__Group__3"


    // $ANTLR start "rule__Critere__Group__3__Impl"
    // InternalGrilleTxt.g:1493:1: rule__Critere__Group__3__Impl : ( ( rule__Critere__CoefficientAssignment_3 ) ) ;
    public final void rule__Critere__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1497:1: ( ( ( rule__Critere__CoefficientAssignment_3 ) ) )
            // InternalGrilleTxt.g:1498:1: ( ( rule__Critere__CoefficientAssignment_3 ) )
            {
            // InternalGrilleTxt.g:1498:1: ( ( rule__Critere__CoefficientAssignment_3 ) )
            // InternalGrilleTxt.g:1499:2: ( rule__Critere__CoefficientAssignment_3 )
            {
             before(grammarAccess.getCritereAccess().getCoefficientAssignment_3()); 
            // InternalGrilleTxt.g:1500:2: ( rule__Critere__CoefficientAssignment_3 )
            // InternalGrilleTxt.g:1500:3: rule__Critere__CoefficientAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Critere__CoefficientAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getCoefficientAssignment_3()); 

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
    // $ANTLR end "rule__Critere__Group__3__Impl"


    // $ANTLR start "rule__Critere__Group__4"
    // InternalGrilleTxt.g:1508:1: rule__Critere__Group__4 : rule__Critere__Group__4__Impl rule__Critere__Group__5 ;
    public final void rule__Critere__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1512:1: ( rule__Critere__Group__4__Impl rule__Critere__Group__5 )
            // InternalGrilleTxt.g:1513:2: rule__Critere__Group__4__Impl rule__Critere__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__Critere__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__5();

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
    // $ANTLR end "rule__Critere__Group__4"


    // $ANTLR start "rule__Critere__Group__4__Impl"
    // InternalGrilleTxt.g:1520:1: rule__Critere__Group__4__Impl : ( 'echelle' ) ;
    public final void rule__Critere__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1524:1: ( ( 'echelle' ) )
            // InternalGrilleTxt.g:1525:1: ( 'echelle' )
            {
            // InternalGrilleTxt.g:1525:1: ( 'echelle' )
            // InternalGrilleTxt.g:1526:2: 'echelle'
            {
             before(grammarAccess.getCritereAccess().getEchelleKeyword_4()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getCritereAccess().getEchelleKeyword_4()); 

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
    // $ANTLR end "rule__Critere__Group__4__Impl"


    // $ANTLR start "rule__Critere__Group__5"
    // InternalGrilleTxt.g:1535:1: rule__Critere__Group__5 : rule__Critere__Group__5__Impl rule__Critere__Group__6 ;
    public final void rule__Critere__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1539:1: ( rule__Critere__Group__5__Impl rule__Critere__Group__6 )
            // InternalGrilleTxt.g:1540:2: rule__Critere__Group__5__Impl rule__Critere__Group__6
            {
            pushFollow(FOLLOW_23);
            rule__Critere__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group__6();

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
    // $ANTLR end "rule__Critere__Group__5"


    // $ANTLR start "rule__Critere__Group__5__Impl"
    // InternalGrilleTxt.g:1547:1: rule__Critere__Group__5__Impl : ( ( rule__Critere__EchelleAssignment_5 ) ) ;
    public final void rule__Critere__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1551:1: ( ( ( rule__Critere__EchelleAssignment_5 ) ) )
            // InternalGrilleTxt.g:1552:1: ( ( rule__Critere__EchelleAssignment_5 ) )
            {
            // InternalGrilleTxt.g:1552:1: ( ( rule__Critere__EchelleAssignment_5 ) )
            // InternalGrilleTxt.g:1553:2: ( rule__Critere__EchelleAssignment_5 )
            {
             before(grammarAccess.getCritereAccess().getEchelleAssignment_5()); 
            // InternalGrilleTxt.g:1554:2: ( rule__Critere__EchelleAssignment_5 )
            // InternalGrilleTxt.g:1554:3: rule__Critere__EchelleAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Critere__EchelleAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getEchelleAssignment_5()); 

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
    // $ANTLR end "rule__Critere__Group__5__Impl"


    // $ANTLR start "rule__Critere__Group__6"
    // InternalGrilleTxt.g:1562:1: rule__Critere__Group__6 : rule__Critere__Group__6__Impl ;
    public final void rule__Critere__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1566:1: ( rule__Critere__Group__6__Impl )
            // InternalGrilleTxt.g:1567:2: rule__Critere__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Critere__Group__6__Impl();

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
    // $ANTLR end "rule__Critere__Group__6"


    // $ANTLR start "rule__Critere__Group__6__Impl"
    // InternalGrilleTxt.g:1573:1: rule__Critere__Group__6__Impl : ( ( rule__Critere__Group_6__0 )? ) ;
    public final void rule__Critere__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1577:1: ( ( ( rule__Critere__Group_6__0 )? ) )
            // InternalGrilleTxt.g:1578:1: ( ( rule__Critere__Group_6__0 )? )
            {
            // InternalGrilleTxt.g:1578:1: ( ( rule__Critere__Group_6__0 )? )
            // InternalGrilleTxt.g:1579:2: ( rule__Critere__Group_6__0 )?
            {
             before(grammarAccess.getCritereAccess().getGroup_6()); 
            // InternalGrilleTxt.g:1580:2: ( rule__Critere__Group_6__0 )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==37) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalGrilleTxt.g:1580:3: rule__Critere__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Critere__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCritereAccess().getGroup_6()); 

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
    // $ANTLR end "rule__Critere__Group__6__Impl"


    // $ANTLR start "rule__Critere__Group_6__0"
    // InternalGrilleTxt.g:1589:1: rule__Critere__Group_6__0 : rule__Critere__Group_6__0__Impl rule__Critere__Group_6__1 ;
    public final void rule__Critere__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1593:1: ( rule__Critere__Group_6__0__Impl rule__Critere__Group_6__1 )
            // InternalGrilleTxt.g:1594:2: rule__Critere__Group_6__0__Impl rule__Critere__Group_6__1
            {
            pushFollow(FOLLOW_24);
            rule__Critere__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Critere__Group_6__1();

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
    // $ANTLR end "rule__Critere__Group_6__0"


    // $ANTLR start "rule__Critere__Group_6__0__Impl"
    // InternalGrilleTxt.g:1601:1: rule__Critere__Group_6__0__Impl : ( ( rule__Critere__AutomatiqueAssignment_6_0 ) ) ;
    public final void rule__Critere__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1605:1: ( ( ( rule__Critere__AutomatiqueAssignment_6_0 ) ) )
            // InternalGrilleTxt.g:1606:1: ( ( rule__Critere__AutomatiqueAssignment_6_0 ) )
            {
            // InternalGrilleTxt.g:1606:1: ( ( rule__Critere__AutomatiqueAssignment_6_0 ) )
            // InternalGrilleTxt.g:1607:2: ( rule__Critere__AutomatiqueAssignment_6_0 )
            {
             before(grammarAccess.getCritereAccess().getAutomatiqueAssignment_6_0()); 
            // InternalGrilleTxt.g:1608:2: ( rule__Critere__AutomatiqueAssignment_6_0 )
            // InternalGrilleTxt.g:1608:3: rule__Critere__AutomatiqueAssignment_6_0
            {
            pushFollow(FOLLOW_2);
            rule__Critere__AutomatiqueAssignment_6_0();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getAutomatiqueAssignment_6_0()); 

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
    // $ANTLR end "rule__Critere__Group_6__0__Impl"


    // $ANTLR start "rule__Critere__Group_6__1"
    // InternalGrilleTxt.g:1616:1: rule__Critere__Group_6__1 : rule__Critere__Group_6__1__Impl ;
    public final void rule__Critere__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1620:1: ( rule__Critere__Group_6__1__Impl )
            // InternalGrilleTxt.g:1621:2: rule__Critere__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Critere__Group_6__1__Impl();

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
    // $ANTLR end "rule__Critere__Group_6__1"


    // $ANTLR start "rule__Critere__Group_6__1__Impl"
    // InternalGrilleTxt.g:1627:1: rule__Critere__Group_6__1__Impl : ( ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 ) ) ;
    public final void rule__Critere__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1631:1: ( ( ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 ) ) )
            // InternalGrilleTxt.g:1632:1: ( ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 ) )
            {
            // InternalGrilleTxt.g:1632:1: ( ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 ) )
            // InternalGrilleTxt.g:1633:2: ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 )
            {
             before(grammarAccess.getCritereAccess().getEvaluationAutomatiqueAssignment_6_1()); 
            // InternalGrilleTxt.g:1634:2: ( rule__Critere__EvaluationAutomatiqueAssignment_6_1 )
            // InternalGrilleTxt.g:1634:3: rule__Critere__EvaluationAutomatiqueAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__Critere__EvaluationAutomatiqueAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getCritereAccess().getEvaluationAutomatiqueAssignment_6_1()); 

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
    // $ANTLR end "rule__Critere__Group_6__1__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__0"
    // InternalGrilleTxt.g:1643:1: rule__EvaluationAutomatique__Group__0 : rule__EvaluationAutomatique__Group__0__Impl rule__EvaluationAutomatique__Group__1 ;
    public final void rule__EvaluationAutomatique__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1647:1: ( rule__EvaluationAutomatique__Group__0__Impl rule__EvaluationAutomatique__Group__1 )
            // InternalGrilleTxt.g:1648:2: rule__EvaluationAutomatique__Group__0__Impl rule__EvaluationAutomatique__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__EvaluationAutomatique__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__1();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__0"


    // $ANTLR start "rule__EvaluationAutomatique__Group__0__Impl"
    // InternalGrilleTxt.g:1655:1: rule__EvaluationAutomatique__Group__0__Impl : ( 'script' ) ;
    public final void rule__EvaluationAutomatique__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1659:1: ( ( 'script' ) )
            // InternalGrilleTxt.g:1660:1: ( 'script' )
            {
            // InternalGrilleTxt.g:1660:1: ( 'script' )
            // InternalGrilleTxt.g:1661:2: 'script'
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getScriptKeyword_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getScriptKeyword_0()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__0__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__1"
    // InternalGrilleTxt.g:1670:1: rule__EvaluationAutomatique__Group__1 : rule__EvaluationAutomatique__Group__1__Impl rule__EvaluationAutomatique__Group__2 ;
    public final void rule__EvaluationAutomatique__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1674:1: ( rule__EvaluationAutomatique__Group__1__Impl rule__EvaluationAutomatique__Group__2 )
            // InternalGrilleTxt.g:1675:2: rule__EvaluationAutomatique__Group__1__Impl rule__EvaluationAutomatique__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__EvaluationAutomatique__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__2();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__1"


    // $ANTLR start "rule__EvaluationAutomatique__Group__1__Impl"
    // InternalGrilleTxt.g:1682:1: rule__EvaluationAutomatique__Group__1__Impl : ( ( rule__EvaluationAutomatique__ScriptAssignment_1 ) ) ;
    public final void rule__EvaluationAutomatique__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1686:1: ( ( ( rule__EvaluationAutomatique__ScriptAssignment_1 ) ) )
            // InternalGrilleTxt.g:1687:1: ( ( rule__EvaluationAutomatique__ScriptAssignment_1 ) )
            {
            // InternalGrilleTxt.g:1687:1: ( ( rule__EvaluationAutomatique__ScriptAssignment_1 ) )
            // InternalGrilleTxt.g:1688:2: ( rule__EvaluationAutomatique__ScriptAssignment_1 )
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getScriptAssignment_1()); 
            // InternalGrilleTxt.g:1689:2: ( rule__EvaluationAutomatique__ScriptAssignment_1 )
            // InternalGrilleTxt.g:1689:3: rule__EvaluationAutomatique__ScriptAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__ScriptAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getEvaluationAutomatiqueAccess().getScriptAssignment_1()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__1__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__2"
    // InternalGrilleTxt.g:1697:1: rule__EvaluationAutomatique__Group__2 : rule__EvaluationAutomatique__Group__2__Impl rule__EvaluationAutomatique__Group__3 ;
    public final void rule__EvaluationAutomatique__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1701:1: ( rule__EvaluationAutomatique__Group__2__Impl rule__EvaluationAutomatique__Group__3 )
            // InternalGrilleTxt.g:1702:2: rule__EvaluationAutomatique__Group__2__Impl rule__EvaluationAutomatique__Group__3
            {
            pushFollow(FOLLOW_7);
            rule__EvaluationAutomatique__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__3();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__2"


    // $ANTLR start "rule__EvaluationAutomatique__Group__2__Impl"
    // InternalGrilleTxt.g:1709:1: rule__EvaluationAutomatique__Group__2__Impl : ( 'trace' ) ;
    public final void rule__EvaluationAutomatique__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1713:1: ( ( 'trace' ) )
            // InternalGrilleTxt.g:1714:1: ( 'trace' )
            {
            // InternalGrilleTxt.g:1714:1: ( 'trace' )
            // InternalGrilleTxt.g:1715:2: 'trace'
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getTraceKeyword_2()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getTraceKeyword_2()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__2__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__3"
    // InternalGrilleTxt.g:1724:1: rule__EvaluationAutomatique__Group__3 : rule__EvaluationAutomatique__Group__3__Impl rule__EvaluationAutomatique__Group__4 ;
    public final void rule__EvaluationAutomatique__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1728:1: ( rule__EvaluationAutomatique__Group__3__Impl rule__EvaluationAutomatique__Group__4 )
            // InternalGrilleTxt.g:1729:2: rule__EvaluationAutomatique__Group__3__Impl rule__EvaluationAutomatique__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__EvaluationAutomatique__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__4();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__3"


    // $ANTLR start "rule__EvaluationAutomatique__Group__3__Impl"
    // InternalGrilleTxt.g:1736:1: rule__EvaluationAutomatique__Group__3__Impl : ( ( rule__EvaluationAutomatique__TraceFichierAssignment_3 ) ) ;
    public final void rule__EvaluationAutomatique__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1740:1: ( ( ( rule__EvaluationAutomatique__TraceFichierAssignment_3 ) ) )
            // InternalGrilleTxt.g:1741:1: ( ( rule__EvaluationAutomatique__TraceFichierAssignment_3 ) )
            {
            // InternalGrilleTxt.g:1741:1: ( ( rule__EvaluationAutomatique__TraceFichierAssignment_3 ) )
            // InternalGrilleTxt.g:1742:2: ( rule__EvaluationAutomatique__TraceFichierAssignment_3 )
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getTraceFichierAssignment_3()); 
            // InternalGrilleTxt.g:1743:2: ( rule__EvaluationAutomatique__TraceFichierAssignment_3 )
            // InternalGrilleTxt.g:1743:3: rule__EvaluationAutomatique__TraceFichierAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__TraceFichierAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getEvaluationAutomatiqueAccess().getTraceFichierAssignment_3()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__3__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__4"
    // InternalGrilleTxt.g:1751:1: rule__EvaluationAutomatique__Group__4 : rule__EvaluationAutomatique__Group__4__Impl rule__EvaluationAutomatique__Group__5 ;
    public final void rule__EvaluationAutomatique__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1755:1: ( rule__EvaluationAutomatique__Group__4__Impl rule__EvaluationAutomatique__Group__5 )
            // InternalGrilleTxt.g:1756:2: rule__EvaluationAutomatique__Group__4__Impl rule__EvaluationAutomatique__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__EvaluationAutomatique__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__5();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__4"


    // $ANTLR start "rule__EvaluationAutomatique__Group__4__Impl"
    // InternalGrilleTxt.g:1763:1: rule__EvaluationAutomatique__Group__4__Impl : ( 'regle' ) ;
    public final void rule__EvaluationAutomatique__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1767:1: ( ( 'regle' ) )
            // InternalGrilleTxt.g:1768:1: ( 'regle' )
            {
            // InternalGrilleTxt.g:1768:1: ( 'regle' )
            // InternalGrilleTxt.g:1769:2: 'regle'
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getRegleKeyword_4()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getRegleKeyword_4()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__4__Impl"


    // $ANTLR start "rule__EvaluationAutomatique__Group__5"
    // InternalGrilleTxt.g:1778:1: rule__EvaluationAutomatique__Group__5 : rule__EvaluationAutomatique__Group__5__Impl ;
    public final void rule__EvaluationAutomatique__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1782:1: ( rule__EvaluationAutomatique__Group__5__Impl )
            // InternalGrilleTxt.g:1783:2: rule__EvaluationAutomatique__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__Group__5__Impl();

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__5"


    // $ANTLR start "rule__EvaluationAutomatique__Group__5__Impl"
    // InternalGrilleTxt.g:1789:1: rule__EvaluationAutomatique__Group__5__Impl : ( ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 ) ) ;
    public final void rule__EvaluationAutomatique__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1793:1: ( ( ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 ) ) )
            // InternalGrilleTxt.g:1794:1: ( ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 ) )
            {
            // InternalGrilleTxt.g:1794:1: ( ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 ) )
            // InternalGrilleTxt.g:1795:2: ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 )
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getRegleExtractionAssignment_5()); 
            // InternalGrilleTxt.g:1796:2: ( rule__EvaluationAutomatique__RegleExtractionAssignment_5 )
            // InternalGrilleTxt.g:1796:3: rule__EvaluationAutomatique__RegleExtractionAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__EvaluationAutomatique__RegleExtractionAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getEvaluationAutomatiqueAccess().getRegleExtractionAssignment_5()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__Group__5__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group__0"
    // InternalGrilleTxt.g:1805:1: rule__EchelleBooleenne__Group__0 : rule__EchelleBooleenne__Group__0__Impl rule__EchelleBooleenne__Group__1 ;
    public final void rule__EchelleBooleenne__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1809:1: ( rule__EchelleBooleenne__Group__0__Impl rule__EchelleBooleenne__Group__1 )
            // InternalGrilleTxt.g:1810:2: rule__EchelleBooleenne__Group__0__Impl rule__EchelleBooleenne__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__EchelleBooleenne__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__1();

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
    // $ANTLR end "rule__EchelleBooleenne__Group__0"


    // $ANTLR start "rule__EchelleBooleenne__Group__0__Impl"
    // InternalGrilleTxt.g:1817:1: rule__EchelleBooleenne__Group__0__Impl : ( 'booleenne' ) ;
    public final void rule__EchelleBooleenne__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1821:1: ( ( 'booleenne' ) )
            // InternalGrilleTxt.g:1822:1: ( 'booleenne' )
            {
            // InternalGrilleTxt.g:1822:1: ( 'booleenne' )
            // InternalGrilleTxt.g:1823:2: 'booleenne'
            {
             before(grammarAccess.getEchelleBooleenneAccess().getBooleenneKeyword_0()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getEchelleBooleenneAccess().getBooleenneKeyword_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group__0__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group__1"
    // InternalGrilleTxt.g:1832:1: rule__EchelleBooleenne__Group__1 : rule__EchelleBooleenne__Group__1__Impl rule__EchelleBooleenne__Group__2 ;
    public final void rule__EchelleBooleenne__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1836:1: ( rule__EchelleBooleenne__Group__1__Impl rule__EchelleBooleenne__Group__2 )
            // InternalGrilleTxt.g:1837:2: rule__EchelleBooleenne__Group__1__Impl rule__EchelleBooleenne__Group__2
            {
            pushFollow(FOLLOW_27);
            rule__EchelleBooleenne__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__2();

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
    // $ANTLR end "rule__EchelleBooleenne__Group__1"


    // $ANTLR start "rule__EchelleBooleenne__Group__1__Impl"
    // InternalGrilleTxt.g:1844:1: rule__EchelleBooleenne__Group__1__Impl : ( ( rule__EchelleBooleenne__NomAssignment_1 ) ) ;
    public final void rule__EchelleBooleenne__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1848:1: ( ( ( rule__EchelleBooleenne__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:1849:1: ( ( rule__EchelleBooleenne__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:1849:1: ( ( rule__EchelleBooleenne__NomAssignment_1 ) )
            // InternalGrilleTxt.g:1850:2: ( rule__EchelleBooleenne__NomAssignment_1 )
            {
             before(grammarAccess.getEchelleBooleenneAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:1851:2: ( rule__EchelleBooleenne__NomAssignment_1 )
            // InternalGrilleTxt.g:1851:3: rule__EchelleBooleenne__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleBooleenneAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group__1__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group__2"
    // InternalGrilleTxt.g:1859:1: rule__EchelleBooleenne__Group__2 : rule__EchelleBooleenne__Group__2__Impl rule__EchelleBooleenne__Group__3 ;
    public final void rule__EchelleBooleenne__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1863:1: ( rule__EchelleBooleenne__Group__2__Impl rule__EchelleBooleenne__Group__3 )
            // InternalGrilleTxt.g:1864:2: rule__EchelleBooleenne__Group__2__Impl rule__EchelleBooleenne__Group__3
            {
            pushFollow(FOLLOW_27);
            rule__EchelleBooleenne__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__3();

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
    // $ANTLR end "rule__EchelleBooleenne__Group__2"


    // $ANTLR start "rule__EchelleBooleenne__Group__2__Impl"
    // InternalGrilleTxt.g:1871:1: rule__EchelleBooleenne__Group__2__Impl : ( ( rule__EchelleBooleenne__Group_2__0 )? ) ;
    public final void rule__EchelleBooleenne__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1875:1: ( ( ( rule__EchelleBooleenne__Group_2__0 )? ) )
            // InternalGrilleTxt.g:1876:1: ( ( rule__EchelleBooleenne__Group_2__0 )? )
            {
            // InternalGrilleTxt.g:1876:1: ( ( rule__EchelleBooleenne__Group_2__0 )? )
            // InternalGrilleTxt.g:1877:2: ( rule__EchelleBooleenne__Group_2__0 )?
            {
             before(grammarAccess.getEchelleBooleenneAccess().getGroup_2()); 
            // InternalGrilleTxt.g:1878:2: ( rule__EchelleBooleenne__Group_2__0 )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==28) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalGrilleTxt.g:1878:3: rule__EchelleBooleenne__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__EchelleBooleenne__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEchelleBooleenneAccess().getGroup_2()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group__2__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group__3"
    // InternalGrilleTxt.g:1886:1: rule__EchelleBooleenne__Group__3 : rule__EchelleBooleenne__Group__3__Impl rule__EchelleBooleenne__Group__4 ;
    public final void rule__EchelleBooleenne__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1890:1: ( rule__EchelleBooleenne__Group__3__Impl rule__EchelleBooleenne__Group__4 )
            // InternalGrilleTxt.g:1891:2: rule__EchelleBooleenne__Group__3__Impl rule__EchelleBooleenne__Group__4
            {
            pushFollow(FOLLOW_27);
            rule__EchelleBooleenne__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__4();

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
    // $ANTLR end "rule__EchelleBooleenne__Group__3"


    // $ANTLR start "rule__EchelleBooleenne__Group__3__Impl"
    // InternalGrilleTxt.g:1898:1: rule__EchelleBooleenne__Group__3__Impl : ( ( rule__EchelleBooleenne__Group_3__0 )? ) ;
    public final void rule__EchelleBooleenne__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1902:1: ( ( ( rule__EchelleBooleenne__Group_3__0 )? ) )
            // InternalGrilleTxt.g:1903:1: ( ( rule__EchelleBooleenne__Group_3__0 )? )
            {
            // InternalGrilleTxt.g:1903:1: ( ( rule__EchelleBooleenne__Group_3__0 )? )
            // InternalGrilleTxt.g:1904:2: ( rule__EchelleBooleenne__Group_3__0 )?
            {
             before(grammarAccess.getEchelleBooleenneAccess().getGroup_3()); 
            // InternalGrilleTxt.g:1905:2: ( rule__EchelleBooleenne__Group_3__0 )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==29) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalGrilleTxt.g:1905:3: rule__EchelleBooleenne__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__EchelleBooleenne__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEchelleBooleenneAccess().getGroup_3()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group__3__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group__4"
    // InternalGrilleTxt.g:1913:1: rule__EchelleBooleenne__Group__4 : rule__EchelleBooleenne__Group__4__Impl ;
    public final void rule__EchelleBooleenne__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1917:1: ( rule__EchelleBooleenne__Group__4__Impl )
            // InternalGrilleTxt.g:1918:2: rule__EchelleBooleenne__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group__4__Impl();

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
    // $ANTLR end "rule__EchelleBooleenne__Group__4"


    // $ANTLR start "rule__EchelleBooleenne__Group__4__Impl"
    // InternalGrilleTxt.g:1924:1: rule__EchelleBooleenne__Group__4__Impl : ( ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )? ) ;
    public final void rule__EchelleBooleenne__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1928:1: ( ( ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )? ) )
            // InternalGrilleTxt.g:1929:1: ( ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )? )
            {
            // InternalGrilleTxt.g:1929:1: ( ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )? )
            // InternalGrilleTxt.g:1930:2: ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )?
            {
             before(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseAssignment_4()); 
            // InternalGrilleTxt.g:1931:2: ( rule__EchelleBooleenne__NaAutoriseAssignment_4 )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==38) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalGrilleTxt.g:1931:3: rule__EchelleBooleenne__NaAutoriseAssignment_4
                    {
                    pushFollow(FOLLOW_2);
                    rule__EchelleBooleenne__NaAutoriseAssignment_4();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseAssignment_4()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group__4__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group_2__0"
    // InternalGrilleTxt.g:1940:1: rule__EchelleBooleenne__Group_2__0 : rule__EchelleBooleenne__Group_2__0__Impl rule__EchelleBooleenne__Group_2__1 ;
    public final void rule__EchelleBooleenne__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1944:1: ( rule__EchelleBooleenne__Group_2__0__Impl rule__EchelleBooleenne__Group_2__1 )
            // InternalGrilleTxt.g:1945:2: rule__EchelleBooleenne__Group_2__0__Impl rule__EchelleBooleenne__Group_2__1
            {
            pushFollow(FOLLOW_5);
            rule__EchelleBooleenne__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group_2__1();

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
    // $ANTLR end "rule__EchelleBooleenne__Group_2__0"


    // $ANTLR start "rule__EchelleBooleenne__Group_2__0__Impl"
    // InternalGrilleTxt.g:1952:1: rule__EchelleBooleenne__Group_2__0__Impl : ( 'vrai' ) ;
    public final void rule__EchelleBooleenne__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1956:1: ( ( 'vrai' ) )
            // InternalGrilleTxt.g:1957:1: ( 'vrai' )
            {
            // InternalGrilleTxt.g:1957:1: ( 'vrai' )
            // InternalGrilleTxt.g:1958:2: 'vrai'
            {
             before(grammarAccess.getEchelleBooleenneAccess().getVraiKeyword_2_0()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getEchelleBooleenneAccess().getVraiKeyword_2_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group_2__0__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group_2__1"
    // InternalGrilleTxt.g:1967:1: rule__EchelleBooleenne__Group_2__1 : rule__EchelleBooleenne__Group_2__1__Impl ;
    public final void rule__EchelleBooleenne__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1971:1: ( rule__EchelleBooleenne__Group_2__1__Impl )
            // InternalGrilleTxt.g:1972:2: rule__EchelleBooleenne__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group_2__1__Impl();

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
    // $ANTLR end "rule__EchelleBooleenne__Group_2__1"


    // $ANTLR start "rule__EchelleBooleenne__Group_2__1__Impl"
    // InternalGrilleTxt.g:1978:1: rule__EchelleBooleenne__Group_2__1__Impl : ( ( rule__EchelleBooleenne__VraiAssignment_2_1 ) ) ;
    public final void rule__EchelleBooleenne__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1982:1: ( ( ( rule__EchelleBooleenne__VraiAssignment_2_1 ) ) )
            // InternalGrilleTxt.g:1983:1: ( ( rule__EchelleBooleenne__VraiAssignment_2_1 ) )
            {
            // InternalGrilleTxt.g:1983:1: ( ( rule__EchelleBooleenne__VraiAssignment_2_1 ) )
            // InternalGrilleTxt.g:1984:2: ( rule__EchelleBooleenne__VraiAssignment_2_1 )
            {
             before(grammarAccess.getEchelleBooleenneAccess().getVraiAssignment_2_1()); 
            // InternalGrilleTxt.g:1985:2: ( rule__EchelleBooleenne__VraiAssignment_2_1 )
            // InternalGrilleTxt.g:1985:3: rule__EchelleBooleenne__VraiAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__VraiAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleBooleenneAccess().getVraiAssignment_2_1()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group_2__1__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group_3__0"
    // InternalGrilleTxt.g:1994:1: rule__EchelleBooleenne__Group_3__0 : rule__EchelleBooleenne__Group_3__0__Impl rule__EchelleBooleenne__Group_3__1 ;
    public final void rule__EchelleBooleenne__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:1998:1: ( rule__EchelleBooleenne__Group_3__0__Impl rule__EchelleBooleenne__Group_3__1 )
            // InternalGrilleTxt.g:1999:2: rule__EchelleBooleenne__Group_3__0__Impl rule__EchelleBooleenne__Group_3__1
            {
            pushFollow(FOLLOW_5);
            rule__EchelleBooleenne__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group_3__1();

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
    // $ANTLR end "rule__EchelleBooleenne__Group_3__0"


    // $ANTLR start "rule__EchelleBooleenne__Group_3__0__Impl"
    // InternalGrilleTxt.g:2006:1: rule__EchelleBooleenne__Group_3__0__Impl : ( 'faux' ) ;
    public final void rule__EchelleBooleenne__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2010:1: ( ( 'faux' ) )
            // InternalGrilleTxt.g:2011:1: ( 'faux' )
            {
            // InternalGrilleTxt.g:2011:1: ( 'faux' )
            // InternalGrilleTxt.g:2012:2: 'faux'
            {
             before(grammarAccess.getEchelleBooleenneAccess().getFauxKeyword_3_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getEchelleBooleenneAccess().getFauxKeyword_3_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group_3__0__Impl"


    // $ANTLR start "rule__EchelleBooleenne__Group_3__1"
    // InternalGrilleTxt.g:2021:1: rule__EchelleBooleenne__Group_3__1 : rule__EchelleBooleenne__Group_3__1__Impl ;
    public final void rule__EchelleBooleenne__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2025:1: ( rule__EchelleBooleenne__Group_3__1__Impl )
            // InternalGrilleTxt.g:2026:2: rule__EchelleBooleenne__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__Group_3__1__Impl();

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
    // $ANTLR end "rule__EchelleBooleenne__Group_3__1"


    // $ANTLR start "rule__EchelleBooleenne__Group_3__1__Impl"
    // InternalGrilleTxt.g:2032:1: rule__EchelleBooleenne__Group_3__1__Impl : ( ( rule__EchelleBooleenne__FauxAssignment_3_1 ) ) ;
    public final void rule__EchelleBooleenne__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2036:1: ( ( ( rule__EchelleBooleenne__FauxAssignment_3_1 ) ) )
            // InternalGrilleTxt.g:2037:1: ( ( rule__EchelleBooleenne__FauxAssignment_3_1 ) )
            {
            // InternalGrilleTxt.g:2037:1: ( ( rule__EchelleBooleenne__FauxAssignment_3_1 ) )
            // InternalGrilleTxt.g:2038:2: ( rule__EchelleBooleenne__FauxAssignment_3_1 )
            {
             before(grammarAccess.getEchelleBooleenneAccess().getFauxAssignment_3_1()); 
            // InternalGrilleTxt.g:2039:2: ( rule__EchelleBooleenne__FauxAssignment_3_1 )
            // InternalGrilleTxt.g:2039:3: rule__EchelleBooleenne__FauxAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleBooleenne__FauxAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleBooleenneAccess().getFauxAssignment_3_1()); 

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
    // $ANTLR end "rule__EchelleBooleenne__Group_3__1__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__0"
    // InternalGrilleTxt.g:2048:1: rule__EchelleEnumeree__Group__0 : rule__EchelleEnumeree__Group__0__Impl rule__EchelleEnumeree__Group__1 ;
    public final void rule__EchelleEnumeree__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2052:1: ( rule__EchelleEnumeree__Group__0__Impl rule__EchelleEnumeree__Group__1 )
            // InternalGrilleTxt.g:2053:2: rule__EchelleEnumeree__Group__0__Impl rule__EchelleEnumeree__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__EchelleEnumeree__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__1();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__0"


    // $ANTLR start "rule__EchelleEnumeree__Group__0__Impl"
    // InternalGrilleTxt.g:2060:1: rule__EchelleEnumeree__Group__0__Impl : ( 'enumeree' ) ;
    public final void rule__EchelleEnumeree__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2064:1: ( ( 'enumeree' ) )
            // InternalGrilleTxt.g:2065:1: ( 'enumeree' )
            {
            // InternalGrilleTxt.g:2065:1: ( 'enumeree' )
            // InternalGrilleTxt.g:2066:2: 'enumeree'
            {
             before(grammarAccess.getEchelleEnumereeAccess().getEnumereeKeyword_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getEchelleEnumereeAccess().getEnumereeKeyword_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__0__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__1"
    // InternalGrilleTxt.g:2075:1: rule__EchelleEnumeree__Group__1 : rule__EchelleEnumeree__Group__1__Impl rule__EchelleEnumeree__Group__2 ;
    public final void rule__EchelleEnumeree__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2079:1: ( rule__EchelleEnumeree__Group__1__Impl rule__EchelleEnumeree__Group__2 )
            // InternalGrilleTxt.g:2080:2: rule__EchelleEnumeree__Group__1__Impl rule__EchelleEnumeree__Group__2
            {
            pushFollow(FOLLOW_28);
            rule__EchelleEnumeree__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__2();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__1"


    // $ANTLR start "rule__EchelleEnumeree__Group__1__Impl"
    // InternalGrilleTxt.g:2087:1: rule__EchelleEnumeree__Group__1__Impl : ( ( rule__EchelleEnumeree__NomAssignment_1 ) ) ;
    public final void rule__EchelleEnumeree__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2091:1: ( ( ( rule__EchelleEnumeree__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:2092:1: ( ( rule__EchelleEnumeree__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:2092:1: ( ( rule__EchelleEnumeree__NomAssignment_1 ) )
            // InternalGrilleTxt.g:2093:2: ( rule__EchelleEnumeree__NomAssignment_1 )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:2094:2: ( rule__EchelleEnumeree__NomAssignment_1 )
            // InternalGrilleTxt.g:2094:3: rule__EchelleEnumeree__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleEnumereeAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__1__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__2"
    // InternalGrilleTxt.g:2102:1: rule__EchelleEnumeree__Group__2 : rule__EchelleEnumeree__Group__2__Impl rule__EchelleEnumeree__Group__3 ;
    public final void rule__EchelleEnumeree__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2106:1: ( rule__EchelleEnumeree__Group__2__Impl rule__EchelleEnumeree__Group__3 )
            // InternalGrilleTxt.g:2107:2: rule__EchelleEnumeree__Group__2__Impl rule__EchelleEnumeree__Group__3
            {
            pushFollow(FOLLOW_28);
            rule__EchelleEnumeree__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__3();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__2"


    // $ANTLR start "rule__EchelleEnumeree__Group__2__Impl"
    // InternalGrilleTxt.g:2114:1: rule__EchelleEnumeree__Group__2__Impl : ( ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )? ) ;
    public final void rule__EchelleEnumeree__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2118:1: ( ( ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )? ) )
            // InternalGrilleTxt.g:2119:1: ( ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )? )
            {
            // InternalGrilleTxt.g:2119:1: ( ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )? )
            // InternalGrilleTxt.g:2120:2: ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )?
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseAssignment_2()); 
            // InternalGrilleTxt.g:2121:2: ( rule__EchelleEnumeree__NaAutoriseAssignment_2 )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==38) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalGrilleTxt.g:2121:3: rule__EchelleEnumeree__NaAutoriseAssignment_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__EchelleEnumeree__NaAutoriseAssignment_2();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseAssignment_2()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__2__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__3"
    // InternalGrilleTxt.g:2129:1: rule__EchelleEnumeree__Group__3 : rule__EchelleEnumeree__Group__3__Impl rule__EchelleEnumeree__Group__4 ;
    public final void rule__EchelleEnumeree__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2133:1: ( rule__EchelleEnumeree__Group__3__Impl rule__EchelleEnumeree__Group__4 )
            // InternalGrilleTxt.g:2134:2: rule__EchelleEnumeree__Group__3__Impl rule__EchelleEnumeree__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__EchelleEnumeree__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__4();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__3"


    // $ANTLR start "rule__EchelleEnumeree__Group__3__Impl"
    // InternalGrilleTxt.g:2141:1: rule__EchelleEnumeree__Group__3__Impl : ( '{' ) ;
    public final void rule__EchelleEnumeree__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2145:1: ( ( '{' ) )
            // InternalGrilleTxt.g:2146:1: ( '{' )
            {
            // InternalGrilleTxt.g:2146:1: ( '{' )
            // InternalGrilleTxt.g:2147:2: '{'
            {
             before(grammarAccess.getEchelleEnumereeAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getEchelleEnumereeAccess().getLeftCurlyBracketKeyword_3()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__3__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__4"
    // InternalGrilleTxt.g:2156:1: rule__EchelleEnumeree__Group__4 : rule__EchelleEnumeree__Group__4__Impl rule__EchelleEnumeree__Group__5 ;
    public final void rule__EchelleEnumeree__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2160:1: ( rule__EchelleEnumeree__Group__4__Impl rule__EchelleEnumeree__Group__5 )
            // InternalGrilleTxt.g:2161:2: rule__EchelleEnumeree__Group__4__Impl rule__EchelleEnumeree__Group__5
            {
            pushFollow(FOLLOW_29);
            rule__EchelleEnumeree__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__5();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__4"


    // $ANTLR start "rule__EchelleEnumeree__Group__4__Impl"
    // InternalGrilleTxt.g:2168:1: rule__EchelleEnumeree__Group__4__Impl : ( ( rule__EchelleEnumeree__NiveauxAssignment_4 ) ) ;
    public final void rule__EchelleEnumeree__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2172:1: ( ( ( rule__EchelleEnumeree__NiveauxAssignment_4 ) ) )
            // InternalGrilleTxt.g:2173:1: ( ( rule__EchelleEnumeree__NiveauxAssignment_4 ) )
            {
            // InternalGrilleTxt.g:2173:1: ( ( rule__EchelleEnumeree__NiveauxAssignment_4 ) )
            // InternalGrilleTxt.g:2174:2: ( rule__EchelleEnumeree__NiveauxAssignment_4 )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNiveauxAssignment_4()); 
            // InternalGrilleTxt.g:2175:2: ( rule__EchelleEnumeree__NiveauxAssignment_4 )
            // InternalGrilleTxt.g:2175:3: rule__EchelleEnumeree__NiveauxAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__NiveauxAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getEchelleEnumereeAccess().getNiveauxAssignment_4()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__4__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__5"
    // InternalGrilleTxt.g:2183:1: rule__EchelleEnumeree__Group__5 : rule__EchelleEnumeree__Group__5__Impl rule__EchelleEnumeree__Group__6 ;
    public final void rule__EchelleEnumeree__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2187:1: ( rule__EchelleEnumeree__Group__5__Impl rule__EchelleEnumeree__Group__6 )
            // InternalGrilleTxt.g:2188:2: rule__EchelleEnumeree__Group__5__Impl rule__EchelleEnumeree__Group__6
            {
            pushFollow(FOLLOW_11);
            rule__EchelleEnumeree__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__6();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__5"


    // $ANTLR start "rule__EchelleEnumeree__Group__5__Impl"
    // InternalGrilleTxt.g:2195:1: rule__EchelleEnumeree__Group__5__Impl : ( ( ( rule__EchelleEnumeree__Group_5__0 ) ) ( ( rule__EchelleEnumeree__Group_5__0 )* ) ) ;
    public final void rule__EchelleEnumeree__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2199:1: ( ( ( ( rule__EchelleEnumeree__Group_5__0 ) ) ( ( rule__EchelleEnumeree__Group_5__0 )* ) ) )
            // InternalGrilleTxt.g:2200:1: ( ( ( rule__EchelleEnumeree__Group_5__0 ) ) ( ( rule__EchelleEnumeree__Group_5__0 )* ) )
            {
            // InternalGrilleTxt.g:2200:1: ( ( ( rule__EchelleEnumeree__Group_5__0 ) ) ( ( rule__EchelleEnumeree__Group_5__0 )* ) )
            // InternalGrilleTxt.g:2201:2: ( ( rule__EchelleEnumeree__Group_5__0 ) ) ( ( rule__EchelleEnumeree__Group_5__0 )* )
            {
            // InternalGrilleTxt.g:2201:2: ( ( rule__EchelleEnumeree__Group_5__0 ) )
            // InternalGrilleTxt.g:2202:3: ( rule__EchelleEnumeree__Group_5__0 )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getGroup_5()); 
            // InternalGrilleTxt.g:2203:3: ( rule__EchelleEnumeree__Group_5__0 )
            // InternalGrilleTxt.g:2203:4: rule__EchelleEnumeree__Group_5__0
            {
            pushFollow(FOLLOW_30);
            rule__EchelleEnumeree__Group_5__0();

            state._fsp--;


            }

             after(grammarAccess.getEchelleEnumereeAccess().getGroup_5()); 

            }

            // InternalGrilleTxt.g:2206:2: ( ( rule__EchelleEnumeree__Group_5__0 )* )
            // InternalGrilleTxt.g:2207:3: ( rule__EchelleEnumeree__Group_5__0 )*
            {
             before(grammarAccess.getEchelleEnumereeAccess().getGroup_5()); 
            // InternalGrilleTxt.g:2208:3: ( rule__EchelleEnumeree__Group_5__0 )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==31) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalGrilleTxt.g:2208:4: rule__EchelleEnumeree__Group_5__0
            	    {
            	    pushFollow(FOLLOW_30);
            	    rule__EchelleEnumeree__Group_5__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

             after(grammarAccess.getEchelleEnumereeAccess().getGroup_5()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__5__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group__6"
    // InternalGrilleTxt.g:2217:1: rule__EchelleEnumeree__Group__6 : rule__EchelleEnumeree__Group__6__Impl ;
    public final void rule__EchelleEnumeree__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2221:1: ( rule__EchelleEnumeree__Group__6__Impl )
            // InternalGrilleTxt.g:2222:2: rule__EchelleEnumeree__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group__6__Impl();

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
    // $ANTLR end "rule__EchelleEnumeree__Group__6"


    // $ANTLR start "rule__EchelleEnumeree__Group__6__Impl"
    // InternalGrilleTxt.g:2228:1: rule__EchelleEnumeree__Group__6__Impl : ( '}' ) ;
    public final void rule__EchelleEnumeree__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2232:1: ( ( '}' ) )
            // InternalGrilleTxt.g:2233:1: ( '}' )
            {
            // InternalGrilleTxt.g:2233:1: ( '}' )
            // InternalGrilleTxt.g:2234:2: '}'
            {
             before(grammarAccess.getEchelleEnumereeAccess().getRightCurlyBracketKeyword_6()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getEchelleEnumereeAccess().getRightCurlyBracketKeyword_6()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group__6__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group_5__0"
    // InternalGrilleTxt.g:2244:1: rule__EchelleEnumeree__Group_5__0 : rule__EchelleEnumeree__Group_5__0__Impl rule__EchelleEnumeree__Group_5__1 ;
    public final void rule__EchelleEnumeree__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2248:1: ( rule__EchelleEnumeree__Group_5__0__Impl rule__EchelleEnumeree__Group_5__1 )
            // InternalGrilleTxt.g:2249:2: rule__EchelleEnumeree__Group_5__0__Impl rule__EchelleEnumeree__Group_5__1
            {
            pushFollow(FOLLOW_7);
            rule__EchelleEnumeree__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group_5__1();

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
    // $ANTLR end "rule__EchelleEnumeree__Group_5__0"


    // $ANTLR start "rule__EchelleEnumeree__Group_5__0__Impl"
    // InternalGrilleTxt.g:2256:1: rule__EchelleEnumeree__Group_5__0__Impl : ( ',' ) ;
    public final void rule__EchelleEnumeree__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2260:1: ( ( ',' ) )
            // InternalGrilleTxt.g:2261:1: ( ',' )
            {
            // InternalGrilleTxt.g:2261:1: ( ',' )
            // InternalGrilleTxt.g:2262:2: ','
            {
             before(grammarAccess.getEchelleEnumereeAccess().getCommaKeyword_5_0()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getEchelleEnumereeAccess().getCommaKeyword_5_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group_5__0__Impl"


    // $ANTLR start "rule__EchelleEnumeree__Group_5__1"
    // InternalGrilleTxt.g:2271:1: rule__EchelleEnumeree__Group_5__1 : rule__EchelleEnumeree__Group_5__1__Impl ;
    public final void rule__EchelleEnumeree__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2275:1: ( rule__EchelleEnumeree__Group_5__1__Impl )
            // InternalGrilleTxt.g:2276:2: rule__EchelleEnumeree__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__Group_5__1__Impl();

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
    // $ANTLR end "rule__EchelleEnumeree__Group_5__1"


    // $ANTLR start "rule__EchelleEnumeree__Group_5__1__Impl"
    // InternalGrilleTxt.g:2282:1: rule__EchelleEnumeree__Group_5__1__Impl : ( ( rule__EchelleEnumeree__NiveauxAssignment_5_1 ) ) ;
    public final void rule__EchelleEnumeree__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2286:1: ( ( ( rule__EchelleEnumeree__NiveauxAssignment_5_1 ) ) )
            // InternalGrilleTxt.g:2287:1: ( ( rule__EchelleEnumeree__NiveauxAssignment_5_1 ) )
            {
            // InternalGrilleTxt.g:2287:1: ( ( rule__EchelleEnumeree__NiveauxAssignment_5_1 ) )
            // InternalGrilleTxt.g:2288:2: ( rule__EchelleEnumeree__NiveauxAssignment_5_1 )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNiveauxAssignment_5_1()); 
            // InternalGrilleTxt.g:2289:2: ( rule__EchelleEnumeree__NiveauxAssignment_5_1 )
            // InternalGrilleTxt.g:2289:3: rule__EchelleEnumeree__NiveauxAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleEnumeree__NiveauxAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleEnumereeAccess().getNiveauxAssignment_5_1()); 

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
    // $ANTLR end "rule__EchelleEnumeree__Group_5__1__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__0"
    // InternalGrilleTxt.g:2298:1: rule__EchelleIntervalle__Group__0 : rule__EchelleIntervalle__Group__0__Impl rule__EchelleIntervalle__Group__1 ;
    public final void rule__EchelleIntervalle__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2302:1: ( rule__EchelleIntervalle__Group__0__Impl rule__EchelleIntervalle__Group__1 )
            // InternalGrilleTxt.g:2303:2: rule__EchelleIntervalle__Group__0__Impl rule__EchelleIntervalle__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__EchelleIntervalle__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__1();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__0"


    // $ANTLR start "rule__EchelleIntervalle__Group__0__Impl"
    // InternalGrilleTxt.g:2310:1: rule__EchelleIntervalle__Group__0__Impl : ( 'intervalle' ) ;
    public final void rule__EchelleIntervalle__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2314:1: ( ( 'intervalle' ) )
            // InternalGrilleTxt.g:2315:1: ( 'intervalle' )
            {
            // InternalGrilleTxt.g:2315:1: ( 'intervalle' )
            // InternalGrilleTxt.g:2316:2: 'intervalle'
            {
             before(grammarAccess.getEchelleIntervalleAccess().getIntervalleKeyword_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getEchelleIntervalleAccess().getIntervalleKeyword_0()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__0__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__1"
    // InternalGrilleTxt.g:2325:1: rule__EchelleIntervalle__Group__1 : rule__EchelleIntervalle__Group__1__Impl rule__EchelleIntervalle__Group__2 ;
    public final void rule__EchelleIntervalle__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2329:1: ( rule__EchelleIntervalle__Group__1__Impl rule__EchelleIntervalle__Group__2 )
            // InternalGrilleTxt.g:2330:2: rule__EchelleIntervalle__Group__1__Impl rule__EchelleIntervalle__Group__2
            {
            pushFollow(FOLLOW_31);
            rule__EchelleIntervalle__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__2();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__1"


    // $ANTLR start "rule__EchelleIntervalle__Group__1__Impl"
    // InternalGrilleTxt.g:2337:1: rule__EchelleIntervalle__Group__1__Impl : ( ( rule__EchelleIntervalle__NomAssignment_1 ) ) ;
    public final void rule__EchelleIntervalle__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2341:1: ( ( ( rule__EchelleIntervalle__NomAssignment_1 ) ) )
            // InternalGrilleTxt.g:2342:1: ( ( rule__EchelleIntervalle__NomAssignment_1 ) )
            {
            // InternalGrilleTxt.g:2342:1: ( ( rule__EchelleIntervalle__NomAssignment_1 ) )
            // InternalGrilleTxt.g:2343:2: ( rule__EchelleIntervalle__NomAssignment_1 )
            {
             before(grammarAccess.getEchelleIntervalleAccess().getNomAssignment_1()); 
            // InternalGrilleTxt.g:2344:2: ( rule__EchelleIntervalle__NomAssignment_1 )
            // InternalGrilleTxt.g:2344:3: rule__EchelleIntervalle__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getEchelleIntervalleAccess().getNomAssignment_1()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__1__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__2"
    // InternalGrilleTxt.g:2352:1: rule__EchelleIntervalle__Group__2 : rule__EchelleIntervalle__Group__2__Impl rule__EchelleIntervalle__Group__3 ;
    public final void rule__EchelleIntervalle__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2356:1: ( rule__EchelleIntervalle__Group__2__Impl rule__EchelleIntervalle__Group__3 )
            // InternalGrilleTxt.g:2357:2: rule__EchelleIntervalle__Group__2__Impl rule__EchelleIntervalle__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__EchelleIntervalle__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__3();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__2"


    // $ANTLR start "rule__EchelleIntervalle__Group__2__Impl"
    // InternalGrilleTxt.g:2364:1: rule__EchelleIntervalle__Group__2__Impl : ( 'min' ) ;
    public final void rule__EchelleIntervalle__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2368:1: ( ( 'min' ) )
            // InternalGrilleTxt.g:2369:1: ( 'min' )
            {
            // InternalGrilleTxt.g:2369:1: ( 'min' )
            // InternalGrilleTxt.g:2370:2: 'min'
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMinKeyword_2()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getEchelleIntervalleAccess().getMinKeyword_2()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__2__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__3"
    // InternalGrilleTxt.g:2379:1: rule__EchelleIntervalle__Group__3 : rule__EchelleIntervalle__Group__3__Impl rule__EchelleIntervalle__Group__4 ;
    public final void rule__EchelleIntervalle__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2383:1: ( rule__EchelleIntervalle__Group__3__Impl rule__EchelleIntervalle__Group__4 )
            // InternalGrilleTxt.g:2384:2: rule__EchelleIntervalle__Group__3__Impl rule__EchelleIntervalle__Group__4
            {
            pushFollow(FOLLOW_32);
            rule__EchelleIntervalle__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__4();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__3"


    // $ANTLR start "rule__EchelleIntervalle__Group__3__Impl"
    // InternalGrilleTxt.g:2391:1: rule__EchelleIntervalle__Group__3__Impl : ( ( rule__EchelleIntervalle__MinAssignment_3 ) ) ;
    public final void rule__EchelleIntervalle__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2395:1: ( ( ( rule__EchelleIntervalle__MinAssignment_3 ) ) )
            // InternalGrilleTxt.g:2396:1: ( ( rule__EchelleIntervalle__MinAssignment_3 ) )
            {
            // InternalGrilleTxt.g:2396:1: ( ( rule__EchelleIntervalle__MinAssignment_3 ) )
            // InternalGrilleTxt.g:2397:2: ( rule__EchelleIntervalle__MinAssignment_3 )
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMinAssignment_3()); 
            // InternalGrilleTxt.g:2398:2: ( rule__EchelleIntervalle__MinAssignment_3 )
            // InternalGrilleTxt.g:2398:3: rule__EchelleIntervalle__MinAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__MinAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getEchelleIntervalleAccess().getMinAssignment_3()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__3__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__4"
    // InternalGrilleTxt.g:2406:1: rule__EchelleIntervalle__Group__4 : rule__EchelleIntervalle__Group__4__Impl rule__EchelleIntervalle__Group__5 ;
    public final void rule__EchelleIntervalle__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2410:1: ( rule__EchelleIntervalle__Group__4__Impl rule__EchelleIntervalle__Group__5 )
            // InternalGrilleTxt.g:2411:2: rule__EchelleIntervalle__Group__4__Impl rule__EchelleIntervalle__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__EchelleIntervalle__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__5();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__4"


    // $ANTLR start "rule__EchelleIntervalle__Group__4__Impl"
    // InternalGrilleTxt.g:2418:1: rule__EchelleIntervalle__Group__4__Impl : ( 'max' ) ;
    public final void rule__EchelleIntervalle__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2422:1: ( ( 'max' ) )
            // InternalGrilleTxt.g:2423:1: ( 'max' )
            {
            // InternalGrilleTxt.g:2423:1: ( 'max' )
            // InternalGrilleTxt.g:2424:2: 'max'
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMaxKeyword_4()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getEchelleIntervalleAccess().getMaxKeyword_4()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__4__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__5"
    // InternalGrilleTxt.g:2433:1: rule__EchelleIntervalle__Group__5 : rule__EchelleIntervalle__Group__5__Impl rule__EchelleIntervalle__Group__6 ;
    public final void rule__EchelleIntervalle__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2437:1: ( rule__EchelleIntervalle__Group__5__Impl rule__EchelleIntervalle__Group__6 )
            // InternalGrilleTxt.g:2438:2: rule__EchelleIntervalle__Group__5__Impl rule__EchelleIntervalle__Group__6
            {
            pushFollow(FOLLOW_33);
            rule__EchelleIntervalle__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__6();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__5"


    // $ANTLR start "rule__EchelleIntervalle__Group__5__Impl"
    // InternalGrilleTxt.g:2445:1: rule__EchelleIntervalle__Group__5__Impl : ( ( rule__EchelleIntervalle__MaxAssignment_5 ) ) ;
    public final void rule__EchelleIntervalle__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2449:1: ( ( ( rule__EchelleIntervalle__MaxAssignment_5 ) ) )
            // InternalGrilleTxt.g:2450:1: ( ( rule__EchelleIntervalle__MaxAssignment_5 ) )
            {
            // InternalGrilleTxt.g:2450:1: ( ( rule__EchelleIntervalle__MaxAssignment_5 ) )
            // InternalGrilleTxt.g:2451:2: ( rule__EchelleIntervalle__MaxAssignment_5 )
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMaxAssignment_5()); 
            // InternalGrilleTxt.g:2452:2: ( rule__EchelleIntervalle__MaxAssignment_5 )
            // InternalGrilleTxt.g:2452:3: rule__EchelleIntervalle__MaxAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__MaxAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getEchelleIntervalleAccess().getMaxAssignment_5()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__5__Impl"


    // $ANTLR start "rule__EchelleIntervalle__Group__6"
    // InternalGrilleTxt.g:2460:1: rule__EchelleIntervalle__Group__6 : rule__EchelleIntervalle__Group__6__Impl ;
    public final void rule__EchelleIntervalle__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2464:1: ( rule__EchelleIntervalle__Group__6__Impl )
            // InternalGrilleTxt.g:2465:2: rule__EchelleIntervalle__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EchelleIntervalle__Group__6__Impl();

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
    // $ANTLR end "rule__EchelleIntervalle__Group__6"


    // $ANTLR start "rule__EchelleIntervalle__Group__6__Impl"
    // InternalGrilleTxt.g:2471:1: rule__EchelleIntervalle__Group__6__Impl : ( ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )? ) ;
    public final void rule__EchelleIntervalle__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2475:1: ( ( ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )? ) )
            // InternalGrilleTxt.g:2476:1: ( ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )? )
            {
            // InternalGrilleTxt.g:2476:1: ( ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )? )
            // InternalGrilleTxt.g:2477:2: ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )?
            {
             before(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseAssignment_6()); 
            // InternalGrilleTxt.g:2478:2: ( rule__EchelleIntervalle__NaAutoriseAssignment_6 )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==38) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalGrilleTxt.g:2478:3: rule__EchelleIntervalle__NaAutoriseAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__EchelleIntervalle__NaAutoriseAssignment_6();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseAssignment_6()); 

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
    // $ANTLR end "rule__EchelleIntervalle__Group__6__Impl"


    // $ANTLR start "rule__Niveau__Group__0"
    // InternalGrilleTxt.g:2487:1: rule__Niveau__Group__0 : rule__Niveau__Group__0__Impl rule__Niveau__Group__1 ;
    public final void rule__Niveau__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2491:1: ( rule__Niveau__Group__0__Impl rule__Niveau__Group__1 )
            // InternalGrilleTxt.g:2492:2: rule__Niveau__Group__0__Impl rule__Niveau__Group__1
            {
            pushFollow(FOLLOW_17);
            rule__Niveau__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Niveau__Group__1();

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
    // $ANTLR end "rule__Niveau__Group__0"


    // $ANTLR start "rule__Niveau__Group__0__Impl"
    // InternalGrilleTxt.g:2499:1: rule__Niveau__Group__0__Impl : ( ( rule__Niveau__LabelAssignment_0 ) ) ;
    public final void rule__Niveau__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2503:1: ( ( ( rule__Niveau__LabelAssignment_0 ) ) )
            // InternalGrilleTxt.g:2504:1: ( ( rule__Niveau__LabelAssignment_0 ) )
            {
            // InternalGrilleTxt.g:2504:1: ( ( rule__Niveau__LabelAssignment_0 ) )
            // InternalGrilleTxt.g:2505:2: ( rule__Niveau__LabelAssignment_0 )
            {
             before(grammarAccess.getNiveauAccess().getLabelAssignment_0()); 
            // InternalGrilleTxt.g:2506:2: ( rule__Niveau__LabelAssignment_0 )
            // InternalGrilleTxt.g:2506:3: rule__Niveau__LabelAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Niveau__LabelAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getNiveauAccess().getLabelAssignment_0()); 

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
    // $ANTLR end "rule__Niveau__Group__0__Impl"


    // $ANTLR start "rule__Niveau__Group__1"
    // InternalGrilleTxt.g:2514:1: rule__Niveau__Group__1 : rule__Niveau__Group__1__Impl rule__Niveau__Group__2 ;
    public final void rule__Niveau__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2518:1: ( rule__Niveau__Group__1__Impl rule__Niveau__Group__2 )
            // InternalGrilleTxt.g:2519:2: rule__Niveau__Group__1__Impl rule__Niveau__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__Niveau__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Niveau__Group__2();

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
    // $ANTLR end "rule__Niveau__Group__1"


    // $ANTLR start "rule__Niveau__Group__1__Impl"
    // InternalGrilleTxt.g:2526:1: rule__Niveau__Group__1__Impl : ( '=' ) ;
    public final void rule__Niveau__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2530:1: ( ( '=' ) )
            // InternalGrilleTxt.g:2531:1: ( '=' )
            {
            // InternalGrilleTxt.g:2531:1: ( '=' )
            // InternalGrilleTxt.g:2532:2: '='
            {
             before(grammarAccess.getNiveauAccess().getEqualsSignKeyword_1()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getNiveauAccess().getEqualsSignKeyword_1()); 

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
    // $ANTLR end "rule__Niveau__Group__1__Impl"


    // $ANTLR start "rule__Niveau__Group__2"
    // InternalGrilleTxt.g:2541:1: rule__Niveau__Group__2 : rule__Niveau__Group__2__Impl ;
    public final void rule__Niveau__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2545:1: ( rule__Niveau__Group__2__Impl )
            // InternalGrilleTxt.g:2546:2: rule__Niveau__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Niveau__Group__2__Impl();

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
    // $ANTLR end "rule__Niveau__Group__2"


    // $ANTLR start "rule__Niveau__Group__2__Impl"
    // InternalGrilleTxt.g:2552:1: rule__Niveau__Group__2__Impl : ( ( rule__Niveau__ValeurAssignment_2 ) ) ;
    public final void rule__Niveau__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2556:1: ( ( ( rule__Niveau__ValeurAssignment_2 ) ) )
            // InternalGrilleTxt.g:2557:1: ( ( rule__Niveau__ValeurAssignment_2 ) )
            {
            // InternalGrilleTxt.g:2557:1: ( ( rule__Niveau__ValeurAssignment_2 ) )
            // InternalGrilleTxt.g:2558:2: ( rule__Niveau__ValeurAssignment_2 )
            {
             before(grammarAccess.getNiveauAccess().getValeurAssignment_2()); 
            // InternalGrilleTxt.g:2559:2: ( rule__Niveau__ValeurAssignment_2 )
            // InternalGrilleTxt.g:2559:3: rule__Niveau__ValeurAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Niveau__ValeurAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getNiveauAccess().getValeurAssignment_2()); 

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
    // $ANTLR end "rule__Niveau__Group__2__Impl"


    // $ANTLR start "rule__Nombre__Group__0"
    // InternalGrilleTxt.g:2568:1: rule__Nombre__Group__0 : rule__Nombre__Group__0__Impl rule__Nombre__Group__1 ;
    public final void rule__Nombre__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2572:1: ( rule__Nombre__Group__0__Impl rule__Nombre__Group__1 )
            // InternalGrilleTxt.g:2573:2: rule__Nombre__Group__0__Impl rule__Nombre__Group__1
            {
            pushFollow(FOLLOW_5);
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
    // InternalGrilleTxt.g:2580:1: rule__Nombre__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__Nombre__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2584:1: ( ( ( '-' )? ) )
            // InternalGrilleTxt.g:2585:1: ( ( '-' )? )
            {
            // InternalGrilleTxt.g:2585:1: ( ( '-' )? )
            // InternalGrilleTxt.g:2586:2: ( '-' )?
            {
             before(grammarAccess.getNombreAccess().getHyphenMinusKeyword_0()); 
            // InternalGrilleTxt.g:2587:2: ( '-' )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==35) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalGrilleTxt.g:2587:3: '-'
                    {
                    match(input,35,FOLLOW_2); 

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
    // InternalGrilleTxt.g:2595:1: rule__Nombre__Group__1 : rule__Nombre__Group__1__Impl rule__Nombre__Group__2 ;
    public final void rule__Nombre__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2599:1: ( rule__Nombre__Group__1__Impl rule__Nombre__Group__2 )
            // InternalGrilleTxt.g:2600:2: rule__Nombre__Group__1__Impl rule__Nombre__Group__2
            {
            pushFollow(FOLLOW_34);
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
    // InternalGrilleTxt.g:2607:1: rule__Nombre__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__Nombre__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2611:1: ( ( RULE_INT ) )
            // InternalGrilleTxt.g:2612:1: ( RULE_INT )
            {
            // InternalGrilleTxt.g:2612:1: ( RULE_INT )
            // InternalGrilleTxt.g:2613:2: RULE_INT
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
    // InternalGrilleTxt.g:2622:1: rule__Nombre__Group__2 : rule__Nombre__Group__2__Impl ;
    public final void rule__Nombre__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2626:1: ( rule__Nombre__Group__2__Impl )
            // InternalGrilleTxt.g:2627:2: rule__Nombre__Group__2__Impl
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
    // InternalGrilleTxt.g:2633:1: rule__Nombre__Group__2__Impl : ( ( rule__Nombre__Group_2__0 )? ) ;
    public final void rule__Nombre__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2637:1: ( ( ( rule__Nombre__Group_2__0 )? ) )
            // InternalGrilleTxt.g:2638:1: ( ( rule__Nombre__Group_2__0 )? )
            {
            // InternalGrilleTxt.g:2638:1: ( ( rule__Nombre__Group_2__0 )? )
            // InternalGrilleTxt.g:2639:2: ( rule__Nombre__Group_2__0 )?
            {
             before(grammarAccess.getNombreAccess().getGroup_2()); 
            // InternalGrilleTxt.g:2640:2: ( rule__Nombre__Group_2__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==36) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalGrilleTxt.g:2640:3: rule__Nombre__Group_2__0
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
    // InternalGrilleTxt.g:2649:1: rule__Nombre__Group_2__0 : rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1 ;
    public final void rule__Nombre__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2653:1: ( rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1 )
            // InternalGrilleTxt.g:2654:2: rule__Nombre__Group_2__0__Impl rule__Nombre__Group_2__1
            {
            pushFollow(FOLLOW_35);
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
    // InternalGrilleTxt.g:2661:1: rule__Nombre__Group_2__0__Impl : ( '.' ) ;
    public final void rule__Nombre__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2665:1: ( ( '.' ) )
            // InternalGrilleTxt.g:2666:1: ( '.' )
            {
            // InternalGrilleTxt.g:2666:1: ( '.' )
            // InternalGrilleTxt.g:2667:2: '.'
            {
             before(grammarAccess.getNombreAccess().getFullStopKeyword_2_0()); 
            match(input,36,FOLLOW_2); 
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
    // InternalGrilleTxt.g:2676:1: rule__Nombre__Group_2__1 : rule__Nombre__Group_2__1__Impl ;
    public final void rule__Nombre__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2680:1: ( rule__Nombre__Group_2__1__Impl )
            // InternalGrilleTxt.g:2681:2: rule__Nombre__Group_2__1__Impl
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
    // InternalGrilleTxt.g:2687:1: rule__Nombre__Group_2__1__Impl : ( RULE_INT ) ;
    public final void rule__Nombre__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2691:1: ( ( RULE_INT ) )
            // InternalGrilleTxt.g:2692:1: ( RULE_INT )
            {
            // InternalGrilleTxt.g:2692:1: ( RULE_INT )
            // InternalGrilleTxt.g:2693:2: RULE_INT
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


    // $ANTLR start "rule__Grille__NomAssignment_1"
    // InternalGrilleTxt.g:2703:1: rule__Grille__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__Grille__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2707:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:2708:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:2708:2: ( ruleEString )
            // InternalGrilleTxt.g:2709:3: ruleEString
            {
             before(grammarAccess.getGrilleAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getGrilleAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__Grille__NomAssignment_1"


    // $ANTLR start "rule__Grille__NoteMaxAssignment_3"
    // InternalGrilleTxt.g:2718:1: rule__Grille__NoteMaxAssignment_3 : ( ruleNombre ) ;
    public final void rule__Grille__NoteMaxAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2722:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:2723:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:2723:2: ( ruleNombre )
            // InternalGrilleTxt.g:2724:3: ruleNombre
            {
             before(grammarAccess.getGrilleAccess().getNoteMaxNombreParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getGrilleAccess().getNoteMaxNombreParserRuleCall_3_0()); 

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
    // $ANTLR end "rule__Grille__NoteMaxAssignment_3"


    // $ANTLR start "rule__Grille__EpreuveAssignment_5"
    // InternalGrilleTxt.g:2733:1: rule__Grille__EpreuveAssignment_5 : ( ( RULE_STRING ) ) ;
    public final void rule__Grille__EpreuveAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2737:1: ( ( ( RULE_STRING ) ) )
            // InternalGrilleTxt.g:2738:2: ( ( RULE_STRING ) )
            {
            // InternalGrilleTxt.g:2738:2: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:2739:3: ( RULE_STRING )
            {
             before(grammarAccess.getGrilleAccess().getEpreuveEpreuveCrossReference_5_0()); 
            // InternalGrilleTxt.g:2740:3: ( RULE_STRING )
            // InternalGrilleTxt.g:2741:4: RULE_STRING
            {
             before(grammarAccess.getGrilleAccess().getEpreuveEpreuveSTRINGTerminalRuleCall_5_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getGrilleAccess().getEpreuveEpreuveSTRINGTerminalRuleCall_5_0_1()); 

            }

             after(grammarAccess.getGrilleAccess().getEpreuveEpreuveCrossReference_5_0()); 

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
    // $ANTLR end "rule__Grille__EpreuveAssignment_5"


    // $ANTLR start "rule__Grille__MetaDonneesAssignment_6_2"
    // InternalGrilleTxt.g:2752:1: rule__Grille__MetaDonneesAssignment_6_2 : ( ruleMetaDonnee ) ;
    public final void rule__Grille__MetaDonneesAssignment_6_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2756:1: ( ( ruleMetaDonnee ) )
            // InternalGrilleTxt.g:2757:2: ( ruleMetaDonnee )
            {
            // InternalGrilleTxt.g:2757:2: ( ruleMetaDonnee )
            // InternalGrilleTxt.g:2758:3: ruleMetaDonnee
            {
             before(grammarAccess.getGrilleAccess().getMetaDonneesMetaDonneeParserRuleCall_6_2_0()); 
            pushFollow(FOLLOW_2);
            ruleMetaDonnee();

            state._fsp--;

             after(grammarAccess.getGrilleAccess().getMetaDonneesMetaDonneeParserRuleCall_6_2_0()); 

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
    // $ANTLR end "rule__Grille__MetaDonneesAssignment_6_2"


    // $ANTLR start "rule__Grille__EchellesAssignment_7_2"
    // InternalGrilleTxt.g:2767:1: rule__Grille__EchellesAssignment_7_2 : ( ruleEchelle ) ;
    public final void rule__Grille__EchellesAssignment_7_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2771:1: ( ( ruleEchelle ) )
            // InternalGrilleTxt.g:2772:2: ( ruleEchelle )
            {
            // InternalGrilleTxt.g:2772:2: ( ruleEchelle )
            // InternalGrilleTxt.g:2773:3: ruleEchelle
            {
             before(grammarAccess.getGrilleAccess().getEchellesEchelleParserRuleCall_7_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEchelle();

            state._fsp--;

             after(grammarAccess.getGrilleAccess().getEchellesEchelleParserRuleCall_7_2_0()); 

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
    // $ANTLR end "rule__Grille__EchellesAssignment_7_2"


    // $ANTLR start "rule__Grille__RubriquesAssignment_10"
    // InternalGrilleTxt.g:2782:1: rule__Grille__RubriquesAssignment_10 : ( ruleRubrique ) ;
    public final void rule__Grille__RubriquesAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2786:1: ( ( ruleRubrique ) )
            // InternalGrilleTxt.g:2787:2: ( ruleRubrique )
            {
            // InternalGrilleTxt.g:2787:2: ( ruleRubrique )
            // InternalGrilleTxt.g:2788:3: ruleRubrique
            {
             before(grammarAccess.getGrilleAccess().getRubriquesRubriqueParserRuleCall_10_0()); 
            pushFollow(FOLLOW_2);
            ruleRubrique();

            state._fsp--;

             after(grammarAccess.getGrilleAccess().getRubriquesRubriqueParserRuleCall_10_0()); 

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
    // $ANTLR end "rule__Grille__RubriquesAssignment_10"


    // $ANTLR start "rule__MetaDonnee__CleAssignment_0"
    // InternalGrilleTxt.g:2797:1: rule__MetaDonnee__CleAssignment_0 : ( RULE_STRING ) ;
    public final void rule__MetaDonnee__CleAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2801:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:2802:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:2802:2: ( RULE_STRING )
            // InternalGrilleTxt.g:2803:3: RULE_STRING
            {
             before(grammarAccess.getMetaDonneeAccess().getCleSTRINGTerminalRuleCall_0_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMetaDonneeAccess().getCleSTRINGTerminalRuleCall_0_0()); 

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
    // $ANTLR end "rule__MetaDonnee__CleAssignment_0"


    // $ANTLR start "rule__MetaDonnee__ValeurAssignment_2"
    // InternalGrilleTxt.g:2812:1: rule__MetaDonnee__ValeurAssignment_2 : ( RULE_STRING ) ;
    public final void rule__MetaDonnee__ValeurAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2816:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:2817:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:2817:2: ( RULE_STRING )
            // InternalGrilleTxt.g:2818:3: RULE_STRING
            {
             before(grammarAccess.getMetaDonneeAccess().getValeurSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMetaDonneeAccess().getValeurSTRINGTerminalRuleCall_2_0()); 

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
    // $ANTLR end "rule__MetaDonnee__ValeurAssignment_2"


    // $ANTLR start "rule__Rubrique__NomAssignment_1"
    // InternalGrilleTxt.g:2827:1: rule__Rubrique__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__Rubrique__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2831:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:2832:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:2832:2: ( ruleEString )
            // InternalGrilleTxt.g:2833:3: ruleEString
            {
             before(grammarAccess.getRubriqueAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getRubriqueAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__Rubrique__NomAssignment_1"


    // $ANTLR start "rule__Rubrique__CoefficientAssignment_2_1"
    // InternalGrilleTxt.g:2842:1: rule__Rubrique__CoefficientAssignment_2_1 : ( ruleNombre ) ;
    public final void rule__Rubrique__CoefficientAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2846:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:2847:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:2847:2: ( ruleNombre )
            // InternalGrilleTxt.g:2848:3: ruleNombre
            {
             before(grammarAccess.getRubriqueAccess().getCoefficientNombreParserRuleCall_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getRubriqueAccess().getCoefficientNombreParserRuleCall_2_1_0()); 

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
    // $ANTLR end "rule__Rubrique__CoefficientAssignment_2_1"


    // $ANTLR start "rule__Rubrique__MetaDonneesAssignment_4_2"
    // InternalGrilleTxt.g:2857:1: rule__Rubrique__MetaDonneesAssignment_4_2 : ( ruleMetaDonnee ) ;
    public final void rule__Rubrique__MetaDonneesAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2861:1: ( ( ruleMetaDonnee ) )
            // InternalGrilleTxt.g:2862:2: ( ruleMetaDonnee )
            {
            // InternalGrilleTxt.g:2862:2: ( ruleMetaDonnee )
            // InternalGrilleTxt.g:2863:3: ruleMetaDonnee
            {
             before(grammarAccess.getRubriqueAccess().getMetaDonneesMetaDonneeParserRuleCall_4_2_0()); 
            pushFollow(FOLLOW_2);
            ruleMetaDonnee();

            state._fsp--;

             after(grammarAccess.getRubriqueAccess().getMetaDonneesMetaDonneeParserRuleCall_4_2_0()); 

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
    // $ANTLR end "rule__Rubrique__MetaDonneesAssignment_4_2"


    // $ANTLR start "rule__Rubrique__CriteresAssignment_5_0"
    // InternalGrilleTxt.g:2872:1: rule__Rubrique__CriteresAssignment_5_0 : ( ruleCritere ) ;
    public final void rule__Rubrique__CriteresAssignment_5_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2876:1: ( ( ruleCritere ) )
            // InternalGrilleTxt.g:2877:2: ( ruleCritere )
            {
            // InternalGrilleTxt.g:2877:2: ( ruleCritere )
            // InternalGrilleTxt.g:2878:3: ruleCritere
            {
             before(grammarAccess.getRubriqueAccess().getCriteresCritereParserRuleCall_5_0_0()); 
            pushFollow(FOLLOW_2);
            ruleCritere();

            state._fsp--;

             after(grammarAccess.getRubriqueAccess().getCriteresCritereParserRuleCall_5_0_0()); 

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
    // $ANTLR end "rule__Rubrique__CriteresAssignment_5_0"


    // $ANTLR start "rule__Rubrique__SousRubriquesAssignment_5_1"
    // InternalGrilleTxt.g:2887:1: rule__Rubrique__SousRubriquesAssignment_5_1 : ( ruleRubrique ) ;
    public final void rule__Rubrique__SousRubriquesAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2891:1: ( ( ruleRubrique ) )
            // InternalGrilleTxt.g:2892:2: ( ruleRubrique )
            {
            // InternalGrilleTxt.g:2892:2: ( ruleRubrique )
            // InternalGrilleTxt.g:2893:3: ruleRubrique
            {
             before(grammarAccess.getRubriqueAccess().getSousRubriquesRubriqueParserRuleCall_5_1_0()); 
            pushFollow(FOLLOW_2);
            ruleRubrique();

            state._fsp--;

             after(grammarAccess.getRubriqueAccess().getSousRubriquesRubriqueParserRuleCall_5_1_0()); 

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
    // $ANTLR end "rule__Rubrique__SousRubriquesAssignment_5_1"


    // $ANTLR start "rule__Critere__NomAssignment_1"
    // InternalGrilleTxt.g:2902:1: rule__Critere__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__Critere__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2906:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:2907:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:2907:2: ( ruleEString )
            // InternalGrilleTxt.g:2908:3: ruleEString
            {
             before(grammarAccess.getCritereAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getCritereAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__Critere__NomAssignment_1"


    // $ANTLR start "rule__Critere__CoefficientAssignment_3"
    // InternalGrilleTxt.g:2917:1: rule__Critere__CoefficientAssignment_3 : ( ruleNombre ) ;
    public final void rule__Critere__CoefficientAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2921:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:2922:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:2922:2: ( ruleNombre )
            // InternalGrilleTxt.g:2923:3: ruleNombre
            {
             before(grammarAccess.getCritereAccess().getCoefficientNombreParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getCritereAccess().getCoefficientNombreParserRuleCall_3_0()); 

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
    // $ANTLR end "rule__Critere__CoefficientAssignment_3"


    // $ANTLR start "rule__Critere__EchelleAssignment_5"
    // InternalGrilleTxt.g:2932:1: rule__Critere__EchelleAssignment_5 : ( ( RULE_STRING ) ) ;
    public final void rule__Critere__EchelleAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2936:1: ( ( ( RULE_STRING ) ) )
            // InternalGrilleTxt.g:2937:2: ( ( RULE_STRING ) )
            {
            // InternalGrilleTxt.g:2937:2: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:2938:3: ( RULE_STRING )
            {
             before(grammarAccess.getCritereAccess().getEchelleEchelleCrossReference_5_0()); 
            // InternalGrilleTxt.g:2939:3: ( RULE_STRING )
            // InternalGrilleTxt.g:2940:4: RULE_STRING
            {
             before(grammarAccess.getCritereAccess().getEchelleEchelleSTRINGTerminalRuleCall_5_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCritereAccess().getEchelleEchelleSTRINGTerminalRuleCall_5_0_1()); 

            }

             after(grammarAccess.getCritereAccess().getEchelleEchelleCrossReference_5_0()); 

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
    // $ANTLR end "rule__Critere__EchelleAssignment_5"


    // $ANTLR start "rule__Critere__AutomatiqueAssignment_6_0"
    // InternalGrilleTxt.g:2951:1: rule__Critere__AutomatiqueAssignment_6_0 : ( ( 'automatique' ) ) ;
    public final void rule__Critere__AutomatiqueAssignment_6_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2955:1: ( ( ( 'automatique' ) ) )
            // InternalGrilleTxt.g:2956:2: ( ( 'automatique' ) )
            {
            // InternalGrilleTxt.g:2956:2: ( ( 'automatique' ) )
            // InternalGrilleTxt.g:2957:3: ( 'automatique' )
            {
             before(grammarAccess.getCritereAccess().getAutomatiqueAutomatiqueKeyword_6_0_0()); 
            // InternalGrilleTxt.g:2958:3: ( 'automatique' )
            // InternalGrilleTxt.g:2959:4: 'automatique'
            {
             before(grammarAccess.getCritereAccess().getAutomatiqueAutomatiqueKeyword_6_0_0()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getCritereAccess().getAutomatiqueAutomatiqueKeyword_6_0_0()); 

            }

             after(grammarAccess.getCritereAccess().getAutomatiqueAutomatiqueKeyword_6_0_0()); 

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
    // $ANTLR end "rule__Critere__AutomatiqueAssignment_6_0"


    // $ANTLR start "rule__Critere__EvaluationAutomatiqueAssignment_6_1"
    // InternalGrilleTxt.g:2970:1: rule__Critere__EvaluationAutomatiqueAssignment_6_1 : ( ruleEvaluationAutomatique ) ;
    public final void rule__Critere__EvaluationAutomatiqueAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2974:1: ( ( ruleEvaluationAutomatique ) )
            // InternalGrilleTxt.g:2975:2: ( ruleEvaluationAutomatique )
            {
            // InternalGrilleTxt.g:2975:2: ( ruleEvaluationAutomatique )
            // InternalGrilleTxt.g:2976:3: ruleEvaluationAutomatique
            {
             before(grammarAccess.getCritereAccess().getEvaluationAutomatiqueEvaluationAutomatiqueParserRuleCall_6_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEvaluationAutomatique();

            state._fsp--;

             after(grammarAccess.getCritereAccess().getEvaluationAutomatiqueEvaluationAutomatiqueParserRuleCall_6_1_0()); 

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
    // $ANTLR end "rule__Critere__EvaluationAutomatiqueAssignment_6_1"


    // $ANTLR start "rule__EvaluationAutomatique__ScriptAssignment_1"
    // InternalGrilleTxt.g:2985:1: rule__EvaluationAutomatique__ScriptAssignment_1 : ( RULE_STRING ) ;
    public final void rule__EvaluationAutomatique__ScriptAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:2989:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:2990:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:2990:2: ( RULE_STRING )
            // InternalGrilleTxt.g:2991:3: RULE_STRING
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getScriptSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getScriptSTRINGTerminalRuleCall_1_0()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__ScriptAssignment_1"


    // $ANTLR start "rule__EvaluationAutomatique__TraceFichierAssignment_3"
    // InternalGrilleTxt.g:3000:1: rule__EvaluationAutomatique__TraceFichierAssignment_3 : ( RULE_STRING ) ;
    public final void rule__EvaluationAutomatique__TraceFichierAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3004:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:3005:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:3005:2: ( RULE_STRING )
            // InternalGrilleTxt.g:3006:3: RULE_STRING
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getTraceFichierSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getTraceFichierSTRINGTerminalRuleCall_3_0()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__TraceFichierAssignment_3"


    // $ANTLR start "rule__EvaluationAutomatique__RegleExtractionAssignment_5"
    // InternalGrilleTxt.g:3015:1: rule__EvaluationAutomatique__RegleExtractionAssignment_5 : ( RULE_STRING ) ;
    public final void rule__EvaluationAutomatique__RegleExtractionAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3019:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:3020:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:3020:2: ( RULE_STRING )
            // InternalGrilleTxt.g:3021:3: RULE_STRING
            {
             before(grammarAccess.getEvaluationAutomatiqueAccess().getRegleExtractionSTRINGTerminalRuleCall_5_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getEvaluationAutomatiqueAccess().getRegleExtractionSTRINGTerminalRuleCall_5_0()); 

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
    // $ANTLR end "rule__EvaluationAutomatique__RegleExtractionAssignment_5"


    // $ANTLR start "rule__EchelleBooleenne__NomAssignment_1"
    // InternalGrilleTxt.g:3030:1: rule__EchelleBooleenne__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__EchelleBooleenne__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3034:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:3035:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:3035:2: ( ruleEString )
            // InternalGrilleTxt.g:3036:3: ruleEString
            {
             before(grammarAccess.getEchelleBooleenneAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getEchelleBooleenneAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__NomAssignment_1"


    // $ANTLR start "rule__EchelleBooleenne__VraiAssignment_2_1"
    // InternalGrilleTxt.g:3045:1: rule__EchelleBooleenne__VraiAssignment_2_1 : ( ruleNombre ) ;
    public final void rule__EchelleBooleenne__VraiAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3049:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:3050:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:3050:2: ( ruleNombre )
            // InternalGrilleTxt.g:3051:3: ruleNombre
            {
             before(grammarAccess.getEchelleBooleenneAccess().getVraiNombreParserRuleCall_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getEchelleBooleenneAccess().getVraiNombreParserRuleCall_2_1_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__VraiAssignment_2_1"


    // $ANTLR start "rule__EchelleBooleenne__FauxAssignment_3_1"
    // InternalGrilleTxt.g:3060:1: rule__EchelleBooleenne__FauxAssignment_3_1 : ( ruleNombre ) ;
    public final void rule__EchelleBooleenne__FauxAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3064:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:3065:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:3065:2: ( ruleNombre )
            // InternalGrilleTxt.g:3066:3: ruleNombre
            {
             before(grammarAccess.getEchelleBooleenneAccess().getFauxNombreParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getEchelleBooleenneAccess().getFauxNombreParserRuleCall_3_1_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__FauxAssignment_3_1"


    // $ANTLR start "rule__EchelleBooleenne__NaAutoriseAssignment_4"
    // InternalGrilleTxt.g:3075:1: rule__EchelleBooleenne__NaAutoriseAssignment_4 : ( ( 'naAutorise' ) ) ;
    public final void rule__EchelleBooleenne__NaAutoriseAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3079:1: ( ( ( 'naAutorise' ) ) )
            // InternalGrilleTxt.g:3080:2: ( ( 'naAutorise' ) )
            {
            // InternalGrilleTxt.g:3080:2: ( ( 'naAutorise' ) )
            // InternalGrilleTxt.g:3081:3: ( 'naAutorise' )
            {
             before(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseNaAutoriseKeyword_4_0()); 
            // InternalGrilleTxt.g:3082:3: ( 'naAutorise' )
            // InternalGrilleTxt.g:3083:4: 'naAutorise'
            {
             before(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseNaAutoriseKeyword_4_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseNaAutoriseKeyword_4_0()); 

            }

             after(grammarAccess.getEchelleBooleenneAccess().getNaAutoriseNaAutoriseKeyword_4_0()); 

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
    // $ANTLR end "rule__EchelleBooleenne__NaAutoriseAssignment_4"


    // $ANTLR start "rule__EchelleEnumeree__NomAssignment_1"
    // InternalGrilleTxt.g:3094:1: rule__EchelleEnumeree__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__EchelleEnumeree__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3098:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:3099:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:3099:2: ( ruleEString )
            // InternalGrilleTxt.g:3100:3: ruleEString
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getEchelleEnumereeAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__NomAssignment_1"


    // $ANTLR start "rule__EchelleEnumeree__NaAutoriseAssignment_2"
    // InternalGrilleTxt.g:3109:1: rule__EchelleEnumeree__NaAutoriseAssignment_2 : ( ( 'naAutorise' ) ) ;
    public final void rule__EchelleEnumeree__NaAutoriseAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3113:1: ( ( ( 'naAutorise' ) ) )
            // InternalGrilleTxt.g:3114:2: ( ( 'naAutorise' ) )
            {
            // InternalGrilleTxt.g:3114:2: ( ( 'naAutorise' ) )
            // InternalGrilleTxt.g:3115:3: ( 'naAutorise' )
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseNaAutoriseKeyword_2_0()); 
            // InternalGrilleTxt.g:3116:3: ( 'naAutorise' )
            // InternalGrilleTxt.g:3117:4: 'naAutorise'
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseNaAutoriseKeyword_2_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseNaAutoriseKeyword_2_0()); 

            }

             after(grammarAccess.getEchelleEnumereeAccess().getNaAutoriseNaAutoriseKeyword_2_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__NaAutoriseAssignment_2"


    // $ANTLR start "rule__EchelleEnumeree__NiveauxAssignment_4"
    // InternalGrilleTxt.g:3128:1: rule__EchelleEnumeree__NiveauxAssignment_4 : ( ruleNiveau ) ;
    public final void rule__EchelleEnumeree__NiveauxAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3132:1: ( ( ruleNiveau ) )
            // InternalGrilleTxt.g:3133:2: ( ruleNiveau )
            {
            // InternalGrilleTxt.g:3133:2: ( ruleNiveau )
            // InternalGrilleTxt.g:3134:3: ruleNiveau
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleNiveau();

            state._fsp--;

             after(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_4_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__NiveauxAssignment_4"


    // $ANTLR start "rule__EchelleEnumeree__NiveauxAssignment_5_1"
    // InternalGrilleTxt.g:3143:1: rule__EchelleEnumeree__NiveauxAssignment_5_1 : ( ruleNiveau ) ;
    public final void rule__EchelleEnumeree__NiveauxAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3147:1: ( ( ruleNiveau ) )
            // InternalGrilleTxt.g:3148:2: ( ruleNiveau )
            {
            // InternalGrilleTxt.g:3148:2: ( ruleNiveau )
            // InternalGrilleTxt.g:3149:3: ruleNiveau
            {
             before(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_5_1_0()); 
            pushFollow(FOLLOW_2);
            ruleNiveau();

            state._fsp--;

             after(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_5_1_0()); 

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
    // $ANTLR end "rule__EchelleEnumeree__NiveauxAssignment_5_1"


    // $ANTLR start "rule__EchelleIntervalle__NomAssignment_1"
    // InternalGrilleTxt.g:3158:1: rule__EchelleIntervalle__NomAssignment_1 : ( ruleEString ) ;
    public final void rule__EchelleIntervalle__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3162:1: ( ( ruleEString ) )
            // InternalGrilleTxt.g:3163:2: ( ruleEString )
            {
            // InternalGrilleTxt.g:3163:2: ( ruleEString )
            // InternalGrilleTxt.g:3164:3: ruleEString
            {
             before(grammarAccess.getEchelleIntervalleAccess().getNomEStringParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getEchelleIntervalleAccess().getNomEStringParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__EchelleIntervalle__NomAssignment_1"


    // $ANTLR start "rule__EchelleIntervalle__MinAssignment_3"
    // InternalGrilleTxt.g:3173:1: rule__EchelleIntervalle__MinAssignment_3 : ( ruleNombre ) ;
    public final void rule__EchelleIntervalle__MinAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3177:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:3178:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:3178:2: ( ruleNombre )
            // InternalGrilleTxt.g:3179:3: ruleNombre
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMinNombreParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getEchelleIntervalleAccess().getMinNombreParserRuleCall_3_0()); 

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
    // $ANTLR end "rule__EchelleIntervalle__MinAssignment_3"


    // $ANTLR start "rule__EchelleIntervalle__MaxAssignment_5"
    // InternalGrilleTxt.g:3188:1: rule__EchelleIntervalle__MaxAssignment_5 : ( ruleNombre ) ;
    public final void rule__EchelleIntervalle__MaxAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3192:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:3193:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:3193:2: ( ruleNombre )
            // InternalGrilleTxt.g:3194:3: ruleNombre
            {
             before(grammarAccess.getEchelleIntervalleAccess().getMaxNombreParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getEchelleIntervalleAccess().getMaxNombreParserRuleCall_5_0()); 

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
    // $ANTLR end "rule__EchelleIntervalle__MaxAssignment_5"


    // $ANTLR start "rule__EchelleIntervalle__NaAutoriseAssignment_6"
    // InternalGrilleTxt.g:3203:1: rule__EchelleIntervalle__NaAutoriseAssignment_6 : ( ( 'naAutorise' ) ) ;
    public final void rule__EchelleIntervalle__NaAutoriseAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3207:1: ( ( ( 'naAutorise' ) ) )
            // InternalGrilleTxt.g:3208:2: ( ( 'naAutorise' ) )
            {
            // InternalGrilleTxt.g:3208:2: ( ( 'naAutorise' ) )
            // InternalGrilleTxt.g:3209:3: ( 'naAutorise' )
            {
             before(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseNaAutoriseKeyword_6_0()); 
            // InternalGrilleTxt.g:3210:3: ( 'naAutorise' )
            // InternalGrilleTxt.g:3211:4: 'naAutorise'
            {
             before(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseNaAutoriseKeyword_6_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseNaAutoriseKeyword_6_0()); 

            }

             after(grammarAccess.getEchelleIntervalleAccess().getNaAutoriseNaAutoriseKeyword_6_0()); 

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
    // $ANTLR end "rule__EchelleIntervalle__NaAutoriseAssignment_6"


    // $ANTLR start "rule__Niveau__LabelAssignment_0"
    // InternalGrilleTxt.g:3222:1: rule__Niveau__LabelAssignment_0 : ( RULE_STRING ) ;
    public final void rule__Niveau__LabelAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3226:1: ( ( RULE_STRING ) )
            // InternalGrilleTxt.g:3227:2: ( RULE_STRING )
            {
            // InternalGrilleTxt.g:3227:2: ( RULE_STRING )
            // InternalGrilleTxt.g:3228:3: RULE_STRING
            {
             before(grammarAccess.getNiveauAccess().getLabelSTRINGTerminalRuleCall_0_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getNiveauAccess().getLabelSTRINGTerminalRuleCall_0_0()); 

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
    // $ANTLR end "rule__Niveau__LabelAssignment_0"


    // $ANTLR start "rule__Niveau__ValeurAssignment_2"
    // InternalGrilleTxt.g:3237:1: rule__Niveau__ValeurAssignment_2 : ( ruleNombre ) ;
    public final void rule__Niveau__ValeurAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalGrilleTxt.g:3241:1: ( ( ruleNombre ) )
            // InternalGrilleTxt.g:3242:2: ( ruleNombre )
            {
            // InternalGrilleTxt.g:3242:2: ( ruleNombre )
            // InternalGrilleTxt.g:3243:3: ruleNombre
            {
             before(grammarAccess.getNiveauAccess().getValeurNombreParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleNombre();

            state._fsp--;

             after(grammarAccess.getNiveauAccess().getValeurNombreParserRuleCall_2_0()); 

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
    // $ANTLR end "rule__Niveau__ValeurAssignment_2"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000800000040L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000064000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000100002L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000010010L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000148010000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000148000002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000208000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000530000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000500002L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000004030000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000004000008000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000080000002L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000040L});

}