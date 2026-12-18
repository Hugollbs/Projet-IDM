package fr.n7.evaluation.grille.xtext.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import fr.n7.evaluation.grille.xtext.services.GrilleTxtGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalGrilleTxtParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'grille'", "'noteMax'", "'epreuve'", "'metaDonnees'", "'{'", "'}'", "'echelles'", "'rubriques'", "'='", "'rubrique'", "'coefficient'", "'critere'", "'echelle'", "'automatique'", "'script'", "'trace'", "'regle'", "'booleenne'", "'vrai'", "'faux'", "'naAutorise'", "'enumeree'", "','", "'intervalle'", "'min'", "'max'", "'-'", "'.'"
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

        public InternalGrilleTxtParser(TokenStream input, GrilleTxtGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Grille";
       	}

       	@Override
       	protected GrilleTxtGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleGrille"
    // InternalGrilleTxt.g:64:1: entryRuleGrille returns [EObject current=null] : iv_ruleGrille= ruleGrille EOF ;
    public final EObject entryRuleGrille() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleGrille = null;


        try {
            // InternalGrilleTxt.g:64:47: (iv_ruleGrille= ruleGrille EOF )
            // InternalGrilleTxt.g:65:2: iv_ruleGrille= ruleGrille EOF
            {
             newCompositeNode(grammarAccess.getGrilleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleGrille=ruleGrille();

            state._fsp--;

             current =iv_ruleGrille; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleGrille"


    // $ANTLR start "ruleGrille"
    // InternalGrilleTxt.g:71:1: ruleGrille returns [EObject current=null] : (otherlv_0= 'grille' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'noteMax' ( (lv_noteMax_3_0= ruleNombre ) ) otherlv_4= 'epreuve' ( (otherlv_5= RULE_STRING ) ) (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )? (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )? otherlv_14= 'rubriques' otherlv_15= '{' ( (lv_rubriques_16_0= ruleRubrique ) )+ otherlv_17= '}' ) ;
    public final EObject ruleGrille() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_17=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_noteMax_3_0 = null;

        EObject lv_metaDonnees_8_0 = null;

        EObject lv_echelles_12_0 = null;

        EObject lv_rubriques_16_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:77:2: ( (otherlv_0= 'grille' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'noteMax' ( (lv_noteMax_3_0= ruleNombre ) ) otherlv_4= 'epreuve' ( (otherlv_5= RULE_STRING ) ) (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )? (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )? otherlv_14= 'rubriques' otherlv_15= '{' ( (lv_rubriques_16_0= ruleRubrique ) )+ otherlv_17= '}' ) )
            // InternalGrilleTxt.g:78:2: (otherlv_0= 'grille' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'noteMax' ( (lv_noteMax_3_0= ruleNombre ) ) otherlv_4= 'epreuve' ( (otherlv_5= RULE_STRING ) ) (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )? (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )? otherlv_14= 'rubriques' otherlv_15= '{' ( (lv_rubriques_16_0= ruleRubrique ) )+ otherlv_17= '}' )
            {
            // InternalGrilleTxt.g:78:2: (otherlv_0= 'grille' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'noteMax' ( (lv_noteMax_3_0= ruleNombre ) ) otherlv_4= 'epreuve' ( (otherlv_5= RULE_STRING ) ) (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )? (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )? otherlv_14= 'rubriques' otherlv_15= '{' ( (lv_rubriques_16_0= ruleRubrique ) )+ otherlv_17= '}' )
            // InternalGrilleTxt.g:79:3: otherlv_0= 'grille' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'noteMax' ( (lv_noteMax_3_0= ruleNombre ) ) otherlv_4= 'epreuve' ( (otherlv_5= RULE_STRING ) ) (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )? (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )? otherlv_14= 'rubriques' otherlv_15= '{' ( (lv_rubriques_16_0= ruleRubrique ) )+ otherlv_17= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getGrilleAccess().getGrilleKeyword_0());
            		
            // InternalGrilleTxt.g:83:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:84:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:84:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:85:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getGrilleAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_4);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getGrilleRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getGrilleAccess().getNoteMaxKeyword_2());
            		
            // InternalGrilleTxt.g:106:3: ( (lv_noteMax_3_0= ruleNombre ) )
            // InternalGrilleTxt.g:107:4: (lv_noteMax_3_0= ruleNombre )
            {
            // InternalGrilleTxt.g:107:4: (lv_noteMax_3_0= ruleNombre )
            // InternalGrilleTxt.g:108:5: lv_noteMax_3_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getGrilleAccess().getNoteMaxNombreParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_6);
            lv_noteMax_3_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getGrilleRule());
            					}
            					set(
            						current,
            						"noteMax",
            						lv_noteMax_3_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,13,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getGrilleAccess().getEpreuveKeyword_4());
            		
            // InternalGrilleTxt.g:129:3: ( (otherlv_5= RULE_STRING ) )
            // InternalGrilleTxt.g:130:4: (otherlv_5= RULE_STRING )
            {
            // InternalGrilleTxt.g:130:4: (otherlv_5= RULE_STRING )
            // InternalGrilleTxt.g:131:5: otherlv_5= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGrilleRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_STRING,FOLLOW_8); 

            					newLeafNode(otherlv_5, grammarAccess.getGrilleAccess().getEpreuveEpreuveCrossReference_5_0());
            				

            }


            }

            // InternalGrilleTxt.g:142:3: (otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}' )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==14) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalGrilleTxt.g:143:4: otherlv_6= 'metaDonnees' otherlv_7= '{' ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )* otherlv_9= '}'
                    {
                    otherlv_6=(Token)match(input,14,FOLLOW_9); 

                    				newLeafNode(otherlv_6, grammarAccess.getGrilleAccess().getMetaDonneesKeyword_6_0());
                    			
                    otherlv_7=(Token)match(input,15,FOLLOW_10); 

                    				newLeafNode(otherlv_7, grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_6_1());
                    			
                    // InternalGrilleTxt.g:151:4: ( (lv_metaDonnees_8_0= ruleMetaDonnee ) )*
                    loop1:
                    do {
                        int alt1=2;
                        int LA1_0 = input.LA(1);

                        if ( (LA1_0==RULE_STRING) ) {
                            alt1=1;
                        }


                        switch (alt1) {
                    	case 1 :
                    	    // InternalGrilleTxt.g:152:5: (lv_metaDonnees_8_0= ruleMetaDonnee )
                    	    {
                    	    // InternalGrilleTxt.g:152:5: (lv_metaDonnees_8_0= ruleMetaDonnee )
                    	    // InternalGrilleTxt.g:153:6: lv_metaDonnees_8_0= ruleMetaDonnee
                    	    {

                    	    						newCompositeNode(grammarAccess.getGrilleAccess().getMetaDonneesMetaDonneeParserRuleCall_6_2_0());
                    	    					
                    	    pushFollow(FOLLOW_10);
                    	    lv_metaDonnees_8_0=ruleMetaDonnee();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getGrilleRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"metaDonnees",
                    	    							lv_metaDonnees_8_0,
                    	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.MetaDonnee");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop1;
                        }
                    } while (true);

                    otherlv_9=(Token)match(input,16,FOLLOW_11); 

                    				newLeafNode(otherlv_9, grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_6_3());
                    			

                    }
                    break;

            }

            // InternalGrilleTxt.g:175:3: (otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}' )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==17) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalGrilleTxt.g:176:4: otherlv_10= 'echelles' otherlv_11= '{' ( (lv_echelles_12_0= ruleEchelle ) )* otherlv_13= '}'
                    {
                    otherlv_10=(Token)match(input,17,FOLLOW_9); 

                    				newLeafNode(otherlv_10, grammarAccess.getGrilleAccess().getEchellesKeyword_7_0());
                    			
                    otherlv_11=(Token)match(input,15,FOLLOW_12); 

                    				newLeafNode(otherlv_11, grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_7_1());
                    			
                    // InternalGrilleTxt.g:184:4: ( (lv_echelles_12_0= ruleEchelle ) )*
                    loop3:
                    do {
                        int alt3=2;
                        int LA3_0 = input.LA(1);

                        if ( (LA3_0==28||LA3_0==32||LA3_0==34) ) {
                            alt3=1;
                        }


                        switch (alt3) {
                    	case 1 :
                    	    // InternalGrilleTxt.g:185:5: (lv_echelles_12_0= ruleEchelle )
                    	    {
                    	    // InternalGrilleTxt.g:185:5: (lv_echelles_12_0= ruleEchelle )
                    	    // InternalGrilleTxt.g:186:6: lv_echelles_12_0= ruleEchelle
                    	    {

                    	    						newCompositeNode(grammarAccess.getGrilleAccess().getEchellesEchelleParserRuleCall_7_2_0());
                    	    					
                    	    pushFollow(FOLLOW_12);
                    	    lv_echelles_12_0=ruleEchelle();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getGrilleRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"echelles",
                    	    							lv_echelles_12_0,
                    	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Echelle");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop3;
                        }
                    } while (true);

                    otherlv_13=(Token)match(input,16,FOLLOW_13); 

                    				newLeafNode(otherlv_13, grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_7_3());
                    			

                    }
                    break;

            }

            otherlv_14=(Token)match(input,18,FOLLOW_9); 

            			newLeafNode(otherlv_14, grammarAccess.getGrilleAccess().getRubriquesKeyword_8());
            		
            otherlv_15=(Token)match(input,15,FOLLOW_14); 

            			newLeafNode(otherlv_15, grammarAccess.getGrilleAccess().getLeftCurlyBracketKeyword_9());
            		
            // InternalGrilleTxt.g:216:3: ( (lv_rubriques_16_0= ruleRubrique ) )+
            int cnt5=0;
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==20) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalGrilleTxt.g:217:4: (lv_rubriques_16_0= ruleRubrique )
            	    {
            	    // InternalGrilleTxt.g:217:4: (lv_rubriques_16_0= ruleRubrique )
            	    // InternalGrilleTxt.g:218:5: lv_rubriques_16_0= ruleRubrique
            	    {

            	    					newCompositeNode(grammarAccess.getGrilleAccess().getRubriquesRubriqueParserRuleCall_10_0());
            	    				
            	    pushFollow(FOLLOW_15);
            	    lv_rubriques_16_0=ruleRubrique();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getGrilleRule());
            	    					}
            	    					add(
            	    						current,
            	    						"rubriques",
            	    						lv_rubriques_16_0,
            	    						"fr.n7.evaluation.grille.xtext.GrilleTxt.Rubrique");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt5 >= 1 ) break loop5;
                        EarlyExitException eee =
                            new EarlyExitException(5, input);
                        throw eee;
                }
                cnt5++;
            } while (true);

            otherlv_17=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_17, grammarAccess.getGrilleAccess().getRightCurlyBracketKeyword_11());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleGrille"


    // $ANTLR start "entryRuleMetaDonnee"
    // InternalGrilleTxt.g:243:1: entryRuleMetaDonnee returns [EObject current=null] : iv_ruleMetaDonnee= ruleMetaDonnee EOF ;
    public final EObject entryRuleMetaDonnee() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMetaDonnee = null;


        try {
            // InternalGrilleTxt.g:243:51: (iv_ruleMetaDonnee= ruleMetaDonnee EOF )
            // InternalGrilleTxt.g:244:2: iv_ruleMetaDonnee= ruleMetaDonnee EOF
            {
             newCompositeNode(grammarAccess.getMetaDonneeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMetaDonnee=ruleMetaDonnee();

            state._fsp--;

             current =iv_ruleMetaDonnee; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMetaDonnee"


    // $ANTLR start "ruleMetaDonnee"
    // InternalGrilleTxt.g:250:1: ruleMetaDonnee returns [EObject current=null] : ( ( (lv_cle_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleMetaDonnee() throws RecognitionException {
        EObject current = null;

        Token lv_cle_0_0=null;
        Token otherlv_1=null;
        Token lv_valeur_2_0=null;


        	enterRule();

        try {
            // InternalGrilleTxt.g:256:2: ( ( ( (lv_cle_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= RULE_STRING ) ) ) )
            // InternalGrilleTxt.g:257:2: ( ( (lv_cle_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= RULE_STRING ) ) )
            {
            // InternalGrilleTxt.g:257:2: ( ( (lv_cle_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= RULE_STRING ) ) )
            // InternalGrilleTxt.g:258:3: ( (lv_cle_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= RULE_STRING ) )
            {
            // InternalGrilleTxt.g:258:3: ( (lv_cle_0_0= RULE_STRING ) )
            // InternalGrilleTxt.g:259:4: (lv_cle_0_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:259:4: (lv_cle_0_0= RULE_STRING )
            // InternalGrilleTxt.g:260:5: lv_cle_0_0= RULE_STRING
            {
            lv_cle_0_0=(Token)match(input,RULE_STRING,FOLLOW_16); 

            					newLeafNode(lv_cle_0_0, grammarAccess.getMetaDonneeAccess().getCleSTRINGTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMetaDonneeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"cle",
            						lv_cle_0_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_1=(Token)match(input,19,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getMetaDonneeAccess().getEqualsSignKeyword_1());
            		
            // InternalGrilleTxt.g:280:3: ( (lv_valeur_2_0= RULE_STRING ) )
            // InternalGrilleTxt.g:281:4: (lv_valeur_2_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:281:4: (lv_valeur_2_0= RULE_STRING )
            // InternalGrilleTxt.g:282:5: lv_valeur_2_0= RULE_STRING
            {
            lv_valeur_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_valeur_2_0, grammarAccess.getMetaDonneeAccess().getValeurSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMetaDonneeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"valeur",
            						lv_valeur_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMetaDonnee"


    // $ANTLR start "entryRuleRubrique"
    // InternalGrilleTxt.g:302:1: entryRuleRubrique returns [EObject current=null] : iv_ruleRubrique= ruleRubrique EOF ;
    public final EObject entryRuleRubrique() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRubrique = null;


        try {
            // InternalGrilleTxt.g:302:49: (iv_ruleRubrique= ruleRubrique EOF )
            // InternalGrilleTxt.g:303:2: iv_ruleRubrique= ruleRubrique EOF
            {
             newCompositeNode(grammarAccess.getRubriqueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRubrique=ruleRubrique();

            state._fsp--;

             current =iv_ruleRubrique; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRubrique"


    // $ANTLR start "ruleRubrique"
    // InternalGrilleTxt.g:309:1: ruleRubrique returns [EObject current=null] : (otherlv_0= 'rubrique' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )? otherlv_4= '{' (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )? ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )* otherlv_11= '}' ) ;
    public final EObject ruleRubrique() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_coefficient_3_0 = null;

        EObject lv_metaDonnees_7_0 = null;

        EObject lv_criteres_9_0 = null;

        EObject lv_sousRubriques_10_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:315:2: ( (otherlv_0= 'rubrique' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )? otherlv_4= '{' (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )? ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )* otherlv_11= '}' ) )
            // InternalGrilleTxt.g:316:2: (otherlv_0= 'rubrique' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )? otherlv_4= '{' (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )? ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )* otherlv_11= '}' )
            {
            // InternalGrilleTxt.g:316:2: (otherlv_0= 'rubrique' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )? otherlv_4= '{' (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )? ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )* otherlv_11= '}' )
            // InternalGrilleTxt.g:317:3: otherlv_0= 'rubrique' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )? otherlv_4= '{' (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )? ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )* otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRubriqueAccess().getRubriqueKeyword_0());
            		
            // InternalGrilleTxt.g:321:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:322:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:322:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:323:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getRubriqueAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_17);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRubriqueRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGrilleTxt.g:340:3: (otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==21) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalGrilleTxt.g:341:4: otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) )
                    {
                    otherlv_2=(Token)match(input,21,FOLLOW_5); 

                    				newLeafNode(otherlv_2, grammarAccess.getRubriqueAccess().getCoefficientKeyword_2_0());
                    			
                    // InternalGrilleTxt.g:345:4: ( (lv_coefficient_3_0= ruleNombre ) )
                    // InternalGrilleTxt.g:346:5: (lv_coefficient_3_0= ruleNombre )
                    {
                    // InternalGrilleTxt.g:346:5: (lv_coefficient_3_0= ruleNombre )
                    // InternalGrilleTxt.g:347:6: lv_coefficient_3_0= ruleNombre
                    {

                    						newCompositeNode(grammarAccess.getRubriqueAccess().getCoefficientNombreParserRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_9);
                    lv_coefficient_3_0=ruleNombre();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRubriqueRule());
                    						}
                    						set(
                    							current,
                    							"coefficient",
                    							lv_coefficient_3_0,
                    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_4=(Token)match(input,15,FOLLOW_18); 

            			newLeafNode(otherlv_4, grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalGrilleTxt.g:369:3: (otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}' )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==14) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalGrilleTxt.g:370:4: otherlv_5= 'metaDonnees' otherlv_6= '{' ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )* otherlv_8= '}'
                    {
                    otherlv_5=(Token)match(input,14,FOLLOW_9); 

                    				newLeafNode(otherlv_5, grammarAccess.getRubriqueAccess().getMetaDonneesKeyword_4_0());
                    			
                    otherlv_6=(Token)match(input,15,FOLLOW_10); 

                    				newLeafNode(otherlv_6, grammarAccess.getRubriqueAccess().getLeftCurlyBracketKeyword_4_1());
                    			
                    // InternalGrilleTxt.g:378:4: ( (lv_metaDonnees_7_0= ruleMetaDonnee ) )*
                    loop7:
                    do {
                        int alt7=2;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0==RULE_STRING) ) {
                            alt7=1;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalGrilleTxt.g:379:5: (lv_metaDonnees_7_0= ruleMetaDonnee )
                    	    {
                    	    // InternalGrilleTxt.g:379:5: (lv_metaDonnees_7_0= ruleMetaDonnee )
                    	    // InternalGrilleTxt.g:380:6: lv_metaDonnees_7_0= ruleMetaDonnee
                    	    {

                    	    						newCompositeNode(grammarAccess.getRubriqueAccess().getMetaDonneesMetaDonneeParserRuleCall_4_2_0());
                    	    					
                    	    pushFollow(FOLLOW_10);
                    	    lv_metaDonnees_7_0=ruleMetaDonnee();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getRubriqueRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"metaDonnees",
                    	    							lv_metaDonnees_7_0,
                    	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.MetaDonnee");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);

                    otherlv_8=(Token)match(input,16,FOLLOW_19); 

                    				newLeafNode(otherlv_8, grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_4_3());
                    			

                    }
                    break;

            }

            // InternalGrilleTxt.g:402:3: ( ( (lv_criteres_9_0= ruleCritere ) ) | ( (lv_sousRubriques_10_0= ruleRubrique ) ) )*
            loop9:
            do {
                int alt9=3;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==22) ) {
                    alt9=1;
                }
                else if ( (LA9_0==20) ) {
                    alt9=2;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalGrilleTxt.g:403:4: ( (lv_criteres_9_0= ruleCritere ) )
            	    {
            	    // InternalGrilleTxt.g:403:4: ( (lv_criteres_9_0= ruleCritere ) )
            	    // InternalGrilleTxt.g:404:5: (lv_criteres_9_0= ruleCritere )
            	    {
            	    // InternalGrilleTxt.g:404:5: (lv_criteres_9_0= ruleCritere )
            	    // InternalGrilleTxt.g:405:6: lv_criteres_9_0= ruleCritere
            	    {

            	    						newCompositeNode(grammarAccess.getRubriqueAccess().getCriteresCritereParserRuleCall_5_0_0());
            	    					
            	    pushFollow(FOLLOW_19);
            	    lv_criteres_9_0=ruleCritere();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getRubriqueRule());
            	    						}
            	    						add(
            	    							current,
            	    							"criteres",
            	    							lv_criteres_9_0,
            	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Critere");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalGrilleTxt.g:423:4: ( (lv_sousRubriques_10_0= ruleRubrique ) )
            	    {
            	    // InternalGrilleTxt.g:423:4: ( (lv_sousRubriques_10_0= ruleRubrique ) )
            	    // InternalGrilleTxt.g:424:5: (lv_sousRubriques_10_0= ruleRubrique )
            	    {
            	    // InternalGrilleTxt.g:424:5: (lv_sousRubriques_10_0= ruleRubrique )
            	    // InternalGrilleTxt.g:425:6: lv_sousRubriques_10_0= ruleRubrique
            	    {

            	    						newCompositeNode(grammarAccess.getRubriqueAccess().getSousRubriquesRubriqueParserRuleCall_5_1_0());
            	    					
            	    pushFollow(FOLLOW_19);
            	    lv_sousRubriques_10_0=ruleRubrique();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getRubriqueRule());
            	    						}
            	    						add(
            	    							current,
            	    							"sousRubriques",
            	    							lv_sousRubriques_10_0,
            	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Rubrique");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_11=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getRubriqueAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRubrique"


    // $ANTLR start "entryRuleCritere"
    // InternalGrilleTxt.g:451:1: entryRuleCritere returns [EObject current=null] : iv_ruleCritere= ruleCritere EOF ;
    public final EObject entryRuleCritere() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCritere = null;


        try {
            // InternalGrilleTxt.g:451:48: (iv_ruleCritere= ruleCritere EOF )
            // InternalGrilleTxt.g:452:2: iv_ruleCritere= ruleCritere EOF
            {
             newCompositeNode(grammarAccess.getCritereRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCritere=ruleCritere();

            state._fsp--;

             current =iv_ruleCritere; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCritere"


    // $ANTLR start "ruleCritere"
    // InternalGrilleTxt.g:458:1: ruleCritere returns [EObject current=null] : (otherlv_0= 'critere' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) otherlv_4= 'echelle' ( (otherlv_5= RULE_STRING ) ) ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )? ) ;
    public final EObject ruleCritere() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_automatique_6_0=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_coefficient_3_0 = null;

        EObject lv_evaluationAutomatique_7_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:464:2: ( (otherlv_0= 'critere' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) otherlv_4= 'echelle' ( (otherlv_5= RULE_STRING ) ) ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )? ) )
            // InternalGrilleTxt.g:465:2: (otherlv_0= 'critere' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) otherlv_4= 'echelle' ( (otherlv_5= RULE_STRING ) ) ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )? )
            {
            // InternalGrilleTxt.g:465:2: (otherlv_0= 'critere' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) otherlv_4= 'echelle' ( (otherlv_5= RULE_STRING ) ) ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )? )
            // InternalGrilleTxt.g:466:3: otherlv_0= 'critere' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'coefficient' ( (lv_coefficient_3_0= ruleNombre ) ) otherlv_4= 'echelle' ( (otherlv_5= RULE_STRING ) ) ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )?
            {
            otherlv_0=(Token)match(input,22,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCritereAccess().getCritereKeyword_0());
            		
            // InternalGrilleTxt.g:470:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:471:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:471:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:472:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getCritereAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_20);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCritereRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getCritereAccess().getCoefficientKeyword_2());
            		
            // InternalGrilleTxt.g:493:3: ( (lv_coefficient_3_0= ruleNombre ) )
            // InternalGrilleTxt.g:494:4: (lv_coefficient_3_0= ruleNombre )
            {
            // InternalGrilleTxt.g:494:4: (lv_coefficient_3_0= ruleNombre )
            // InternalGrilleTxt.g:495:5: lv_coefficient_3_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getCritereAccess().getCoefficientNombreParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_21);
            lv_coefficient_3_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCritereRule());
            					}
            					set(
            						current,
            						"coefficient",
            						lv_coefficient_3_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,23,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getCritereAccess().getEchelleKeyword_4());
            		
            // InternalGrilleTxt.g:516:3: ( (otherlv_5= RULE_STRING ) )
            // InternalGrilleTxt.g:517:4: (otherlv_5= RULE_STRING )
            {
            // InternalGrilleTxt.g:517:4: (otherlv_5= RULE_STRING )
            // InternalGrilleTxt.g:518:5: otherlv_5= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCritereRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_STRING,FOLLOW_22); 

            					newLeafNode(otherlv_5, grammarAccess.getCritereAccess().getEchelleEchelleCrossReference_5_0());
            				

            }


            }

            // InternalGrilleTxt.g:529:3: ( ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==24) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalGrilleTxt.g:530:4: ( (lv_automatique_6_0= 'automatique' ) ) ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) )
                    {
                    // InternalGrilleTxt.g:530:4: ( (lv_automatique_6_0= 'automatique' ) )
                    // InternalGrilleTxt.g:531:5: (lv_automatique_6_0= 'automatique' )
                    {
                    // InternalGrilleTxt.g:531:5: (lv_automatique_6_0= 'automatique' )
                    // InternalGrilleTxt.g:532:6: lv_automatique_6_0= 'automatique'
                    {
                    lv_automatique_6_0=(Token)match(input,24,FOLLOW_23); 

                    						newLeafNode(lv_automatique_6_0, grammarAccess.getCritereAccess().getAutomatiqueAutomatiqueKeyword_6_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCritereRule());
                    						}
                    						setWithLastConsumed(current, "automatique", lv_automatique_6_0 != null, "automatique");
                    					

                    }


                    }

                    // InternalGrilleTxt.g:544:4: ( (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique ) )
                    // InternalGrilleTxt.g:545:5: (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique )
                    {
                    // InternalGrilleTxt.g:545:5: (lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique )
                    // InternalGrilleTxt.g:546:6: lv_evaluationAutomatique_7_0= ruleEvaluationAutomatique
                    {

                    						newCompositeNode(grammarAccess.getCritereAccess().getEvaluationAutomatiqueEvaluationAutomatiqueParserRuleCall_6_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_evaluationAutomatique_7_0=ruleEvaluationAutomatique();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCritereRule());
                    						}
                    						set(
                    							current,
                    							"evaluationAutomatique",
                    							lv_evaluationAutomatique_7_0,
                    							"fr.n7.evaluation.grille.xtext.GrilleTxt.EvaluationAutomatique");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCritere"


    // $ANTLR start "entryRuleEvaluationAutomatique"
    // InternalGrilleTxt.g:568:1: entryRuleEvaluationAutomatique returns [EObject current=null] : iv_ruleEvaluationAutomatique= ruleEvaluationAutomatique EOF ;
    public final EObject entryRuleEvaluationAutomatique() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEvaluationAutomatique = null;


        try {
            // InternalGrilleTxt.g:568:62: (iv_ruleEvaluationAutomatique= ruleEvaluationAutomatique EOF )
            // InternalGrilleTxt.g:569:2: iv_ruleEvaluationAutomatique= ruleEvaluationAutomatique EOF
            {
             newCompositeNode(grammarAccess.getEvaluationAutomatiqueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEvaluationAutomatique=ruleEvaluationAutomatique();

            state._fsp--;

             current =iv_ruleEvaluationAutomatique; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEvaluationAutomatique"


    // $ANTLR start "ruleEvaluationAutomatique"
    // InternalGrilleTxt.g:575:1: ruleEvaluationAutomatique returns [EObject current=null] : (otherlv_0= 'script' ( (lv_script_1_0= RULE_STRING ) ) otherlv_2= 'trace' ( (lv_traceFichier_3_0= RULE_STRING ) ) otherlv_4= 'regle' ( (lv_regleExtraction_5_0= RULE_STRING ) ) ) ;
    public final EObject ruleEvaluationAutomatique() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_script_1_0=null;
        Token otherlv_2=null;
        Token lv_traceFichier_3_0=null;
        Token otherlv_4=null;
        Token lv_regleExtraction_5_0=null;


        	enterRule();

        try {
            // InternalGrilleTxt.g:581:2: ( (otherlv_0= 'script' ( (lv_script_1_0= RULE_STRING ) ) otherlv_2= 'trace' ( (lv_traceFichier_3_0= RULE_STRING ) ) otherlv_4= 'regle' ( (lv_regleExtraction_5_0= RULE_STRING ) ) ) )
            // InternalGrilleTxt.g:582:2: (otherlv_0= 'script' ( (lv_script_1_0= RULE_STRING ) ) otherlv_2= 'trace' ( (lv_traceFichier_3_0= RULE_STRING ) ) otherlv_4= 'regle' ( (lv_regleExtraction_5_0= RULE_STRING ) ) )
            {
            // InternalGrilleTxt.g:582:2: (otherlv_0= 'script' ( (lv_script_1_0= RULE_STRING ) ) otherlv_2= 'trace' ( (lv_traceFichier_3_0= RULE_STRING ) ) otherlv_4= 'regle' ( (lv_regleExtraction_5_0= RULE_STRING ) ) )
            // InternalGrilleTxt.g:583:3: otherlv_0= 'script' ( (lv_script_1_0= RULE_STRING ) ) otherlv_2= 'trace' ( (lv_traceFichier_3_0= RULE_STRING ) ) otherlv_4= 'regle' ( (lv_regleExtraction_5_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,25,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getEvaluationAutomatiqueAccess().getScriptKeyword_0());
            		
            // InternalGrilleTxt.g:587:3: ( (lv_script_1_0= RULE_STRING ) )
            // InternalGrilleTxt.g:588:4: (lv_script_1_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:588:4: (lv_script_1_0= RULE_STRING )
            // InternalGrilleTxt.g:589:5: lv_script_1_0= RULE_STRING
            {
            lv_script_1_0=(Token)match(input,RULE_STRING,FOLLOW_24); 

            					newLeafNode(lv_script_1_0, grammarAccess.getEvaluationAutomatiqueAccess().getScriptSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEvaluationAutomatiqueRule());
            					}
            					setWithLastConsumed(
            						current,
            						"script",
            						lv_script_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getEvaluationAutomatiqueAccess().getTraceKeyword_2());
            		
            // InternalGrilleTxt.g:609:3: ( (lv_traceFichier_3_0= RULE_STRING ) )
            // InternalGrilleTxt.g:610:4: (lv_traceFichier_3_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:610:4: (lv_traceFichier_3_0= RULE_STRING )
            // InternalGrilleTxt.g:611:5: lv_traceFichier_3_0= RULE_STRING
            {
            lv_traceFichier_3_0=(Token)match(input,RULE_STRING,FOLLOW_25); 

            					newLeafNode(lv_traceFichier_3_0, grammarAccess.getEvaluationAutomatiqueAccess().getTraceFichierSTRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEvaluationAutomatiqueRule());
            					}
            					setWithLastConsumed(
            						current,
            						"traceFichier",
            						lv_traceFichier_3_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_4=(Token)match(input,27,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getEvaluationAutomatiqueAccess().getRegleKeyword_4());
            		
            // InternalGrilleTxt.g:631:3: ( (lv_regleExtraction_5_0= RULE_STRING ) )
            // InternalGrilleTxt.g:632:4: (lv_regleExtraction_5_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:632:4: (lv_regleExtraction_5_0= RULE_STRING )
            // InternalGrilleTxt.g:633:5: lv_regleExtraction_5_0= RULE_STRING
            {
            lv_regleExtraction_5_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_regleExtraction_5_0, grammarAccess.getEvaluationAutomatiqueAccess().getRegleExtractionSTRINGTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEvaluationAutomatiqueRule());
            					}
            					setWithLastConsumed(
            						current,
            						"regleExtraction",
            						lv_regleExtraction_5_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEvaluationAutomatique"


    // $ANTLR start "entryRuleEchelle"
    // InternalGrilleTxt.g:653:1: entryRuleEchelle returns [EObject current=null] : iv_ruleEchelle= ruleEchelle EOF ;
    public final EObject entryRuleEchelle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEchelle = null;


        try {
            // InternalGrilleTxt.g:653:48: (iv_ruleEchelle= ruleEchelle EOF )
            // InternalGrilleTxt.g:654:2: iv_ruleEchelle= ruleEchelle EOF
            {
             newCompositeNode(grammarAccess.getEchelleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEchelle=ruleEchelle();

            state._fsp--;

             current =iv_ruleEchelle; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEchelle"


    // $ANTLR start "ruleEchelle"
    // InternalGrilleTxt.g:660:1: ruleEchelle returns [EObject current=null] : (this_EchelleBooleenne_0= ruleEchelleBooleenne | this_EchelleEnumeree_1= ruleEchelleEnumeree | this_EchelleIntervalle_2= ruleEchelleIntervalle ) ;
    public final EObject ruleEchelle() throws RecognitionException {
        EObject current = null;

        EObject this_EchelleBooleenne_0 = null;

        EObject this_EchelleEnumeree_1 = null;

        EObject this_EchelleIntervalle_2 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:666:2: ( (this_EchelleBooleenne_0= ruleEchelleBooleenne | this_EchelleEnumeree_1= ruleEchelleEnumeree | this_EchelleIntervalle_2= ruleEchelleIntervalle ) )
            // InternalGrilleTxt.g:667:2: (this_EchelleBooleenne_0= ruleEchelleBooleenne | this_EchelleEnumeree_1= ruleEchelleEnumeree | this_EchelleIntervalle_2= ruleEchelleIntervalle )
            {
            // InternalGrilleTxt.g:667:2: (this_EchelleBooleenne_0= ruleEchelleBooleenne | this_EchelleEnumeree_1= ruleEchelleEnumeree | this_EchelleIntervalle_2= ruleEchelleIntervalle )
            int alt11=3;
            switch ( input.LA(1) ) {
            case 28:
                {
                alt11=1;
                }
                break;
            case 32:
                {
                alt11=2;
                }
                break;
            case 34:
                {
                alt11=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }

            switch (alt11) {
                case 1 :
                    // InternalGrilleTxt.g:668:3: this_EchelleBooleenne_0= ruleEchelleBooleenne
                    {

                    			newCompositeNode(grammarAccess.getEchelleAccess().getEchelleBooleenneParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_EchelleBooleenne_0=ruleEchelleBooleenne();

                    state._fsp--;


                    			current = this_EchelleBooleenne_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalGrilleTxt.g:677:3: this_EchelleEnumeree_1= ruleEchelleEnumeree
                    {

                    			newCompositeNode(grammarAccess.getEchelleAccess().getEchelleEnumereeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_EchelleEnumeree_1=ruleEchelleEnumeree();

                    state._fsp--;


                    			current = this_EchelleEnumeree_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalGrilleTxt.g:686:3: this_EchelleIntervalle_2= ruleEchelleIntervalle
                    {

                    			newCompositeNode(grammarAccess.getEchelleAccess().getEchelleIntervalleParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_EchelleIntervalle_2=ruleEchelleIntervalle();

                    state._fsp--;


                    			current = this_EchelleIntervalle_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEchelle"


    // $ANTLR start "entryRuleEchelleBooleenne"
    // InternalGrilleTxt.g:698:1: entryRuleEchelleBooleenne returns [EObject current=null] : iv_ruleEchelleBooleenne= ruleEchelleBooleenne EOF ;
    public final EObject entryRuleEchelleBooleenne() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEchelleBooleenne = null;


        try {
            // InternalGrilleTxt.g:698:57: (iv_ruleEchelleBooleenne= ruleEchelleBooleenne EOF )
            // InternalGrilleTxt.g:699:2: iv_ruleEchelleBooleenne= ruleEchelleBooleenne EOF
            {
             newCompositeNode(grammarAccess.getEchelleBooleenneRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEchelleBooleenne=ruleEchelleBooleenne();

            state._fsp--;

             current =iv_ruleEchelleBooleenne; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEchelleBooleenne"


    // $ANTLR start "ruleEchelleBooleenne"
    // InternalGrilleTxt.g:705:1: ruleEchelleBooleenne returns [EObject current=null] : (otherlv_0= 'booleenne' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )? (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )? ( (lv_naAutorise_6_0= 'naAutorise' ) )? ) ;
    public final EObject ruleEchelleBooleenne() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_naAutorise_6_0=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_vrai_3_0 = null;

        AntlrDatatypeRuleToken lv_faux_5_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:711:2: ( (otherlv_0= 'booleenne' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )? (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )? ( (lv_naAutorise_6_0= 'naAutorise' ) )? ) )
            // InternalGrilleTxt.g:712:2: (otherlv_0= 'booleenne' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )? (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )? ( (lv_naAutorise_6_0= 'naAutorise' ) )? )
            {
            // InternalGrilleTxt.g:712:2: (otherlv_0= 'booleenne' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )? (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )? ( (lv_naAutorise_6_0= 'naAutorise' ) )? )
            // InternalGrilleTxt.g:713:3: otherlv_0= 'booleenne' ( (lv_nom_1_0= ruleEString ) ) (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )? (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )? ( (lv_naAutorise_6_0= 'naAutorise' ) )?
            {
            otherlv_0=(Token)match(input,28,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEchelleBooleenneAccess().getBooleenneKeyword_0());
            		
            // InternalGrilleTxt.g:717:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:718:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:718:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:719:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getEchelleBooleenneAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_26);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleBooleenneRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGrilleTxt.g:736:3: (otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) ) )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==29) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalGrilleTxt.g:737:4: otherlv_2= 'vrai' ( (lv_vrai_3_0= ruleNombre ) )
                    {
                    otherlv_2=(Token)match(input,29,FOLLOW_5); 

                    				newLeafNode(otherlv_2, grammarAccess.getEchelleBooleenneAccess().getVraiKeyword_2_0());
                    			
                    // InternalGrilleTxt.g:741:4: ( (lv_vrai_3_0= ruleNombre ) )
                    // InternalGrilleTxt.g:742:5: (lv_vrai_3_0= ruleNombre )
                    {
                    // InternalGrilleTxt.g:742:5: (lv_vrai_3_0= ruleNombre )
                    // InternalGrilleTxt.g:743:6: lv_vrai_3_0= ruleNombre
                    {

                    						newCompositeNode(grammarAccess.getEchelleBooleenneAccess().getVraiNombreParserRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_27);
                    lv_vrai_3_0=ruleNombre();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEchelleBooleenneRule());
                    						}
                    						set(
                    							current,
                    							"vrai",
                    							lv_vrai_3_0,
                    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalGrilleTxt.g:761:3: (otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==30) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalGrilleTxt.g:762:4: otherlv_4= 'faux' ( (lv_faux_5_0= ruleNombre ) )
                    {
                    otherlv_4=(Token)match(input,30,FOLLOW_5); 

                    				newLeafNode(otherlv_4, grammarAccess.getEchelleBooleenneAccess().getFauxKeyword_3_0());
                    			
                    // InternalGrilleTxt.g:766:4: ( (lv_faux_5_0= ruleNombre ) )
                    // InternalGrilleTxt.g:767:5: (lv_faux_5_0= ruleNombre )
                    {
                    // InternalGrilleTxt.g:767:5: (lv_faux_5_0= ruleNombre )
                    // InternalGrilleTxt.g:768:6: lv_faux_5_0= ruleNombre
                    {

                    						newCompositeNode(grammarAccess.getEchelleBooleenneAccess().getFauxNombreParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_28);
                    lv_faux_5_0=ruleNombre();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEchelleBooleenneRule());
                    						}
                    						set(
                    							current,
                    							"faux",
                    							lv_faux_5_0,
                    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalGrilleTxt.g:786:3: ( (lv_naAutorise_6_0= 'naAutorise' ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==31) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalGrilleTxt.g:787:4: (lv_naAutorise_6_0= 'naAutorise' )
                    {
                    // InternalGrilleTxt.g:787:4: (lv_naAutorise_6_0= 'naAutorise' )
                    // InternalGrilleTxt.g:788:5: lv_naAutorise_6_0= 'naAutorise'
                    {
                    lv_naAutorise_6_0=(Token)match(input,31,FOLLOW_2); 

                    					newLeafNode(lv_naAutorise_6_0, grammarAccess.getEchelleBooleenneAccess().getNaAutoriseNaAutoriseKeyword_4_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getEchelleBooleenneRule());
                    					}
                    					setWithLastConsumed(current, "naAutorise", lv_naAutorise_6_0 != null, "naAutorise");
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEchelleBooleenne"


    // $ANTLR start "entryRuleEchelleEnumeree"
    // InternalGrilleTxt.g:804:1: entryRuleEchelleEnumeree returns [EObject current=null] : iv_ruleEchelleEnumeree= ruleEchelleEnumeree EOF ;
    public final EObject entryRuleEchelleEnumeree() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEchelleEnumeree = null;


        try {
            // InternalGrilleTxt.g:804:56: (iv_ruleEchelleEnumeree= ruleEchelleEnumeree EOF )
            // InternalGrilleTxt.g:805:2: iv_ruleEchelleEnumeree= ruleEchelleEnumeree EOF
            {
             newCompositeNode(grammarAccess.getEchelleEnumereeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEchelleEnumeree=ruleEchelleEnumeree();

            state._fsp--;

             current =iv_ruleEchelleEnumeree; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEchelleEnumeree"


    // $ANTLR start "ruleEchelleEnumeree"
    // InternalGrilleTxt.g:811:1: ruleEchelleEnumeree returns [EObject current=null] : (otherlv_0= 'enumeree' ( (lv_nom_1_0= ruleEString ) ) ( (lv_naAutorise_2_0= 'naAutorise' ) )? otherlv_3= '{' ( (lv_niveaux_4_0= ruleNiveau ) ) (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+ otherlv_7= '}' ) ;
    public final EObject ruleEchelleEnumeree() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_naAutorise_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        EObject lv_niveaux_4_0 = null;

        EObject lv_niveaux_6_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:817:2: ( (otherlv_0= 'enumeree' ( (lv_nom_1_0= ruleEString ) ) ( (lv_naAutorise_2_0= 'naAutorise' ) )? otherlv_3= '{' ( (lv_niveaux_4_0= ruleNiveau ) ) (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+ otherlv_7= '}' ) )
            // InternalGrilleTxt.g:818:2: (otherlv_0= 'enumeree' ( (lv_nom_1_0= ruleEString ) ) ( (lv_naAutorise_2_0= 'naAutorise' ) )? otherlv_3= '{' ( (lv_niveaux_4_0= ruleNiveau ) ) (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+ otherlv_7= '}' )
            {
            // InternalGrilleTxt.g:818:2: (otherlv_0= 'enumeree' ( (lv_nom_1_0= ruleEString ) ) ( (lv_naAutorise_2_0= 'naAutorise' ) )? otherlv_3= '{' ( (lv_niveaux_4_0= ruleNiveau ) ) (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+ otherlv_7= '}' )
            // InternalGrilleTxt.g:819:3: otherlv_0= 'enumeree' ( (lv_nom_1_0= ruleEString ) ) ( (lv_naAutorise_2_0= 'naAutorise' ) )? otherlv_3= '{' ( (lv_niveaux_4_0= ruleNiveau ) ) (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+ otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,32,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEchelleEnumereeAccess().getEnumereeKeyword_0());
            		
            // InternalGrilleTxt.g:823:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:824:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:824:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:825:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getEchelleEnumereeAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_29);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleEnumereeRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGrilleTxt.g:842:3: ( (lv_naAutorise_2_0= 'naAutorise' ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==31) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalGrilleTxt.g:843:4: (lv_naAutorise_2_0= 'naAutorise' )
                    {
                    // InternalGrilleTxt.g:843:4: (lv_naAutorise_2_0= 'naAutorise' )
                    // InternalGrilleTxt.g:844:5: lv_naAutorise_2_0= 'naAutorise'
                    {
                    lv_naAutorise_2_0=(Token)match(input,31,FOLLOW_9); 

                    					newLeafNode(lv_naAutorise_2_0, grammarAccess.getEchelleEnumereeAccess().getNaAutoriseNaAutoriseKeyword_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getEchelleEnumereeRule());
                    					}
                    					setWithLastConsumed(current, "naAutorise", lv_naAutorise_2_0 != null, "naAutorise");
                    				

                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getEchelleEnumereeAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalGrilleTxt.g:860:3: ( (lv_niveaux_4_0= ruleNiveau ) )
            // InternalGrilleTxt.g:861:4: (lv_niveaux_4_0= ruleNiveau )
            {
            // InternalGrilleTxt.g:861:4: (lv_niveaux_4_0= ruleNiveau )
            // InternalGrilleTxt.g:862:5: lv_niveaux_4_0= ruleNiveau
            {

            					newCompositeNode(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_30);
            lv_niveaux_4_0=ruleNiveau();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleEnumereeRule());
            					}
            					add(
            						current,
            						"niveaux",
            						lv_niveaux_4_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Niveau");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGrilleTxt.g:879:3: (otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) ) )+
            int cnt16=0;
            loop16:
            do {
                int alt16=2;
                int LA16_0 = input.LA(1);

                if ( (LA16_0==33) ) {
                    alt16=1;
                }


                switch (alt16) {
            	case 1 :
            	    // InternalGrilleTxt.g:880:4: otherlv_5= ',' ( (lv_niveaux_6_0= ruleNiveau ) )
            	    {
            	    otherlv_5=(Token)match(input,33,FOLLOW_7); 

            	    				newLeafNode(otherlv_5, grammarAccess.getEchelleEnumereeAccess().getCommaKeyword_5_0());
            	    			
            	    // InternalGrilleTxt.g:884:4: ( (lv_niveaux_6_0= ruleNiveau ) )
            	    // InternalGrilleTxt.g:885:5: (lv_niveaux_6_0= ruleNiveau )
            	    {
            	    // InternalGrilleTxt.g:885:5: (lv_niveaux_6_0= ruleNiveau )
            	    // InternalGrilleTxt.g:886:6: lv_niveaux_6_0= ruleNiveau
            	    {

            	    						newCompositeNode(grammarAccess.getEchelleEnumereeAccess().getNiveauxNiveauParserRuleCall_5_1_0());
            	    					
            	    pushFollow(FOLLOW_31);
            	    lv_niveaux_6_0=ruleNiveau();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getEchelleEnumereeRule());
            	    						}
            	    						add(
            	    							current,
            	    							"niveaux",
            	    							lv_niveaux_6_0,
            	    							"fr.n7.evaluation.grille.xtext.GrilleTxt.Niveau");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt16 >= 1 ) break loop16;
                        EarlyExitException eee =
                            new EarlyExitException(16, input);
                        throw eee;
                }
                cnt16++;
            } while (true);

            otherlv_7=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getEchelleEnumereeAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEchelleEnumeree"


    // $ANTLR start "entryRuleEchelleIntervalle"
    // InternalGrilleTxt.g:912:1: entryRuleEchelleIntervalle returns [EObject current=null] : iv_ruleEchelleIntervalle= ruleEchelleIntervalle EOF ;
    public final EObject entryRuleEchelleIntervalle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEchelleIntervalle = null;


        try {
            // InternalGrilleTxt.g:912:58: (iv_ruleEchelleIntervalle= ruleEchelleIntervalle EOF )
            // InternalGrilleTxt.g:913:2: iv_ruleEchelleIntervalle= ruleEchelleIntervalle EOF
            {
             newCompositeNode(grammarAccess.getEchelleIntervalleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEchelleIntervalle=ruleEchelleIntervalle();

            state._fsp--;

             current =iv_ruleEchelleIntervalle; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEchelleIntervalle"


    // $ANTLR start "ruleEchelleIntervalle"
    // InternalGrilleTxt.g:919:1: ruleEchelleIntervalle returns [EObject current=null] : (otherlv_0= 'intervalle' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'min' ( (lv_min_3_0= ruleNombre ) ) otherlv_4= 'max' ( (lv_max_5_0= ruleNombre ) ) ( (lv_naAutorise_6_0= 'naAutorise' ) )? ) ;
    public final EObject ruleEchelleIntervalle() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_naAutorise_6_0=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_min_3_0 = null;

        AntlrDatatypeRuleToken lv_max_5_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:925:2: ( (otherlv_0= 'intervalle' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'min' ( (lv_min_3_0= ruleNombre ) ) otherlv_4= 'max' ( (lv_max_5_0= ruleNombre ) ) ( (lv_naAutorise_6_0= 'naAutorise' ) )? ) )
            // InternalGrilleTxt.g:926:2: (otherlv_0= 'intervalle' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'min' ( (lv_min_3_0= ruleNombre ) ) otherlv_4= 'max' ( (lv_max_5_0= ruleNombre ) ) ( (lv_naAutorise_6_0= 'naAutorise' ) )? )
            {
            // InternalGrilleTxt.g:926:2: (otherlv_0= 'intervalle' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'min' ( (lv_min_3_0= ruleNombre ) ) otherlv_4= 'max' ( (lv_max_5_0= ruleNombre ) ) ( (lv_naAutorise_6_0= 'naAutorise' ) )? )
            // InternalGrilleTxt.g:927:3: otherlv_0= 'intervalle' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'min' ( (lv_min_3_0= ruleNombre ) ) otherlv_4= 'max' ( (lv_max_5_0= ruleNombre ) ) ( (lv_naAutorise_6_0= 'naAutorise' ) )?
            {
            otherlv_0=(Token)match(input,34,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEchelleIntervalleAccess().getIntervalleKeyword_0());
            		
            // InternalGrilleTxt.g:931:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalGrilleTxt.g:932:4: (lv_nom_1_0= ruleEString )
            {
            // InternalGrilleTxt.g:932:4: (lv_nom_1_0= ruleEString )
            // InternalGrilleTxt.g:933:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getEchelleIntervalleAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_32);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleIntervalleRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,35,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getEchelleIntervalleAccess().getMinKeyword_2());
            		
            // InternalGrilleTxt.g:954:3: ( (lv_min_3_0= ruleNombre ) )
            // InternalGrilleTxt.g:955:4: (lv_min_3_0= ruleNombre )
            {
            // InternalGrilleTxt.g:955:4: (lv_min_3_0= ruleNombre )
            // InternalGrilleTxt.g:956:5: lv_min_3_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getEchelleIntervalleAccess().getMinNombreParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_33);
            lv_min_3_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleIntervalleRule());
            					}
            					set(
            						current,
            						"min",
            						lv_min_3_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,36,FOLLOW_5); 

            			newLeafNode(otherlv_4, grammarAccess.getEchelleIntervalleAccess().getMaxKeyword_4());
            		
            // InternalGrilleTxt.g:977:3: ( (lv_max_5_0= ruleNombre ) )
            // InternalGrilleTxt.g:978:4: (lv_max_5_0= ruleNombre )
            {
            // InternalGrilleTxt.g:978:4: (lv_max_5_0= ruleNombre )
            // InternalGrilleTxt.g:979:5: lv_max_5_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getEchelleIntervalleAccess().getMaxNombreParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_28);
            lv_max_5_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEchelleIntervalleRule());
            					}
            					set(
            						current,
            						"max",
            						lv_max_5_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGrilleTxt.g:996:3: ( (lv_naAutorise_6_0= 'naAutorise' ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==31) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalGrilleTxt.g:997:4: (lv_naAutorise_6_0= 'naAutorise' )
                    {
                    // InternalGrilleTxt.g:997:4: (lv_naAutorise_6_0= 'naAutorise' )
                    // InternalGrilleTxt.g:998:5: lv_naAutorise_6_0= 'naAutorise'
                    {
                    lv_naAutorise_6_0=(Token)match(input,31,FOLLOW_2); 

                    					newLeafNode(lv_naAutorise_6_0, grammarAccess.getEchelleIntervalleAccess().getNaAutoriseNaAutoriseKeyword_6_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getEchelleIntervalleRule());
                    					}
                    					setWithLastConsumed(current, "naAutorise", lv_naAutorise_6_0 != null, "naAutorise");
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEchelleIntervalle"


    // $ANTLR start "entryRuleNiveau"
    // InternalGrilleTxt.g:1014:1: entryRuleNiveau returns [EObject current=null] : iv_ruleNiveau= ruleNiveau EOF ;
    public final EObject entryRuleNiveau() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNiveau = null;


        try {
            // InternalGrilleTxt.g:1014:47: (iv_ruleNiveau= ruleNiveau EOF )
            // InternalGrilleTxt.g:1015:2: iv_ruleNiveau= ruleNiveau EOF
            {
             newCompositeNode(grammarAccess.getNiveauRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNiveau=ruleNiveau();

            state._fsp--;

             current =iv_ruleNiveau; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNiveau"


    // $ANTLR start "ruleNiveau"
    // InternalGrilleTxt.g:1021:1: ruleNiveau returns [EObject current=null] : ( ( (lv_label_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= ruleNombre ) ) ) ;
    public final EObject ruleNiveau() throws RecognitionException {
        EObject current = null;

        Token lv_label_0_0=null;
        Token otherlv_1=null;
        AntlrDatatypeRuleToken lv_valeur_2_0 = null;



        	enterRule();

        try {
            // InternalGrilleTxt.g:1027:2: ( ( ( (lv_label_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= ruleNombre ) ) ) )
            // InternalGrilleTxt.g:1028:2: ( ( (lv_label_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= ruleNombre ) ) )
            {
            // InternalGrilleTxt.g:1028:2: ( ( (lv_label_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= ruleNombre ) ) )
            // InternalGrilleTxt.g:1029:3: ( (lv_label_0_0= RULE_STRING ) ) otherlv_1= '=' ( (lv_valeur_2_0= ruleNombre ) )
            {
            // InternalGrilleTxt.g:1029:3: ( (lv_label_0_0= RULE_STRING ) )
            // InternalGrilleTxt.g:1030:4: (lv_label_0_0= RULE_STRING )
            {
            // InternalGrilleTxt.g:1030:4: (lv_label_0_0= RULE_STRING )
            // InternalGrilleTxt.g:1031:5: lv_label_0_0= RULE_STRING
            {
            lv_label_0_0=(Token)match(input,RULE_STRING,FOLLOW_16); 

            					newLeafNode(lv_label_0_0, grammarAccess.getNiveauAccess().getLabelSTRINGTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNiveauRule());
            					}
            					setWithLastConsumed(
            						current,
            						"label",
            						lv_label_0_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_1=(Token)match(input,19,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getNiveauAccess().getEqualsSignKeyword_1());
            		
            // InternalGrilleTxt.g:1051:3: ( (lv_valeur_2_0= ruleNombre ) )
            // InternalGrilleTxt.g:1052:4: (lv_valeur_2_0= ruleNombre )
            {
            // InternalGrilleTxt.g:1052:4: (lv_valeur_2_0= ruleNombre )
            // InternalGrilleTxt.g:1053:5: lv_valeur_2_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getNiveauAccess().getValeurNombreParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_valeur_2_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNiveauRule());
            					}
            					set(
            						current,
            						"valeur",
            						lv_valeur_2_0,
            						"fr.n7.evaluation.grille.xtext.GrilleTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNiveau"


    // $ANTLR start "entryRuleEString"
    // InternalGrilleTxt.g:1074:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalGrilleTxt.g:1074:47: (iv_ruleEString= ruleEString EOF )
            // InternalGrilleTxt.g:1075:2: iv_ruleEString= ruleEString EOF
            {
             newCompositeNode(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;

             current =iv_ruleEString.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalGrilleTxt.g:1081:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalGrilleTxt.g:1087:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalGrilleTxt.g:1088:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalGrilleTxt.g:1088:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==RULE_STRING) ) {
                alt18=1;
            }
            else if ( (LA18_0==RULE_ID) ) {
                alt18=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }
            switch (alt18) {
                case 1 :
                    // InternalGrilleTxt.g:1089:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalGrilleTxt.g:1097:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleNombre"
    // InternalGrilleTxt.g:1108:1: entryRuleNombre returns [String current=null] : iv_ruleNombre= ruleNombre EOF ;
    public final String entryRuleNombre() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleNombre = null;


        try {
            // InternalGrilleTxt.g:1108:46: (iv_ruleNombre= ruleNombre EOF )
            // InternalGrilleTxt.g:1109:2: iv_ruleNombre= ruleNombre EOF
            {
             newCompositeNode(grammarAccess.getNombreRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNombre=ruleNombre();

            state._fsp--;

             current =iv_ruleNombre.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNombre"


    // $ANTLR start "ruleNombre"
    // InternalGrilleTxt.g:1115:1: ruleNombre returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleNombre() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalGrilleTxt.g:1121:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalGrilleTxt.g:1122:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalGrilleTxt.g:1122:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalGrilleTxt.g:1123:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalGrilleTxt.g:1123:3: (kw= '-' )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==37) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalGrilleTxt.g:1124:4: kw= '-'
                    {
                    kw=(Token)match(input,37,FOLLOW_34); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getNombreAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_35); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getNombreAccess().getINTTerminalRuleCall_1());
            		
            // InternalGrilleTxt.g:1137:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==38) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalGrilleTxt.g:1138:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,38,FOLLOW_34); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getNombreAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getNombreAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNombre"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000002000000040L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000064000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010010L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000060000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000510010000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000110000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000208000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000514000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000510000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000001000002L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x00000000E0000002L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x00000000C0000002L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000080000002L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000080008000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000200010000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000004000000002L});

}