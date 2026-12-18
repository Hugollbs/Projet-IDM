package fr.n7.evaluation.vue.xtext.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import fr.n7.evaluation.vue.xtext.services.VueTxtGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalVueTxtParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'vue'", "'releve'", "'requetes'", "'{'", "'}'", "'miseEnEvidence'", "'graphiques'", "'exports'", "'seuil'", "'ecartMoyenne'", "'multiple'", "'groupe'", "'absence'", "'composee'", "'('", "','", "')'", "'colorer'", "'en'", "'histogramme'", "'source'", "'fichier'", "'filtre'", "'largeur'", "'decoupage'", "'secteurs'", "'seuilReussite'", "'export'", "'separateur'", "'enTete'", "'colonnes'", "'colonne'", "'type'", "'valeur'", "'normaliser'", "'true'", "'false'", "'-'", "'.'", "'initiale'", "'finale'", "'<'", "'<='", "'='", "'>='", "'>'", "'et'", "'ou'", "'rouge'", "'orange'", "'jaune'", "'vert'", "'bleu'", "'gris'", "'constante'", "'nom'", "'prenom'", "'metaDonnee'", "'note'", "'commentaire'", "'aucune'", "'justifiee'", "'injustifiee'"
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

        public InternalVueTxtParser(TokenStream input, VueTxtGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Vue";
       	}

       	@Override
       	protected VueTxtGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleVue"
    // InternalVueTxt.g:65:1: entryRuleVue returns [EObject current=null] : iv_ruleVue= ruleVue EOF ;
    public final EObject entryRuleVue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVue = null;


        try {
            // InternalVueTxt.g:65:44: (iv_ruleVue= ruleVue EOF )
            // InternalVueTxt.g:66:2: iv_ruleVue= ruleVue EOF
            {
             newCompositeNode(grammarAccess.getVueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVue=ruleVue();

            state._fsp--;

             current =iv_ruleVue; 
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
    // $ANTLR end "entryRuleVue"


    // $ANTLR start "ruleVue"
    // InternalVueTxt.g:72:1: ruleVue returns [EObject current=null] : (otherlv_0= 'vue' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'releve' ( (otherlv_3= RULE_STRING ) ) (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )? (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )? (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )? (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )? ) ;
    public final EObject ruleVue() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_17=null;
        Token otherlv_19=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        EObject lv_requetes_6_0 = null;

        EObject lv_miseEnEvidence_10_0 = null;

        EObject lv_graphiques_14_0 = null;

        EObject lv_formatsExport_18_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:78:2: ( (otherlv_0= 'vue' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'releve' ( (otherlv_3= RULE_STRING ) ) (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )? (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )? (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )? (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )? ) )
            // InternalVueTxt.g:79:2: (otherlv_0= 'vue' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'releve' ( (otherlv_3= RULE_STRING ) ) (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )? (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )? (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )? (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )? )
            {
            // InternalVueTxt.g:79:2: (otherlv_0= 'vue' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'releve' ( (otherlv_3= RULE_STRING ) ) (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )? (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )? (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )? (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )? )
            // InternalVueTxt.g:80:3: otherlv_0= 'vue' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'releve' ( (otherlv_3= RULE_STRING ) ) (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )? (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )? (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )? (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )?
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getVueAccess().getVueKeyword_0());
            		
            // InternalVueTxt.g:84:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalVueTxt.g:85:4: (lv_nom_1_0= ruleEString )
            {
            // InternalVueTxt.g:85:4: (lv_nom_1_0= ruleEString )
            // InternalVueTxt.g:86:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getVueAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_4);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getVueRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getVueAccess().getReleveKeyword_2());
            		
            // InternalVueTxt.g:107:3: ( (otherlv_3= RULE_STRING ) )
            // InternalVueTxt.g:108:4: (otherlv_3= RULE_STRING )
            {
            // InternalVueTxt.g:108:4: (otherlv_3= RULE_STRING )
            // InternalVueTxt.g:109:5: otherlv_3= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getVueRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_STRING,FOLLOW_6); 

            					newLeafNode(otherlv_3, grammarAccess.getVueAccess().getReleveReleveCrossReference_3_0());
            				

            }


            }

            // InternalVueTxt.g:120:3: (otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}' )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==13) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalVueTxt.g:121:4: otherlv_4= 'requetes' otherlv_5= '{' ( (lv_requetes_6_0= ruleRequete ) )* otherlv_7= '}'
                    {
                    otherlv_4=(Token)match(input,13,FOLLOW_7); 

                    				newLeafNode(otherlv_4, grammarAccess.getVueAccess().getRequetesKeyword_4_0());
                    			
                    otherlv_5=(Token)match(input,14,FOLLOW_8); 

                    				newLeafNode(otherlv_5, grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_4_1());
                    			
                    // InternalVueTxt.g:129:4: ( (lv_requetes_6_0= ruleRequete ) )*
                    loop1:
                    do {
                        int alt1=2;
                        int LA1_0 = input.LA(1);

                        if ( ((LA1_0>=19 && LA1_0<=20)||(LA1_0>=22 && LA1_0<=24)) ) {
                            alt1=1;
                        }


                        switch (alt1) {
                    	case 1 :
                    	    // InternalVueTxt.g:130:5: (lv_requetes_6_0= ruleRequete )
                    	    {
                    	    // InternalVueTxt.g:130:5: (lv_requetes_6_0= ruleRequete )
                    	    // InternalVueTxt.g:131:6: lv_requetes_6_0= ruleRequete
                    	    {

                    	    						newCompositeNode(grammarAccess.getVueAccess().getRequetesRequeteParserRuleCall_4_2_0());
                    	    					
                    	    pushFollow(FOLLOW_8);
                    	    lv_requetes_6_0=ruleRequete();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getVueRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"requetes",
                    	    							lv_requetes_6_0,
                    	    							"fr.n7.evaluation.vue.xtext.VueTxt.Requete");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop1;
                        }
                    } while (true);

                    otherlv_7=(Token)match(input,15,FOLLOW_9); 

                    				newLeafNode(otherlv_7, grammarAccess.getVueAccess().getRightCurlyBracketKeyword_4_3());
                    			

                    }
                    break;

            }

            // InternalVueTxt.g:153:3: (otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}' )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==16) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalVueTxt.g:154:4: otherlv_8= 'miseEnEvidence' otherlv_9= '{' ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )* otherlv_11= '}'
                    {
                    otherlv_8=(Token)match(input,16,FOLLOW_7); 

                    				newLeafNode(otherlv_8, grammarAccess.getVueAccess().getMiseEnEvidenceKeyword_5_0());
                    			
                    otherlv_9=(Token)match(input,14,FOLLOW_10); 

                    				newLeafNode(otherlv_9, grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_5_1());
                    			
                    // InternalVueTxt.g:162:4: ( (lv_miseEnEvidence_10_0= ruleMiseEnEvidence ) )*
                    loop3:
                    do {
                        int alt3=2;
                        int LA3_0 = input.LA(1);

                        if ( (LA3_0==28) ) {
                            alt3=1;
                        }


                        switch (alt3) {
                    	case 1 :
                    	    // InternalVueTxt.g:163:5: (lv_miseEnEvidence_10_0= ruleMiseEnEvidence )
                    	    {
                    	    // InternalVueTxt.g:163:5: (lv_miseEnEvidence_10_0= ruleMiseEnEvidence )
                    	    // InternalVueTxt.g:164:6: lv_miseEnEvidence_10_0= ruleMiseEnEvidence
                    	    {

                    	    						newCompositeNode(grammarAccess.getVueAccess().getMiseEnEvidenceMiseEnEvidenceParserRuleCall_5_2_0());
                    	    					
                    	    pushFollow(FOLLOW_10);
                    	    lv_miseEnEvidence_10_0=ruleMiseEnEvidence();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getVueRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"miseEnEvidence",
                    	    							lv_miseEnEvidence_10_0,
                    	    							"fr.n7.evaluation.vue.xtext.VueTxt.MiseEnEvidence");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop3;
                        }
                    } while (true);

                    otherlv_11=(Token)match(input,15,FOLLOW_11); 

                    				newLeafNode(otherlv_11, grammarAccess.getVueAccess().getRightCurlyBracketKeyword_5_3());
                    			

                    }
                    break;

            }

            // InternalVueTxt.g:186:3: (otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}' )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==17) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalVueTxt.g:187:4: otherlv_12= 'graphiques' otherlv_13= '{' ( (lv_graphiques_14_0= ruleGraphique ) )* otherlv_15= '}'
                    {
                    otherlv_12=(Token)match(input,17,FOLLOW_7); 

                    				newLeafNode(otherlv_12, grammarAccess.getVueAccess().getGraphiquesKeyword_6_0());
                    			
                    otherlv_13=(Token)match(input,14,FOLLOW_12); 

                    				newLeafNode(otherlv_13, grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_6_1());
                    			
                    // InternalVueTxt.g:195:4: ( (lv_graphiques_14_0= ruleGraphique ) )*
                    loop5:
                    do {
                        int alt5=2;
                        int LA5_0 = input.LA(1);

                        if ( (LA5_0==30||LA5_0==36) ) {
                            alt5=1;
                        }


                        switch (alt5) {
                    	case 1 :
                    	    // InternalVueTxt.g:196:5: (lv_graphiques_14_0= ruleGraphique )
                    	    {
                    	    // InternalVueTxt.g:196:5: (lv_graphiques_14_0= ruleGraphique )
                    	    // InternalVueTxt.g:197:6: lv_graphiques_14_0= ruleGraphique
                    	    {

                    	    						newCompositeNode(grammarAccess.getVueAccess().getGraphiquesGraphiqueParserRuleCall_6_2_0());
                    	    					
                    	    pushFollow(FOLLOW_12);
                    	    lv_graphiques_14_0=ruleGraphique();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getVueRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"graphiques",
                    	    							lv_graphiques_14_0,
                    	    							"fr.n7.evaluation.vue.xtext.VueTxt.Graphique");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop5;
                        }
                    } while (true);

                    otherlv_15=(Token)match(input,15,FOLLOW_13); 

                    				newLeafNode(otherlv_15, grammarAccess.getVueAccess().getRightCurlyBracketKeyword_6_3());
                    			

                    }
                    break;

            }

            // InternalVueTxt.g:219:3: (otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}' )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==18) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalVueTxt.g:220:4: otherlv_16= 'exports' otherlv_17= '{' ( (lv_formatsExport_18_0= ruleFormatExport ) )* otherlv_19= '}'
                    {
                    otherlv_16=(Token)match(input,18,FOLLOW_7); 

                    				newLeafNode(otherlv_16, grammarAccess.getVueAccess().getExportsKeyword_7_0());
                    			
                    otherlv_17=(Token)match(input,14,FOLLOW_14); 

                    				newLeafNode(otherlv_17, grammarAccess.getVueAccess().getLeftCurlyBracketKeyword_7_1());
                    			
                    // InternalVueTxt.g:228:4: ( (lv_formatsExport_18_0= ruleFormatExport ) )*
                    loop7:
                    do {
                        int alt7=2;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0==38) ) {
                            alt7=1;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalVueTxt.g:229:5: (lv_formatsExport_18_0= ruleFormatExport )
                    	    {
                    	    // InternalVueTxt.g:229:5: (lv_formatsExport_18_0= ruleFormatExport )
                    	    // InternalVueTxt.g:230:6: lv_formatsExport_18_0= ruleFormatExport
                    	    {

                    	    						newCompositeNode(grammarAccess.getVueAccess().getFormatsExportFormatExportParserRuleCall_7_2_0());
                    	    					
                    	    pushFollow(FOLLOW_14);
                    	    lv_formatsExport_18_0=ruleFormatExport();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getVueRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"formatsExport",
                    	    							lv_formatsExport_18_0,
                    	    							"fr.n7.evaluation.vue.xtext.VueTxt.FormatExport");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);

                    otherlv_19=(Token)match(input,15,FOLLOW_2); 

                    				newLeafNode(otherlv_19, grammarAccess.getVueAccess().getRightCurlyBracketKeyword_7_3());
                    			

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
    // $ANTLR end "ruleVue"


    // $ANTLR start "entryRuleRequete"
    // InternalVueTxt.g:256:1: entryRuleRequete returns [EObject current=null] : iv_ruleRequete= ruleRequete EOF ;
    public final EObject entryRuleRequete() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequete = null;


        try {
            // InternalVueTxt.g:256:48: (iv_ruleRequete= ruleRequete EOF )
            // InternalVueTxt.g:257:2: iv_ruleRequete= ruleRequete EOF
            {
             newCompositeNode(grammarAccess.getRequeteRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequete=ruleRequete();

            state._fsp--;

             current =iv_ruleRequete; 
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
    // $ANTLR end "entryRuleRequete"


    // $ANTLR start "ruleRequete"
    // InternalVueTxt.g:263:1: ruleRequete returns [EObject current=null] : (this_RequeteSeuil_0= ruleRequeteSeuil | this_RequeteEcartMoyenne_1= ruleRequeteEcartMoyenne | this_RequeteGroupe_2= ruleRequeteGroupe | this_RequeteAbsence_3= ruleRequeteAbsence | this_RequeteComposee_4= ruleRequeteComposee ) ;
    public final EObject ruleRequete() throws RecognitionException {
        EObject current = null;

        EObject this_RequeteSeuil_0 = null;

        EObject this_RequeteEcartMoyenne_1 = null;

        EObject this_RequeteGroupe_2 = null;

        EObject this_RequeteAbsence_3 = null;

        EObject this_RequeteComposee_4 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:269:2: ( (this_RequeteSeuil_0= ruleRequeteSeuil | this_RequeteEcartMoyenne_1= ruleRequeteEcartMoyenne | this_RequeteGroupe_2= ruleRequeteGroupe | this_RequeteAbsence_3= ruleRequeteAbsence | this_RequeteComposee_4= ruleRequeteComposee ) )
            // InternalVueTxt.g:270:2: (this_RequeteSeuil_0= ruleRequeteSeuil | this_RequeteEcartMoyenne_1= ruleRequeteEcartMoyenne | this_RequeteGroupe_2= ruleRequeteGroupe | this_RequeteAbsence_3= ruleRequeteAbsence | this_RequeteComposee_4= ruleRequeteComposee )
            {
            // InternalVueTxt.g:270:2: (this_RequeteSeuil_0= ruleRequeteSeuil | this_RequeteEcartMoyenne_1= ruleRequeteEcartMoyenne | this_RequeteGroupe_2= ruleRequeteGroupe | this_RequeteAbsence_3= ruleRequeteAbsence | this_RequeteComposee_4= ruleRequeteComposee )
            int alt9=5;
            switch ( input.LA(1) ) {
            case 19:
                {
                alt9=1;
                }
                break;
            case 20:
                {
                alt9=2;
                }
                break;
            case 22:
                {
                alt9=3;
                }
                break;
            case 23:
                {
                alt9=4;
                }
                break;
            case 24:
                {
                alt9=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalVueTxt.g:271:3: this_RequeteSeuil_0= ruleRequeteSeuil
                    {

                    			newCompositeNode(grammarAccess.getRequeteAccess().getRequeteSeuilParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_RequeteSeuil_0=ruleRequeteSeuil();

                    state._fsp--;


                    			current = this_RequeteSeuil_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:280:3: this_RequeteEcartMoyenne_1= ruleRequeteEcartMoyenne
                    {

                    			newCompositeNode(grammarAccess.getRequeteAccess().getRequeteEcartMoyenneParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_RequeteEcartMoyenne_1=ruleRequeteEcartMoyenne();

                    state._fsp--;


                    			current = this_RequeteEcartMoyenne_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:289:3: this_RequeteGroupe_2= ruleRequeteGroupe
                    {

                    			newCompositeNode(grammarAccess.getRequeteAccess().getRequeteGroupeParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_RequeteGroupe_2=ruleRequeteGroupe();

                    state._fsp--;


                    			current = this_RequeteGroupe_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:298:3: this_RequeteAbsence_3= ruleRequeteAbsence
                    {

                    			newCompositeNode(grammarAccess.getRequeteAccess().getRequeteAbsenceParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_RequeteAbsence_3=ruleRequeteAbsence();

                    state._fsp--;


                    			current = this_RequeteAbsence_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:307:3: this_RequeteComposee_4= ruleRequeteComposee
                    {

                    			newCompositeNode(grammarAccess.getRequeteAccess().getRequeteComposeeParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_RequeteComposee_4=ruleRequeteComposee();

                    state._fsp--;


                    			current = this_RequeteComposee_4;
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
    // $ANTLR end "ruleRequete"


    // $ANTLR start "entryRuleRequeteSeuil"
    // InternalVueTxt.g:319:1: entryRuleRequeteSeuil returns [EObject current=null] : iv_ruleRequeteSeuil= ruleRequeteSeuil EOF ;
    public final EObject entryRuleRequeteSeuil() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequeteSeuil = null;


        try {
            // InternalVueTxt.g:319:53: (iv_ruleRequeteSeuil= ruleRequeteSeuil EOF )
            // InternalVueTxt.g:320:2: iv_ruleRequeteSeuil= ruleRequeteSeuil EOF
            {
             newCompositeNode(grammarAccess.getRequeteSeuilRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequeteSeuil=ruleRequeteSeuil();

            state._fsp--;

             current =iv_ruleRequeteSeuil; 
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
    // $ANTLR end "entryRuleRequeteSeuil"


    // $ANTLR start "ruleRequeteSeuil"
    // InternalVueTxt.g:326:1: ruleRequeteSeuil returns [EObject current=null] : (otherlv_0= 'seuil' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) ( (lv_comparateur_3_0= ruleComparateur ) ) ( (lv_seuil_4_0= ruleNombre ) ) ) ;
    public final EObject ruleRequeteSeuil() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Enumerator lv_source_2_0 = null;

        Enumerator lv_comparateur_3_0 = null;

        AntlrDatatypeRuleToken lv_seuil_4_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:332:2: ( (otherlv_0= 'seuil' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) ( (lv_comparateur_3_0= ruleComparateur ) ) ( (lv_seuil_4_0= ruleNombre ) ) ) )
            // InternalVueTxt.g:333:2: (otherlv_0= 'seuil' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) ( (lv_comparateur_3_0= ruleComparateur ) ) ( (lv_seuil_4_0= ruleNombre ) ) )
            {
            // InternalVueTxt.g:333:2: (otherlv_0= 'seuil' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) ( (lv_comparateur_3_0= ruleComparateur ) ) ( (lv_seuil_4_0= ruleNombre ) ) )
            // InternalVueTxt.g:334:3: otherlv_0= 'seuil' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) ( (lv_comparateur_3_0= ruleComparateur ) ) ( (lv_seuil_4_0= ruleNombre ) )
            {
            otherlv_0=(Token)match(input,19,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRequeteSeuilAccess().getSeuilKeyword_0());
            		
            // InternalVueTxt.g:338:3: ( (lv_nom_1_0= RULE_ID ) )
            // InternalVueTxt.g:339:4: (lv_nom_1_0= RULE_ID )
            {
            // InternalVueTxt.g:339:4: (lv_nom_1_0= RULE_ID )
            // InternalVueTxt.g:340:5: lv_nom_1_0= RULE_ID
            {
            lv_nom_1_0=(Token)match(input,RULE_ID,FOLLOW_16); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getRequeteSeuilAccess().getNomIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteSeuilRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalVueTxt.g:356:3: ( (lv_source_2_0= ruleSourceNote ) )
            // InternalVueTxt.g:357:4: (lv_source_2_0= ruleSourceNote )
            {
            // InternalVueTxt.g:357:4: (lv_source_2_0= ruleSourceNote )
            // InternalVueTxt.g:358:5: lv_source_2_0= ruleSourceNote
            {

            					newCompositeNode(grammarAccess.getRequeteSeuilAccess().getSourceSourceNoteEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_17);
            lv_source_2_0=ruleSourceNote();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteSeuilRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_2_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.SourceNote");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:375:3: ( (lv_comparateur_3_0= ruleComparateur ) )
            // InternalVueTxt.g:376:4: (lv_comparateur_3_0= ruleComparateur )
            {
            // InternalVueTxt.g:376:4: (lv_comparateur_3_0= ruleComparateur )
            // InternalVueTxt.g:377:5: lv_comparateur_3_0= ruleComparateur
            {

            					newCompositeNode(grammarAccess.getRequeteSeuilAccess().getComparateurComparateurEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_18);
            lv_comparateur_3_0=ruleComparateur();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteSeuilRule());
            					}
            					set(
            						current,
            						"comparateur",
            						lv_comparateur_3_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Comparateur");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:394:3: ( (lv_seuil_4_0= ruleNombre ) )
            // InternalVueTxt.g:395:4: (lv_seuil_4_0= ruleNombre )
            {
            // InternalVueTxt.g:395:4: (lv_seuil_4_0= ruleNombre )
            // InternalVueTxt.g:396:5: lv_seuil_4_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getRequeteSeuilAccess().getSeuilNombreParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_seuil_4_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteSeuilRule());
            					}
            					set(
            						current,
            						"seuil",
            						lv_seuil_4_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Nombre");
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
    // $ANTLR end "ruleRequeteSeuil"


    // $ANTLR start "entryRuleRequeteEcartMoyenne"
    // InternalVueTxt.g:417:1: entryRuleRequeteEcartMoyenne returns [EObject current=null] : iv_ruleRequeteEcartMoyenne= ruleRequeteEcartMoyenne EOF ;
    public final EObject entryRuleRequeteEcartMoyenne() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequeteEcartMoyenne = null;


        try {
            // InternalVueTxt.g:417:60: (iv_ruleRequeteEcartMoyenne= ruleRequeteEcartMoyenne EOF )
            // InternalVueTxt.g:418:2: iv_ruleRequeteEcartMoyenne= ruleRequeteEcartMoyenne EOF
            {
             newCompositeNode(grammarAccess.getRequeteEcartMoyenneRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequeteEcartMoyenne=ruleRequeteEcartMoyenne();

            state._fsp--;

             current =iv_ruleRequeteEcartMoyenne; 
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
    // $ANTLR end "entryRuleRequeteEcartMoyenne"


    // $ANTLR start "ruleRequeteEcartMoyenne"
    // InternalVueTxt.g:424:1: ruleRequeteEcartMoyenne returns [EObject current=null] : (otherlv_0= 'ecartMoyenne' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )? ) ;
    public final EObject ruleRequeteEcartMoyenne() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_3=null;
        Enumerator lv_source_2_0 = null;

        AntlrDatatypeRuleToken lv_multipleEcartType_4_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:430:2: ( (otherlv_0= 'ecartMoyenne' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )? ) )
            // InternalVueTxt.g:431:2: (otherlv_0= 'ecartMoyenne' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )? )
            {
            // InternalVueTxt.g:431:2: (otherlv_0= 'ecartMoyenne' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )? )
            // InternalVueTxt.g:432:3: otherlv_0= 'ecartMoyenne' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_source_2_0= ruleSourceNote ) ) (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )?
            {
            otherlv_0=(Token)match(input,20,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRequeteEcartMoyenneAccess().getEcartMoyenneKeyword_0());
            		
            // InternalVueTxt.g:436:3: ( (lv_nom_1_0= RULE_ID ) )
            // InternalVueTxt.g:437:4: (lv_nom_1_0= RULE_ID )
            {
            // InternalVueTxt.g:437:4: (lv_nom_1_0= RULE_ID )
            // InternalVueTxt.g:438:5: lv_nom_1_0= RULE_ID
            {
            lv_nom_1_0=(Token)match(input,RULE_ID,FOLLOW_16); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getRequeteEcartMoyenneAccess().getNomIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteEcartMoyenneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalVueTxt.g:454:3: ( (lv_source_2_0= ruleSourceNote ) )
            // InternalVueTxt.g:455:4: (lv_source_2_0= ruleSourceNote )
            {
            // InternalVueTxt.g:455:4: (lv_source_2_0= ruleSourceNote )
            // InternalVueTxt.g:456:5: lv_source_2_0= ruleSourceNote
            {

            					newCompositeNode(grammarAccess.getRequeteEcartMoyenneAccess().getSourceSourceNoteEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_19);
            lv_source_2_0=ruleSourceNote();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteEcartMoyenneRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_2_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.SourceNote");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:473:3: (otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==21) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalVueTxt.g:474:4: otherlv_3= 'multiple' ( (lv_multipleEcartType_4_0= ruleNombre ) )
                    {
                    otherlv_3=(Token)match(input,21,FOLLOW_18); 

                    				newLeafNode(otherlv_3, grammarAccess.getRequeteEcartMoyenneAccess().getMultipleKeyword_3_0());
                    			
                    // InternalVueTxt.g:478:4: ( (lv_multipleEcartType_4_0= ruleNombre ) )
                    // InternalVueTxt.g:479:5: (lv_multipleEcartType_4_0= ruleNombre )
                    {
                    // InternalVueTxt.g:479:5: (lv_multipleEcartType_4_0= ruleNombre )
                    // InternalVueTxt.g:480:6: lv_multipleEcartType_4_0= ruleNombre
                    {

                    						newCompositeNode(grammarAccess.getRequeteEcartMoyenneAccess().getMultipleEcartTypeNombreParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_multipleEcartType_4_0=ruleNombre();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRequeteEcartMoyenneRule());
                    						}
                    						set(
                    							current,
                    							"multipleEcartType",
                    							lv_multipleEcartType_4_0,
                    							"fr.n7.evaluation.vue.xtext.VueTxt.Nombre");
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
    // $ANTLR end "ruleRequeteEcartMoyenne"


    // $ANTLR start "entryRuleRequeteGroupe"
    // InternalVueTxt.g:502:1: entryRuleRequeteGroupe returns [EObject current=null] : iv_ruleRequeteGroupe= ruleRequeteGroupe EOF ;
    public final EObject entryRuleRequeteGroupe() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequeteGroupe = null;


        try {
            // InternalVueTxt.g:502:54: (iv_ruleRequeteGroupe= ruleRequeteGroupe EOF )
            // InternalVueTxt.g:503:2: iv_ruleRequeteGroupe= ruleRequeteGroupe EOF
            {
             newCompositeNode(grammarAccess.getRequeteGroupeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequeteGroupe=ruleRequeteGroupe();

            state._fsp--;

             current =iv_ruleRequeteGroupe; 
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
    // $ANTLR end "entryRuleRequeteGroupe"


    // $ANTLR start "ruleRequeteGroupe"
    // InternalVueTxt.g:509:1: ruleRequeteGroupe returns [EObject current=null] : (otherlv_0= 'groupe' ( (lv_nom_1_0= RULE_ID ) ) ( (otherlv_2= RULE_STRING ) ) ) ;
    public final EObject ruleRequeteGroupe() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalVueTxt.g:515:2: ( (otherlv_0= 'groupe' ( (lv_nom_1_0= RULE_ID ) ) ( (otherlv_2= RULE_STRING ) ) ) )
            // InternalVueTxt.g:516:2: (otherlv_0= 'groupe' ( (lv_nom_1_0= RULE_ID ) ) ( (otherlv_2= RULE_STRING ) ) )
            {
            // InternalVueTxt.g:516:2: (otherlv_0= 'groupe' ( (lv_nom_1_0= RULE_ID ) ) ( (otherlv_2= RULE_STRING ) ) )
            // InternalVueTxt.g:517:3: otherlv_0= 'groupe' ( (lv_nom_1_0= RULE_ID ) ) ( (otherlv_2= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRequeteGroupeAccess().getGroupeKeyword_0());
            		
            // InternalVueTxt.g:521:3: ( (lv_nom_1_0= RULE_ID ) )
            // InternalVueTxt.g:522:4: (lv_nom_1_0= RULE_ID )
            {
            // InternalVueTxt.g:522:4: (lv_nom_1_0= RULE_ID )
            // InternalVueTxt.g:523:5: lv_nom_1_0= RULE_ID
            {
            lv_nom_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getRequeteGroupeAccess().getNomIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteGroupeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalVueTxt.g:539:3: ( (otherlv_2= RULE_STRING ) )
            // InternalVueTxt.g:540:4: (otherlv_2= RULE_STRING )
            {
            // InternalVueTxt.g:540:4: (otherlv_2= RULE_STRING )
            // InternalVueTxt.g:541:5: otherlv_2= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteGroupeRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(otherlv_2, grammarAccess.getRequeteGroupeAccess().getGroupeGroupeCrossReference_2_0());
            				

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
    // $ANTLR end "ruleRequeteGroupe"


    // $ANTLR start "entryRuleRequeteAbsence"
    // InternalVueTxt.g:556:1: entryRuleRequeteAbsence returns [EObject current=null] : iv_ruleRequeteAbsence= ruleRequeteAbsence EOF ;
    public final EObject entryRuleRequeteAbsence() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequeteAbsence = null;


        try {
            // InternalVueTxt.g:556:55: (iv_ruleRequeteAbsence= ruleRequeteAbsence EOF )
            // InternalVueTxt.g:557:2: iv_ruleRequeteAbsence= ruleRequeteAbsence EOF
            {
             newCompositeNode(grammarAccess.getRequeteAbsenceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequeteAbsence=ruleRequeteAbsence();

            state._fsp--;

             current =iv_ruleRequeteAbsence; 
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
    // $ANTLR end "entryRuleRequeteAbsence"


    // $ANTLR start "ruleRequeteAbsence"
    // InternalVueTxt.g:563:1: ruleRequeteAbsence returns [EObject current=null] : (otherlv_0= 'absence' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_absence_2_0= ruleAbsence ) ) ) ;
    public final EObject ruleRequeteAbsence() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Enumerator lv_absence_2_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:569:2: ( (otherlv_0= 'absence' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_absence_2_0= ruleAbsence ) ) ) )
            // InternalVueTxt.g:570:2: (otherlv_0= 'absence' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_absence_2_0= ruleAbsence ) ) )
            {
            // InternalVueTxt.g:570:2: (otherlv_0= 'absence' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_absence_2_0= ruleAbsence ) ) )
            // InternalVueTxt.g:571:3: otherlv_0= 'absence' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_absence_2_0= ruleAbsence ) )
            {
            otherlv_0=(Token)match(input,23,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRequeteAbsenceAccess().getAbsenceKeyword_0());
            		
            // InternalVueTxt.g:575:3: ( (lv_nom_1_0= RULE_ID ) )
            // InternalVueTxt.g:576:4: (lv_nom_1_0= RULE_ID )
            {
            // InternalVueTxt.g:576:4: (lv_nom_1_0= RULE_ID )
            // InternalVueTxt.g:577:5: lv_nom_1_0= RULE_ID
            {
            lv_nom_1_0=(Token)match(input,RULE_ID,FOLLOW_20); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getRequeteAbsenceAccess().getNomIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteAbsenceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalVueTxt.g:593:3: ( (lv_absence_2_0= ruleAbsence ) )
            // InternalVueTxt.g:594:4: (lv_absence_2_0= ruleAbsence )
            {
            // InternalVueTxt.g:594:4: (lv_absence_2_0= ruleAbsence )
            // InternalVueTxt.g:595:5: lv_absence_2_0= ruleAbsence
            {

            					newCompositeNode(grammarAccess.getRequeteAbsenceAccess().getAbsenceAbsenceEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_absence_2_0=ruleAbsence();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteAbsenceRule());
            					}
            					set(
            						current,
            						"absence",
            						lv_absence_2_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Absence");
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
    // $ANTLR end "ruleRequeteAbsence"


    // $ANTLR start "entryRuleRequeteComposee"
    // InternalVueTxt.g:616:1: entryRuleRequeteComposee returns [EObject current=null] : iv_ruleRequeteComposee= ruleRequeteComposee EOF ;
    public final EObject entryRuleRequeteComposee() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRequeteComposee = null;


        try {
            // InternalVueTxt.g:616:56: (iv_ruleRequeteComposee= ruleRequeteComposee EOF )
            // InternalVueTxt.g:617:2: iv_ruleRequeteComposee= ruleRequeteComposee EOF
            {
             newCompositeNode(grammarAccess.getRequeteComposeeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRequeteComposee=ruleRequeteComposee();

            state._fsp--;

             current =iv_ruleRequeteComposee; 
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
    // $ANTLR end "entryRuleRequeteComposee"


    // $ANTLR start "ruleRequeteComposee"
    // InternalVueTxt.g:623:1: ruleRequeteComposee returns [EObject current=null] : (otherlv_0= 'composee' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_operateur_2_0= ruleOperateurLogique ) ) otherlv_3= '(' ( (otherlv_4= RULE_ID ) ) (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+ otherlv_7= ')' ) ;
    public final EObject ruleRequeteComposee() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Enumerator lv_operateur_2_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:629:2: ( (otherlv_0= 'composee' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_operateur_2_0= ruleOperateurLogique ) ) otherlv_3= '(' ( (otherlv_4= RULE_ID ) ) (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+ otherlv_7= ')' ) )
            // InternalVueTxt.g:630:2: (otherlv_0= 'composee' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_operateur_2_0= ruleOperateurLogique ) ) otherlv_3= '(' ( (otherlv_4= RULE_ID ) ) (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+ otherlv_7= ')' )
            {
            // InternalVueTxt.g:630:2: (otherlv_0= 'composee' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_operateur_2_0= ruleOperateurLogique ) ) otherlv_3= '(' ( (otherlv_4= RULE_ID ) ) (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+ otherlv_7= ')' )
            // InternalVueTxt.g:631:3: otherlv_0= 'composee' ( (lv_nom_1_0= RULE_ID ) ) ( (lv_operateur_2_0= ruleOperateurLogique ) ) otherlv_3= '(' ( (otherlv_4= RULE_ID ) ) (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+ otherlv_7= ')'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRequeteComposeeAccess().getComposeeKeyword_0());
            		
            // InternalVueTxt.g:635:3: ( (lv_nom_1_0= RULE_ID ) )
            // InternalVueTxt.g:636:4: (lv_nom_1_0= RULE_ID )
            {
            // InternalVueTxt.g:636:4: (lv_nom_1_0= RULE_ID )
            // InternalVueTxt.g:637:5: lv_nom_1_0= RULE_ID
            {
            lv_nom_1_0=(Token)match(input,RULE_ID,FOLLOW_21); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getRequeteComposeeAccess().getNomIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteComposeeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalVueTxt.g:653:3: ( (lv_operateur_2_0= ruleOperateurLogique ) )
            // InternalVueTxt.g:654:4: (lv_operateur_2_0= ruleOperateurLogique )
            {
            // InternalVueTxt.g:654:4: (lv_operateur_2_0= ruleOperateurLogique )
            // InternalVueTxt.g:655:5: lv_operateur_2_0= ruleOperateurLogique
            {

            					newCompositeNode(grammarAccess.getRequeteComposeeAccess().getOperateurOperateurLogiqueEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_22);
            lv_operateur_2_0=ruleOperateurLogique();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRequeteComposeeRule());
            					}
            					set(
            						current,
            						"operateur",
            						lv_operateur_2_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.OperateurLogique");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,25,FOLLOW_15); 

            			newLeafNode(otherlv_3, grammarAccess.getRequeteComposeeAccess().getLeftParenthesisKeyword_3());
            		
            // InternalVueTxt.g:676:3: ( (otherlv_4= RULE_ID ) )
            // InternalVueTxt.g:677:4: (otherlv_4= RULE_ID )
            {
            // InternalVueTxt.g:677:4: (otherlv_4= RULE_ID )
            // InternalVueTxt.g:678:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRequeteComposeeRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_23); 

            					newLeafNode(otherlv_4, grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_4_0());
            				

            }


            }

            // InternalVueTxt.g:689:3: (otherlv_5= ',' ( (otherlv_6= RULE_ID ) ) )+
            int cnt11=0;
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==26) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalVueTxt.g:690:4: otherlv_5= ',' ( (otherlv_6= RULE_ID ) )
            	    {
            	    otherlv_5=(Token)match(input,26,FOLLOW_15); 

            	    				newLeafNode(otherlv_5, grammarAccess.getRequeteComposeeAccess().getCommaKeyword_5_0());
            	    			
            	    // InternalVueTxt.g:694:4: ( (otherlv_6= RULE_ID ) )
            	    // InternalVueTxt.g:695:5: (otherlv_6= RULE_ID )
            	    {
            	    // InternalVueTxt.g:695:5: (otherlv_6= RULE_ID )
            	    // InternalVueTxt.g:696:6: otherlv_6= RULE_ID
            	    {

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getRequeteComposeeRule());
            	    						}
            	    					
            	    otherlv_6=(Token)match(input,RULE_ID,FOLLOW_24); 

            	    						newLeafNode(otherlv_6, grammarAccess.getRequeteComposeeAccess().getOperandesRequeteCrossReference_5_1_0());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt11 >= 1 ) break loop11;
                        EarlyExitException eee =
                            new EarlyExitException(11, input);
                        throw eee;
                }
                cnt11++;
            } while (true);

            otherlv_7=(Token)match(input,27,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getRequeteComposeeAccess().getRightParenthesisKeyword_6());
            		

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
    // $ANTLR end "ruleRequeteComposee"


    // $ANTLR start "entryRuleMiseEnEvidence"
    // InternalVueTxt.g:716:1: entryRuleMiseEnEvidence returns [EObject current=null] : iv_ruleMiseEnEvidence= ruleMiseEnEvidence EOF ;
    public final EObject entryRuleMiseEnEvidence() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMiseEnEvidence = null;


        try {
            // InternalVueTxt.g:716:55: (iv_ruleMiseEnEvidence= ruleMiseEnEvidence EOF )
            // InternalVueTxt.g:717:2: iv_ruleMiseEnEvidence= ruleMiseEnEvidence EOF
            {
             newCompositeNode(grammarAccess.getMiseEnEvidenceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMiseEnEvidence=ruleMiseEnEvidence();

            state._fsp--;

             current =iv_ruleMiseEnEvidence; 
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
    // $ANTLR end "entryRuleMiseEnEvidence"


    // $ANTLR start "ruleMiseEnEvidence"
    // InternalVueTxt.g:723:1: ruleMiseEnEvidence returns [EObject current=null] : (otherlv_0= 'colorer' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'en' ( (lv_couleur_3_0= ruleCouleur ) ) ) ;
    public final EObject ruleMiseEnEvidence() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Enumerator lv_couleur_3_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:729:2: ( (otherlv_0= 'colorer' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'en' ( (lv_couleur_3_0= ruleCouleur ) ) ) )
            // InternalVueTxt.g:730:2: (otherlv_0= 'colorer' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'en' ( (lv_couleur_3_0= ruleCouleur ) ) )
            {
            // InternalVueTxt.g:730:2: (otherlv_0= 'colorer' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'en' ( (lv_couleur_3_0= ruleCouleur ) ) )
            // InternalVueTxt.g:731:3: otherlv_0= 'colorer' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'en' ( (lv_couleur_3_0= ruleCouleur ) )
            {
            otherlv_0=(Token)match(input,28,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getMiseEnEvidenceAccess().getColorerKeyword_0());
            		
            // InternalVueTxt.g:735:3: ( (otherlv_1= RULE_ID ) )
            // InternalVueTxt.g:736:4: (otherlv_1= RULE_ID )
            {
            // InternalVueTxt.g:736:4: (otherlv_1= RULE_ID )
            // InternalVueTxt.g:737:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMiseEnEvidenceRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(otherlv_1, grammarAccess.getMiseEnEvidenceAccess().getRequeteRequeteCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,29,FOLLOW_26); 

            			newLeafNode(otherlv_2, grammarAccess.getMiseEnEvidenceAccess().getEnKeyword_2());
            		
            // InternalVueTxt.g:752:3: ( (lv_couleur_3_0= ruleCouleur ) )
            // InternalVueTxt.g:753:4: (lv_couleur_3_0= ruleCouleur )
            {
            // InternalVueTxt.g:753:4: (lv_couleur_3_0= ruleCouleur )
            // InternalVueTxt.g:754:5: lv_couleur_3_0= ruleCouleur
            {

            					newCompositeNode(grammarAccess.getMiseEnEvidenceAccess().getCouleurCouleurEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_couleur_3_0=ruleCouleur();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMiseEnEvidenceRule());
            					}
            					set(
            						current,
            						"couleur",
            						lv_couleur_3_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Couleur");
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
    // $ANTLR end "ruleMiseEnEvidence"


    // $ANTLR start "entryRuleGraphique"
    // InternalVueTxt.g:775:1: entryRuleGraphique returns [EObject current=null] : iv_ruleGraphique= ruleGraphique EOF ;
    public final EObject entryRuleGraphique() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleGraphique = null;


        try {
            // InternalVueTxt.g:775:50: (iv_ruleGraphique= ruleGraphique EOF )
            // InternalVueTxt.g:776:2: iv_ruleGraphique= ruleGraphique EOF
            {
             newCompositeNode(grammarAccess.getGraphiqueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleGraphique=ruleGraphique();

            state._fsp--;

             current =iv_ruleGraphique; 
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
    // $ANTLR end "entryRuleGraphique"


    // $ANTLR start "ruleGraphique"
    // InternalVueTxt.g:782:1: ruleGraphique returns [EObject current=null] : (this_Histogramme_0= ruleHistogramme | this_Secteurs_1= ruleSecteurs ) ;
    public final EObject ruleGraphique() throws RecognitionException {
        EObject current = null;

        EObject this_Histogramme_0 = null;

        EObject this_Secteurs_1 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:788:2: ( (this_Histogramme_0= ruleHistogramme | this_Secteurs_1= ruleSecteurs ) )
            // InternalVueTxt.g:789:2: (this_Histogramme_0= ruleHistogramme | this_Secteurs_1= ruleSecteurs )
            {
            // InternalVueTxt.g:789:2: (this_Histogramme_0= ruleHistogramme | this_Secteurs_1= ruleSecteurs )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==30) ) {
                alt12=1;
            }
            else if ( (LA12_0==36) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalVueTxt.g:790:3: this_Histogramme_0= ruleHistogramme
                    {

                    			newCompositeNode(grammarAccess.getGraphiqueAccess().getHistogrammeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Histogramme_0=ruleHistogramme();

                    state._fsp--;


                    			current = this_Histogramme_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:799:3: this_Secteurs_1= ruleSecteurs
                    {

                    			newCompositeNode(grammarAccess.getGraphiqueAccess().getSecteursParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Secteurs_1=ruleSecteurs();

                    state._fsp--;


                    			current = this_Secteurs_1;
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
    // $ANTLR end "ruleGraphique"


    // $ANTLR start "entryRuleHistogramme"
    // InternalVueTxt.g:811:1: entryRuleHistogramme returns [EObject current=null] : iv_ruleHistogramme= ruleHistogramme EOF ;
    public final EObject entryRuleHistogramme() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHistogramme = null;


        try {
            // InternalVueTxt.g:811:52: (iv_ruleHistogramme= ruleHistogramme EOF )
            // InternalVueTxt.g:812:2: iv_ruleHistogramme= ruleHistogramme EOF
            {
             newCompositeNode(grammarAccess.getHistogrammeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHistogramme=ruleHistogramme();

            state._fsp--;

             current =iv_ruleHistogramme; 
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
    // $ANTLR end "entryRuleHistogramme"


    // $ANTLR start "ruleHistogramme"
    // InternalVueTxt.g:818:1: ruleHistogramme returns [EObject current=null] : (otherlv_0= 'histogramme' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'largeur' ( (lv_largeurIntervalle_9_0= ruleNombre ) ) (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )? ) ;
    public final EObject ruleHistogramme() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_titre_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_fichierSortie_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token lv_categorieDecoupage_11_0=null;
        Enumerator lv_source_3_0 = null;

        AntlrDatatypeRuleToken lv_largeurIntervalle_9_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:824:2: ( (otherlv_0= 'histogramme' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'largeur' ( (lv_largeurIntervalle_9_0= ruleNombre ) ) (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )? ) )
            // InternalVueTxt.g:825:2: (otherlv_0= 'histogramme' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'largeur' ( (lv_largeurIntervalle_9_0= ruleNombre ) ) (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )? )
            {
            // InternalVueTxt.g:825:2: (otherlv_0= 'histogramme' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'largeur' ( (lv_largeurIntervalle_9_0= ruleNombre ) ) (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )? )
            // InternalVueTxt.g:826:3: otherlv_0= 'histogramme' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'largeur' ( (lv_largeurIntervalle_9_0= ruleNombre ) ) (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )?
            {
            otherlv_0=(Token)match(input,30,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getHistogrammeAccess().getHistogrammeKeyword_0());
            		
            // InternalVueTxt.g:830:3: ( (lv_titre_1_0= RULE_STRING ) )
            // InternalVueTxt.g:831:4: (lv_titre_1_0= RULE_STRING )
            {
            // InternalVueTxt.g:831:4: (lv_titre_1_0= RULE_STRING )
            // InternalVueTxt.g:832:5: lv_titre_1_0= RULE_STRING
            {
            lv_titre_1_0=(Token)match(input,RULE_STRING,FOLLOW_27); 

            					newLeafNode(lv_titre_1_0, grammarAccess.getHistogrammeAccess().getTitreSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getHistogrammeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"titre",
            						lv_titre_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,31,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getHistogrammeAccess().getSourceKeyword_2());
            		
            // InternalVueTxt.g:852:3: ( (lv_source_3_0= ruleSourceNote ) )
            // InternalVueTxt.g:853:4: (lv_source_3_0= ruleSourceNote )
            {
            // InternalVueTxt.g:853:4: (lv_source_3_0= ruleSourceNote )
            // InternalVueTxt.g:854:5: lv_source_3_0= ruleSourceNote
            {

            					newCompositeNode(grammarAccess.getHistogrammeAccess().getSourceSourceNoteEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_28);
            lv_source_3_0=ruleSourceNote();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHistogrammeRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_3_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.SourceNote");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_4, grammarAccess.getHistogrammeAccess().getFichierKeyword_4());
            		
            // InternalVueTxt.g:875:3: ( (lv_fichierSortie_5_0= RULE_STRING ) )
            // InternalVueTxt.g:876:4: (lv_fichierSortie_5_0= RULE_STRING )
            {
            // InternalVueTxt.g:876:4: (lv_fichierSortie_5_0= RULE_STRING )
            // InternalVueTxt.g:877:5: lv_fichierSortie_5_0= RULE_STRING
            {
            lv_fichierSortie_5_0=(Token)match(input,RULE_STRING,FOLLOW_29); 

            					newLeafNode(lv_fichierSortie_5_0, grammarAccess.getHistogrammeAccess().getFichierSortieSTRINGTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getHistogrammeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"fichierSortie",
            						lv_fichierSortie_5_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalVueTxt.g:893:3: (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==33) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalVueTxt.g:894:4: otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) )
                    {
                    otherlv_6=(Token)match(input,33,FOLLOW_15); 

                    				newLeafNode(otherlv_6, grammarAccess.getHistogrammeAccess().getFiltreKeyword_6_0());
                    			
                    // InternalVueTxt.g:898:4: ( (otherlv_7= RULE_ID ) )
                    // InternalVueTxt.g:899:5: (otherlv_7= RULE_ID )
                    {
                    // InternalVueTxt.g:899:5: (otherlv_7= RULE_ID )
                    // InternalVueTxt.g:900:6: otherlv_7= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getHistogrammeRule());
                    						}
                    					
                    otherlv_7=(Token)match(input,RULE_ID,FOLLOW_30); 

                    						newLeafNode(otherlv_7, grammarAccess.getHistogrammeAccess().getFiltreRequeteCrossReference_6_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,34,FOLLOW_18); 

            			newLeafNode(otherlv_8, grammarAccess.getHistogrammeAccess().getLargeurKeyword_7());
            		
            // InternalVueTxt.g:916:3: ( (lv_largeurIntervalle_9_0= ruleNombre ) )
            // InternalVueTxt.g:917:4: (lv_largeurIntervalle_9_0= ruleNombre )
            {
            // InternalVueTxt.g:917:4: (lv_largeurIntervalle_9_0= ruleNombre )
            // InternalVueTxt.g:918:5: lv_largeurIntervalle_9_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getHistogrammeAccess().getLargeurIntervalleNombreParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_31);
            lv_largeurIntervalle_9_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHistogrammeRule());
            					}
            					set(
            						current,
            						"largeurIntervalle",
            						lv_largeurIntervalle_9_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Nombre");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:935:3: (otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==35) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalVueTxt.g:936:4: otherlv_10= 'decoupage' ( (lv_categorieDecoupage_11_0= RULE_STRING ) )
                    {
                    otherlv_10=(Token)match(input,35,FOLLOW_5); 

                    				newLeafNode(otherlv_10, grammarAccess.getHistogrammeAccess().getDecoupageKeyword_9_0());
                    			
                    // InternalVueTxt.g:940:4: ( (lv_categorieDecoupage_11_0= RULE_STRING ) )
                    // InternalVueTxt.g:941:5: (lv_categorieDecoupage_11_0= RULE_STRING )
                    {
                    // InternalVueTxt.g:941:5: (lv_categorieDecoupage_11_0= RULE_STRING )
                    // InternalVueTxt.g:942:6: lv_categorieDecoupage_11_0= RULE_STRING
                    {
                    lv_categorieDecoupage_11_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_categorieDecoupage_11_0, grammarAccess.getHistogrammeAccess().getCategorieDecoupageSTRINGTerminalRuleCall_9_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getHistogrammeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"categorieDecoupage",
                    							lv_categorieDecoupage_11_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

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
    // $ANTLR end "ruleHistogramme"


    // $ANTLR start "entryRuleSecteurs"
    // InternalVueTxt.g:963:1: entryRuleSecteurs returns [EObject current=null] : iv_ruleSecteurs= ruleSecteurs EOF ;
    public final EObject entryRuleSecteurs() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSecteurs = null;


        try {
            // InternalVueTxt.g:963:49: (iv_ruleSecteurs= ruleSecteurs EOF )
            // InternalVueTxt.g:964:2: iv_ruleSecteurs= ruleSecteurs EOF
            {
             newCompositeNode(grammarAccess.getSecteursRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSecteurs=ruleSecteurs();

            state._fsp--;

             current =iv_ruleSecteurs; 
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
    // $ANTLR end "entryRuleSecteurs"


    // $ANTLR start "ruleSecteurs"
    // InternalVueTxt.g:970:1: ruleSecteurs returns [EObject current=null] : (otherlv_0= 'secteurs' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'seuilReussite' ( (lv_seuilReussite_9_0= ruleNombre ) ) ) ;
    public final EObject ruleSecteurs() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_titre_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_fichierSortie_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Enumerator lv_source_3_0 = null;

        AntlrDatatypeRuleToken lv_seuilReussite_9_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:976:2: ( (otherlv_0= 'secteurs' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'seuilReussite' ( (lv_seuilReussite_9_0= ruleNombre ) ) ) )
            // InternalVueTxt.g:977:2: (otherlv_0= 'secteurs' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'seuilReussite' ( (lv_seuilReussite_9_0= ruleNombre ) ) )
            {
            // InternalVueTxt.g:977:2: (otherlv_0= 'secteurs' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'seuilReussite' ( (lv_seuilReussite_9_0= ruleNombre ) ) )
            // InternalVueTxt.g:978:3: otherlv_0= 'secteurs' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'source' ( (lv_source_3_0= ruleSourceNote ) ) otherlv_4= 'fichier' ( (lv_fichierSortie_5_0= RULE_STRING ) ) (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )? otherlv_8= 'seuilReussite' ( (lv_seuilReussite_9_0= ruleNombre ) )
            {
            otherlv_0=(Token)match(input,36,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getSecteursAccess().getSecteursKeyword_0());
            		
            // InternalVueTxt.g:982:3: ( (lv_titre_1_0= RULE_STRING ) )
            // InternalVueTxt.g:983:4: (lv_titre_1_0= RULE_STRING )
            {
            // InternalVueTxt.g:983:4: (lv_titre_1_0= RULE_STRING )
            // InternalVueTxt.g:984:5: lv_titre_1_0= RULE_STRING
            {
            lv_titre_1_0=(Token)match(input,RULE_STRING,FOLLOW_27); 

            					newLeafNode(lv_titre_1_0, grammarAccess.getSecteursAccess().getTitreSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSecteursRule());
            					}
            					setWithLastConsumed(
            						current,
            						"titre",
            						lv_titre_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,31,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getSecteursAccess().getSourceKeyword_2());
            		
            // InternalVueTxt.g:1004:3: ( (lv_source_3_0= ruleSourceNote ) )
            // InternalVueTxt.g:1005:4: (lv_source_3_0= ruleSourceNote )
            {
            // InternalVueTxt.g:1005:4: (lv_source_3_0= ruleSourceNote )
            // InternalVueTxt.g:1006:5: lv_source_3_0= ruleSourceNote
            {

            					newCompositeNode(grammarAccess.getSecteursAccess().getSourceSourceNoteEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_28);
            lv_source_3_0=ruleSourceNote();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSecteursRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_3_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.SourceNote");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_4, grammarAccess.getSecteursAccess().getFichierKeyword_4());
            		
            // InternalVueTxt.g:1027:3: ( (lv_fichierSortie_5_0= RULE_STRING ) )
            // InternalVueTxt.g:1028:4: (lv_fichierSortie_5_0= RULE_STRING )
            {
            // InternalVueTxt.g:1028:4: (lv_fichierSortie_5_0= RULE_STRING )
            // InternalVueTxt.g:1029:5: lv_fichierSortie_5_0= RULE_STRING
            {
            lv_fichierSortie_5_0=(Token)match(input,RULE_STRING,FOLLOW_32); 

            					newLeafNode(lv_fichierSortie_5_0, grammarAccess.getSecteursAccess().getFichierSortieSTRINGTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSecteursRule());
            					}
            					setWithLastConsumed(
            						current,
            						"fichierSortie",
            						lv_fichierSortie_5_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalVueTxt.g:1045:3: (otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==33) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalVueTxt.g:1046:4: otherlv_6= 'filtre' ( (otherlv_7= RULE_ID ) )
                    {
                    otherlv_6=(Token)match(input,33,FOLLOW_15); 

                    				newLeafNode(otherlv_6, grammarAccess.getSecteursAccess().getFiltreKeyword_6_0());
                    			
                    // InternalVueTxt.g:1050:4: ( (otherlv_7= RULE_ID ) )
                    // InternalVueTxt.g:1051:5: (otherlv_7= RULE_ID )
                    {
                    // InternalVueTxt.g:1051:5: (otherlv_7= RULE_ID )
                    // InternalVueTxt.g:1052:6: otherlv_7= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSecteursRule());
                    						}
                    					
                    otherlv_7=(Token)match(input,RULE_ID,FOLLOW_33); 

                    						newLeafNode(otherlv_7, grammarAccess.getSecteursAccess().getFiltreRequeteCrossReference_6_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,37,FOLLOW_18); 

            			newLeafNode(otherlv_8, grammarAccess.getSecteursAccess().getSeuilReussiteKeyword_7());
            		
            // InternalVueTxt.g:1068:3: ( (lv_seuilReussite_9_0= ruleNombre ) )
            // InternalVueTxt.g:1069:4: (lv_seuilReussite_9_0= ruleNombre )
            {
            // InternalVueTxt.g:1069:4: (lv_seuilReussite_9_0= ruleNombre )
            // InternalVueTxt.g:1070:5: lv_seuilReussite_9_0= ruleNombre
            {

            					newCompositeNode(grammarAccess.getSecteursAccess().getSeuilReussiteNombreParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_2);
            lv_seuilReussite_9_0=ruleNombre();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSecteursRule());
            					}
            					set(
            						current,
            						"seuilReussite",
            						lv_seuilReussite_9_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.Nombre");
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
    // $ANTLR end "ruleSecteurs"


    // $ANTLR start "entryRuleFormatExport"
    // InternalVueTxt.g:1091:1: entryRuleFormatExport returns [EObject current=null] : iv_ruleFormatExport= ruleFormatExport EOF ;
    public final EObject entryRuleFormatExport() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFormatExport = null;


        try {
            // InternalVueTxt.g:1091:53: (iv_ruleFormatExport= ruleFormatExport EOF )
            // InternalVueTxt.g:1092:2: iv_ruleFormatExport= ruleFormatExport EOF
            {
             newCompositeNode(grammarAccess.getFormatExportRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFormatExport=ruleFormatExport();

            state._fsp--;

             current =iv_ruleFormatExport; 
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
    // $ANTLR end "entryRuleFormatExport"


    // $ANTLR start "ruleFormatExport"
    // InternalVueTxt.g:1098:1: ruleFormatExport returns [EObject current=null] : (otherlv_0= 'export' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'fichier' ( (lv_fichierSortie_3_0= RULE_STRING ) ) otherlv_4= 'separateur' ( (lv_separateur_5_0= RULE_STRING ) ) otherlv_6= 'enTete' ( (lv_enTete_7_0= ruleEBoolean ) ) otherlv_8= 'source' ( (lv_source_9_0= ruleSourceNote ) ) (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )? otherlv_12= 'colonnes' otherlv_13= '{' ( (lv_colonnes_14_0= ruleColonneExport ) )+ otherlv_15= '}' ) ;
    public final EObject ruleFormatExport() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token lv_fichierSortie_3_0=null;
        Token otherlv_4=null;
        Token lv_separateur_5_0=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        AntlrDatatypeRuleToken lv_nom_1_0 = null;

        AntlrDatatypeRuleToken lv_enTete_7_0 = null;

        Enumerator lv_source_9_0 = null;

        EObject lv_colonnes_14_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:1104:2: ( (otherlv_0= 'export' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'fichier' ( (lv_fichierSortie_3_0= RULE_STRING ) ) otherlv_4= 'separateur' ( (lv_separateur_5_0= RULE_STRING ) ) otherlv_6= 'enTete' ( (lv_enTete_7_0= ruleEBoolean ) ) otherlv_8= 'source' ( (lv_source_9_0= ruleSourceNote ) ) (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )? otherlv_12= 'colonnes' otherlv_13= '{' ( (lv_colonnes_14_0= ruleColonneExport ) )+ otherlv_15= '}' ) )
            // InternalVueTxt.g:1105:2: (otherlv_0= 'export' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'fichier' ( (lv_fichierSortie_3_0= RULE_STRING ) ) otherlv_4= 'separateur' ( (lv_separateur_5_0= RULE_STRING ) ) otherlv_6= 'enTete' ( (lv_enTete_7_0= ruleEBoolean ) ) otherlv_8= 'source' ( (lv_source_9_0= ruleSourceNote ) ) (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )? otherlv_12= 'colonnes' otherlv_13= '{' ( (lv_colonnes_14_0= ruleColonneExport ) )+ otherlv_15= '}' )
            {
            // InternalVueTxt.g:1105:2: (otherlv_0= 'export' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'fichier' ( (lv_fichierSortie_3_0= RULE_STRING ) ) otherlv_4= 'separateur' ( (lv_separateur_5_0= RULE_STRING ) ) otherlv_6= 'enTete' ( (lv_enTete_7_0= ruleEBoolean ) ) otherlv_8= 'source' ( (lv_source_9_0= ruleSourceNote ) ) (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )? otherlv_12= 'colonnes' otherlv_13= '{' ( (lv_colonnes_14_0= ruleColonneExport ) )+ otherlv_15= '}' )
            // InternalVueTxt.g:1106:3: otherlv_0= 'export' ( (lv_nom_1_0= ruleEString ) ) otherlv_2= 'fichier' ( (lv_fichierSortie_3_0= RULE_STRING ) ) otherlv_4= 'separateur' ( (lv_separateur_5_0= RULE_STRING ) ) otherlv_6= 'enTete' ( (lv_enTete_7_0= ruleEBoolean ) ) otherlv_8= 'source' ( (lv_source_9_0= ruleSourceNote ) ) (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )? otherlv_12= 'colonnes' otherlv_13= '{' ( (lv_colonnes_14_0= ruleColonneExport ) )+ otherlv_15= '}'
            {
            otherlv_0=(Token)match(input,38,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getFormatExportAccess().getExportKeyword_0());
            		
            // InternalVueTxt.g:1110:3: ( (lv_nom_1_0= ruleEString ) )
            // InternalVueTxt.g:1111:4: (lv_nom_1_0= ruleEString )
            {
            // InternalVueTxt.g:1111:4: (lv_nom_1_0= ruleEString )
            // InternalVueTxt.g:1112:5: lv_nom_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getFormatExportAccess().getNomEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_28);
            lv_nom_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getFormatExportRule());
            					}
            					set(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getFormatExportAccess().getFichierKeyword_2());
            		
            // InternalVueTxt.g:1133:3: ( (lv_fichierSortie_3_0= RULE_STRING ) )
            // InternalVueTxt.g:1134:4: (lv_fichierSortie_3_0= RULE_STRING )
            {
            // InternalVueTxt.g:1134:4: (lv_fichierSortie_3_0= RULE_STRING )
            // InternalVueTxt.g:1135:5: lv_fichierSortie_3_0= RULE_STRING
            {
            lv_fichierSortie_3_0=(Token)match(input,RULE_STRING,FOLLOW_34); 

            					newLeafNode(lv_fichierSortie_3_0, grammarAccess.getFormatExportAccess().getFichierSortieSTRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getFormatExportRule());
            					}
            					setWithLastConsumed(
            						current,
            						"fichierSortie",
            						lv_fichierSortie_3_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_4=(Token)match(input,39,FOLLOW_5); 

            			newLeafNode(otherlv_4, grammarAccess.getFormatExportAccess().getSeparateurKeyword_4());
            		
            // InternalVueTxt.g:1155:3: ( (lv_separateur_5_0= RULE_STRING ) )
            // InternalVueTxt.g:1156:4: (lv_separateur_5_0= RULE_STRING )
            {
            // InternalVueTxt.g:1156:4: (lv_separateur_5_0= RULE_STRING )
            // InternalVueTxt.g:1157:5: lv_separateur_5_0= RULE_STRING
            {
            lv_separateur_5_0=(Token)match(input,RULE_STRING,FOLLOW_35); 

            					newLeafNode(lv_separateur_5_0, grammarAccess.getFormatExportAccess().getSeparateurSTRINGTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getFormatExportRule());
            					}
            					setWithLastConsumed(
            						current,
            						"separateur",
            						lv_separateur_5_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_6=(Token)match(input,40,FOLLOW_36); 

            			newLeafNode(otherlv_6, grammarAccess.getFormatExportAccess().getEnTeteKeyword_6());
            		
            // InternalVueTxt.g:1177:3: ( (lv_enTete_7_0= ruleEBoolean ) )
            // InternalVueTxt.g:1178:4: (lv_enTete_7_0= ruleEBoolean )
            {
            // InternalVueTxt.g:1178:4: (lv_enTete_7_0= ruleEBoolean )
            // InternalVueTxt.g:1179:5: lv_enTete_7_0= ruleEBoolean
            {

            					newCompositeNode(grammarAccess.getFormatExportAccess().getEnTeteEBooleanParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_27);
            lv_enTete_7_0=ruleEBoolean();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getFormatExportRule());
            					}
            					set(
            						current,
            						"enTete",
            						lv_enTete_7_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.EBoolean");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,31,FOLLOW_16); 

            			newLeafNode(otherlv_8, grammarAccess.getFormatExportAccess().getSourceKeyword_8());
            		
            // InternalVueTxt.g:1200:3: ( (lv_source_9_0= ruleSourceNote ) )
            // InternalVueTxt.g:1201:4: (lv_source_9_0= ruleSourceNote )
            {
            // InternalVueTxt.g:1201:4: (lv_source_9_0= ruleSourceNote )
            // InternalVueTxt.g:1202:5: lv_source_9_0= ruleSourceNote
            {

            					newCompositeNode(grammarAccess.getFormatExportAccess().getSourceSourceNoteEnumRuleCall_9_0());
            				
            pushFollow(FOLLOW_37);
            lv_source_9_0=ruleSourceNote();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getFormatExportRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_9_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.SourceNote");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:1219:3: (otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==33) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalVueTxt.g:1220:4: otherlv_10= 'filtre' ( (otherlv_11= RULE_ID ) )
                    {
                    otherlv_10=(Token)match(input,33,FOLLOW_15); 

                    				newLeafNode(otherlv_10, grammarAccess.getFormatExportAccess().getFiltreKeyword_10_0());
                    			
                    // InternalVueTxt.g:1224:4: ( (otherlv_11= RULE_ID ) )
                    // InternalVueTxt.g:1225:5: (otherlv_11= RULE_ID )
                    {
                    // InternalVueTxt.g:1225:5: (otherlv_11= RULE_ID )
                    // InternalVueTxt.g:1226:6: otherlv_11= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getFormatExportRule());
                    						}
                    					
                    otherlv_11=(Token)match(input,RULE_ID,FOLLOW_38); 

                    						newLeafNode(otherlv_11, grammarAccess.getFormatExportAccess().getFiltreRequeteCrossReference_10_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_12=(Token)match(input,41,FOLLOW_7); 

            			newLeafNode(otherlv_12, grammarAccess.getFormatExportAccess().getColonnesKeyword_11());
            		
            otherlv_13=(Token)match(input,14,FOLLOW_39); 

            			newLeafNode(otherlv_13, grammarAccess.getFormatExportAccess().getLeftCurlyBracketKeyword_12());
            		
            // InternalVueTxt.g:1246:3: ( (lv_colonnes_14_0= ruleColonneExport ) )+
            int cnt17=0;
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==42) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalVueTxt.g:1247:4: (lv_colonnes_14_0= ruleColonneExport )
            	    {
            	    // InternalVueTxt.g:1247:4: (lv_colonnes_14_0= ruleColonneExport )
            	    // InternalVueTxt.g:1248:5: lv_colonnes_14_0= ruleColonneExport
            	    {

            	    					newCompositeNode(grammarAccess.getFormatExportAccess().getColonnesColonneExportParserRuleCall_13_0());
            	    				
            	    pushFollow(FOLLOW_40);
            	    lv_colonnes_14_0=ruleColonneExport();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getFormatExportRule());
            	    					}
            	    					add(
            	    						current,
            	    						"colonnes",
            	    						lv_colonnes_14_0,
            	    						"fr.n7.evaluation.vue.xtext.VueTxt.ColonneExport");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt17 >= 1 ) break loop17;
                        EarlyExitException eee =
                            new EarlyExitException(17, input);
                        throw eee;
                }
                cnt17++;
            } while (true);

            otherlv_15=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_15, grammarAccess.getFormatExportAccess().getRightCurlyBracketKeyword_14());
            		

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
    // $ANTLR end "ruleFormatExport"


    // $ANTLR start "entryRuleColonneExport"
    // InternalVueTxt.g:1273:1: entryRuleColonneExport returns [EObject current=null] : iv_ruleColonneExport= ruleColonneExport EOF ;
    public final EObject entryRuleColonneExport() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColonneExport = null;


        try {
            // InternalVueTxt.g:1273:54: (iv_ruleColonneExport= ruleColonneExport EOF )
            // InternalVueTxt.g:1274:2: iv_ruleColonneExport= ruleColonneExport EOF
            {
             newCompositeNode(grammarAccess.getColonneExportRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColonneExport=ruleColonneExport();

            state._fsp--;

             current =iv_ruleColonneExport; 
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
    // $ANTLR end "entryRuleColonneExport"


    // $ANTLR start "ruleColonneExport"
    // InternalVueTxt.g:1280:1: ruleColonneExport returns [EObject current=null] : (otherlv_0= 'colonne' ( (lv_enTete_1_0= RULE_STRING ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleTypeColonne ) ) (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )? ( (lv_normaliser_6_0= 'normaliser' ) )? ) ;
    public final EObject ruleColonneExport() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_enTete_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_valeur_5_0=null;
        Token lv_normaliser_6_0=null;
        Enumerator lv_type_3_0 = null;



        	enterRule();

        try {
            // InternalVueTxt.g:1286:2: ( (otherlv_0= 'colonne' ( (lv_enTete_1_0= RULE_STRING ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleTypeColonne ) ) (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )? ( (lv_normaliser_6_0= 'normaliser' ) )? ) )
            // InternalVueTxt.g:1287:2: (otherlv_0= 'colonne' ( (lv_enTete_1_0= RULE_STRING ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleTypeColonne ) ) (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )? ( (lv_normaliser_6_0= 'normaliser' ) )? )
            {
            // InternalVueTxt.g:1287:2: (otherlv_0= 'colonne' ( (lv_enTete_1_0= RULE_STRING ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleTypeColonne ) ) (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )? ( (lv_normaliser_6_0= 'normaliser' ) )? )
            // InternalVueTxt.g:1288:3: otherlv_0= 'colonne' ( (lv_enTete_1_0= RULE_STRING ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleTypeColonne ) ) (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )? ( (lv_normaliser_6_0= 'normaliser' ) )?
            {
            otherlv_0=(Token)match(input,42,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getColonneExportAccess().getColonneKeyword_0());
            		
            // InternalVueTxt.g:1292:3: ( (lv_enTete_1_0= RULE_STRING ) )
            // InternalVueTxt.g:1293:4: (lv_enTete_1_0= RULE_STRING )
            {
            // InternalVueTxt.g:1293:4: (lv_enTete_1_0= RULE_STRING )
            // InternalVueTxt.g:1294:5: lv_enTete_1_0= RULE_STRING
            {
            lv_enTete_1_0=(Token)match(input,RULE_STRING,FOLLOW_41); 

            					newLeafNode(lv_enTete_1_0, grammarAccess.getColonneExportAccess().getEnTeteSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getColonneExportRule());
            					}
            					setWithLastConsumed(
            						current,
            						"enTete",
            						lv_enTete_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,43,FOLLOW_42); 

            			newLeafNode(otherlv_2, grammarAccess.getColonneExportAccess().getTypeKeyword_2());
            		
            // InternalVueTxt.g:1314:3: ( (lv_type_3_0= ruleTypeColonne ) )
            // InternalVueTxt.g:1315:4: (lv_type_3_0= ruleTypeColonne )
            {
            // InternalVueTxt.g:1315:4: (lv_type_3_0= ruleTypeColonne )
            // InternalVueTxt.g:1316:5: lv_type_3_0= ruleTypeColonne
            {

            					newCompositeNode(grammarAccess.getColonneExportAccess().getTypeTypeColonneEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_43);
            lv_type_3_0=ruleTypeColonne();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getColonneExportRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_3_0,
            						"fr.n7.evaluation.vue.xtext.VueTxt.TypeColonne");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalVueTxt.g:1333:3: (otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==44) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalVueTxt.g:1334:4: otherlv_4= 'valeur' ( (lv_valeur_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,44,FOLLOW_5); 

                    				newLeafNode(otherlv_4, grammarAccess.getColonneExportAccess().getValeurKeyword_4_0());
                    			
                    // InternalVueTxt.g:1338:4: ( (lv_valeur_5_0= RULE_STRING ) )
                    // InternalVueTxt.g:1339:5: (lv_valeur_5_0= RULE_STRING )
                    {
                    // InternalVueTxt.g:1339:5: (lv_valeur_5_0= RULE_STRING )
                    // InternalVueTxt.g:1340:6: lv_valeur_5_0= RULE_STRING
                    {
                    lv_valeur_5_0=(Token)match(input,RULE_STRING,FOLLOW_44); 

                    						newLeafNode(lv_valeur_5_0, grammarAccess.getColonneExportAccess().getValeurSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getColonneExportRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"valeur",
                    							lv_valeur_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalVueTxt.g:1357:3: ( (lv_normaliser_6_0= 'normaliser' ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==45) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalVueTxt.g:1358:4: (lv_normaliser_6_0= 'normaliser' )
                    {
                    // InternalVueTxt.g:1358:4: (lv_normaliser_6_0= 'normaliser' )
                    // InternalVueTxt.g:1359:5: lv_normaliser_6_0= 'normaliser'
                    {
                    lv_normaliser_6_0=(Token)match(input,45,FOLLOW_2); 

                    					newLeafNode(lv_normaliser_6_0, grammarAccess.getColonneExportAccess().getNormaliserNormaliserKeyword_5_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getColonneExportRule());
                    					}
                    					setWithLastConsumed(current, "normaliser", lv_normaliser_6_0 != null, "normaliser");
                    				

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
    // $ANTLR end "ruleColonneExport"


    // $ANTLR start "entryRuleEString"
    // InternalVueTxt.g:1375:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalVueTxt.g:1375:47: (iv_ruleEString= ruleEString EOF )
            // InternalVueTxt.g:1376:2: iv_ruleEString= ruleEString EOF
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
    // InternalVueTxt.g:1382:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1388:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalVueTxt.g:1389:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalVueTxt.g:1389:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==RULE_STRING) ) {
                alt20=1;
            }
            else if ( (LA20_0==RULE_ID) ) {
                alt20=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalVueTxt.g:1390:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1398:3: this_ID_1= RULE_ID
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


    // $ANTLR start "entryRuleEBoolean"
    // InternalVueTxt.g:1409:1: entryRuleEBoolean returns [String current=null] : iv_ruleEBoolean= ruleEBoolean EOF ;
    public final String entryRuleEBoolean() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEBoolean = null;


        try {
            // InternalVueTxt.g:1409:48: (iv_ruleEBoolean= ruleEBoolean EOF )
            // InternalVueTxt.g:1410:2: iv_ruleEBoolean= ruleEBoolean EOF
            {
             newCompositeNode(grammarAccess.getEBooleanRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEBoolean=ruleEBoolean();

            state._fsp--;

             current =iv_ruleEBoolean.getText(); 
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
    // $ANTLR end "entryRuleEBoolean"


    // $ANTLR start "ruleEBoolean"
    // InternalVueTxt.g:1416:1: ruleEBoolean returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleEBoolean() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1422:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalVueTxt.g:1423:2: (kw= 'true' | kw= 'false' )
            {
            // InternalVueTxt.g:1423:2: (kw= 'true' | kw= 'false' )
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==46) ) {
                alt21=1;
            }
            else if ( (LA21_0==47) ) {
                alt21=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }
            switch (alt21) {
                case 1 :
                    // InternalVueTxt.g:1424:3: kw= 'true'
                    {
                    kw=(Token)match(input,46,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEBooleanAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1430:3: kw= 'false'
                    {
                    kw=(Token)match(input,47,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEBooleanAccess().getFalseKeyword_1());
                    		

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
    // $ANTLR end "ruleEBoolean"


    // $ANTLR start "entryRuleNombre"
    // InternalVueTxt.g:1439:1: entryRuleNombre returns [String current=null] : iv_ruleNombre= ruleNombre EOF ;
    public final String entryRuleNombre() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleNombre = null;


        try {
            // InternalVueTxt.g:1439:46: (iv_ruleNombre= ruleNombre EOF )
            // InternalVueTxt.g:1440:2: iv_ruleNombre= ruleNombre EOF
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
    // InternalVueTxt.g:1446:1: ruleNombre returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleNombre() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1452:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalVueTxt.g:1453:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalVueTxt.g:1453:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalVueTxt.g:1454:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalVueTxt.g:1454:3: (kw= '-' )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==48) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalVueTxt.g:1455:4: kw= '-'
                    {
                    kw=(Token)match(input,48,FOLLOW_45); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getNombreAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_46); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getNombreAccess().getINTTerminalRuleCall_1());
            		
            // InternalVueTxt.g:1468:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==49) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalVueTxt.g:1469:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,49,FOLLOW_45); 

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


    // $ANTLR start "ruleSourceNote"
    // InternalVueTxt.g:1486:1: ruleSourceNote returns [Enumerator current=null] : ( (enumLiteral_0= 'initiale' ) | (enumLiteral_1= 'finale' ) ) ;
    public final Enumerator ruleSourceNote() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1492:2: ( ( (enumLiteral_0= 'initiale' ) | (enumLiteral_1= 'finale' ) ) )
            // InternalVueTxt.g:1493:2: ( (enumLiteral_0= 'initiale' ) | (enumLiteral_1= 'finale' ) )
            {
            // InternalVueTxt.g:1493:2: ( (enumLiteral_0= 'initiale' ) | (enumLiteral_1= 'finale' ) )
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==50) ) {
                alt24=1;
            }
            else if ( (LA24_0==51) ) {
                alt24=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }
            switch (alt24) {
                case 1 :
                    // InternalVueTxt.g:1494:3: (enumLiteral_0= 'initiale' )
                    {
                    // InternalVueTxt.g:1494:3: (enumLiteral_0= 'initiale' )
                    // InternalVueTxt.g:1495:4: enumLiteral_0= 'initiale'
                    {
                    enumLiteral_0=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getSourceNoteAccess().getInitialeEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSourceNoteAccess().getInitialeEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1502:3: (enumLiteral_1= 'finale' )
                    {
                    // InternalVueTxt.g:1502:3: (enumLiteral_1= 'finale' )
                    // InternalVueTxt.g:1503:4: enumLiteral_1= 'finale'
                    {
                    enumLiteral_1=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getSourceNoteAccess().getFinaleEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSourceNoteAccess().getFinaleEnumLiteralDeclaration_1());
                    			

                    }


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
    // $ANTLR end "ruleSourceNote"


    // $ANTLR start "ruleComparateur"
    // InternalVueTxt.g:1513:1: ruleComparateur returns [Enumerator current=null] : ( (enumLiteral_0= '<' ) | (enumLiteral_1= '<=' ) | (enumLiteral_2= '=' ) | (enumLiteral_3= '>=' ) | (enumLiteral_4= '>' ) ) ;
    public final Enumerator ruleComparateur() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1519:2: ( ( (enumLiteral_0= '<' ) | (enumLiteral_1= '<=' ) | (enumLiteral_2= '=' ) | (enumLiteral_3= '>=' ) | (enumLiteral_4= '>' ) ) )
            // InternalVueTxt.g:1520:2: ( (enumLiteral_0= '<' ) | (enumLiteral_1= '<=' ) | (enumLiteral_2= '=' ) | (enumLiteral_3= '>=' ) | (enumLiteral_4= '>' ) )
            {
            // InternalVueTxt.g:1520:2: ( (enumLiteral_0= '<' ) | (enumLiteral_1= '<=' ) | (enumLiteral_2= '=' ) | (enumLiteral_3= '>=' ) | (enumLiteral_4= '>' ) )
            int alt25=5;
            switch ( input.LA(1) ) {
            case 52:
                {
                alt25=1;
                }
                break;
            case 53:
                {
                alt25=2;
                }
                break;
            case 54:
                {
                alt25=3;
                }
                break;
            case 55:
                {
                alt25=4;
                }
                break;
            case 56:
                {
                alt25=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 25, 0, input);

                throw nvae;
            }

            switch (alt25) {
                case 1 :
                    // InternalVueTxt.g:1521:3: (enumLiteral_0= '<' )
                    {
                    // InternalVueTxt.g:1521:3: (enumLiteral_0= '<' )
                    // InternalVueTxt.g:1522:4: enumLiteral_0= '<'
                    {
                    enumLiteral_0=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getComparateurAccess().getInferieurEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getComparateurAccess().getInferieurEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1529:3: (enumLiteral_1= '<=' )
                    {
                    // InternalVueTxt.g:1529:3: (enumLiteral_1= '<=' )
                    // InternalVueTxt.g:1530:4: enumLiteral_1= '<='
                    {
                    enumLiteral_1=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getComparateurAccess().getInferieurOuEgalEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getComparateurAccess().getInferieurOuEgalEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:1537:3: (enumLiteral_2= '=' )
                    {
                    // InternalVueTxt.g:1537:3: (enumLiteral_2= '=' )
                    // InternalVueTxt.g:1538:4: enumLiteral_2= '='
                    {
                    enumLiteral_2=(Token)match(input,54,FOLLOW_2); 

                    				current = grammarAccess.getComparateurAccess().getEgalEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getComparateurAccess().getEgalEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:1545:3: (enumLiteral_3= '>=' )
                    {
                    // InternalVueTxt.g:1545:3: (enumLiteral_3= '>=' )
                    // InternalVueTxt.g:1546:4: enumLiteral_3= '>='
                    {
                    enumLiteral_3=(Token)match(input,55,FOLLOW_2); 

                    				current = grammarAccess.getComparateurAccess().getSuperieurOuEgalEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getComparateurAccess().getSuperieurOuEgalEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:1553:3: (enumLiteral_4= '>' )
                    {
                    // InternalVueTxt.g:1553:3: (enumLiteral_4= '>' )
                    // InternalVueTxt.g:1554:4: enumLiteral_4= '>'
                    {
                    enumLiteral_4=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getComparateurAccess().getSuperieurEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getComparateurAccess().getSuperieurEnumLiteralDeclaration_4());
                    			

                    }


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
    // $ANTLR end "ruleComparateur"


    // $ANTLR start "ruleOperateurLogique"
    // InternalVueTxt.g:1564:1: ruleOperateurLogique returns [Enumerator current=null] : ( (enumLiteral_0= 'et' ) | (enumLiteral_1= 'ou' ) ) ;
    public final Enumerator ruleOperateurLogique() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1570:2: ( ( (enumLiteral_0= 'et' ) | (enumLiteral_1= 'ou' ) ) )
            // InternalVueTxt.g:1571:2: ( (enumLiteral_0= 'et' ) | (enumLiteral_1= 'ou' ) )
            {
            // InternalVueTxt.g:1571:2: ( (enumLiteral_0= 'et' ) | (enumLiteral_1= 'ou' ) )
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==57) ) {
                alt26=1;
            }
            else if ( (LA26_0==58) ) {
                alt26=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 26, 0, input);

                throw nvae;
            }
            switch (alt26) {
                case 1 :
                    // InternalVueTxt.g:1572:3: (enumLiteral_0= 'et' )
                    {
                    // InternalVueTxt.g:1572:3: (enumLiteral_0= 'et' )
                    // InternalVueTxt.g:1573:4: enumLiteral_0= 'et'
                    {
                    enumLiteral_0=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getOperateurLogiqueAccess().getEtEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getOperateurLogiqueAccess().getEtEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1580:3: (enumLiteral_1= 'ou' )
                    {
                    // InternalVueTxt.g:1580:3: (enumLiteral_1= 'ou' )
                    // InternalVueTxt.g:1581:4: enumLiteral_1= 'ou'
                    {
                    enumLiteral_1=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getOperateurLogiqueAccess().getOuEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getOperateurLogiqueAccess().getOuEnumLiteralDeclaration_1());
                    			

                    }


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
    // $ANTLR end "ruleOperateurLogique"


    // $ANTLR start "ruleCouleur"
    // InternalVueTxt.g:1591:1: ruleCouleur returns [Enumerator current=null] : ( (enumLiteral_0= 'rouge' ) | (enumLiteral_1= 'orange' ) | (enumLiteral_2= 'jaune' ) | (enumLiteral_3= 'vert' ) | (enumLiteral_4= 'bleu' ) | (enumLiteral_5= 'gris' ) ) ;
    public final Enumerator ruleCouleur() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1597:2: ( ( (enumLiteral_0= 'rouge' ) | (enumLiteral_1= 'orange' ) | (enumLiteral_2= 'jaune' ) | (enumLiteral_3= 'vert' ) | (enumLiteral_4= 'bleu' ) | (enumLiteral_5= 'gris' ) ) )
            // InternalVueTxt.g:1598:2: ( (enumLiteral_0= 'rouge' ) | (enumLiteral_1= 'orange' ) | (enumLiteral_2= 'jaune' ) | (enumLiteral_3= 'vert' ) | (enumLiteral_4= 'bleu' ) | (enumLiteral_5= 'gris' ) )
            {
            // InternalVueTxt.g:1598:2: ( (enumLiteral_0= 'rouge' ) | (enumLiteral_1= 'orange' ) | (enumLiteral_2= 'jaune' ) | (enumLiteral_3= 'vert' ) | (enumLiteral_4= 'bleu' ) | (enumLiteral_5= 'gris' ) )
            int alt27=6;
            switch ( input.LA(1) ) {
            case 59:
                {
                alt27=1;
                }
                break;
            case 60:
                {
                alt27=2;
                }
                break;
            case 61:
                {
                alt27=3;
                }
                break;
            case 62:
                {
                alt27=4;
                }
                break;
            case 63:
                {
                alt27=5;
                }
                break;
            case 64:
                {
                alt27=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }

            switch (alt27) {
                case 1 :
                    // InternalVueTxt.g:1599:3: (enumLiteral_0= 'rouge' )
                    {
                    // InternalVueTxt.g:1599:3: (enumLiteral_0= 'rouge' )
                    // InternalVueTxt.g:1600:4: enumLiteral_0= 'rouge'
                    {
                    enumLiteral_0=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getRougeEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getCouleurAccess().getRougeEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1607:3: (enumLiteral_1= 'orange' )
                    {
                    // InternalVueTxt.g:1607:3: (enumLiteral_1= 'orange' )
                    // InternalVueTxt.g:1608:4: enumLiteral_1= 'orange'
                    {
                    enumLiteral_1=(Token)match(input,60,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getOrangeEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getCouleurAccess().getOrangeEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:1615:3: (enumLiteral_2= 'jaune' )
                    {
                    // InternalVueTxt.g:1615:3: (enumLiteral_2= 'jaune' )
                    // InternalVueTxt.g:1616:4: enumLiteral_2= 'jaune'
                    {
                    enumLiteral_2=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getJauneEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getCouleurAccess().getJauneEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:1623:3: (enumLiteral_3= 'vert' )
                    {
                    // InternalVueTxt.g:1623:3: (enumLiteral_3= 'vert' )
                    // InternalVueTxt.g:1624:4: enumLiteral_3= 'vert'
                    {
                    enumLiteral_3=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getVertEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getCouleurAccess().getVertEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:1631:3: (enumLiteral_4= 'bleu' )
                    {
                    // InternalVueTxt.g:1631:3: (enumLiteral_4= 'bleu' )
                    // InternalVueTxt.g:1632:4: enumLiteral_4= 'bleu'
                    {
                    enumLiteral_4=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getBleuEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getCouleurAccess().getBleuEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalVueTxt.g:1639:3: (enumLiteral_5= 'gris' )
                    {
                    // InternalVueTxt.g:1639:3: (enumLiteral_5= 'gris' )
                    // InternalVueTxt.g:1640:4: enumLiteral_5= 'gris'
                    {
                    enumLiteral_5=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getCouleurAccess().getGrisEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getCouleurAccess().getGrisEnumLiteralDeclaration_5());
                    			

                    }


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
    // $ANTLR end "ruleCouleur"


    // $ANTLR start "ruleTypeColonne"
    // InternalVueTxt.g:1650:1: ruleTypeColonne returns [Enumerator current=null] : ( (enumLiteral_0= 'constante' ) | (enumLiteral_1= 'nom' ) | (enumLiteral_2= 'prenom' ) | (enumLiteral_3= 'metaDonnee' ) | (enumLiteral_4= 'groupe' ) | (enumLiteral_5= 'note' ) | (enumLiteral_6= 'absence' ) | (enumLiteral_7= 'commentaire' ) ) ;
    public final Enumerator ruleTypeColonne() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1656:2: ( ( (enumLiteral_0= 'constante' ) | (enumLiteral_1= 'nom' ) | (enumLiteral_2= 'prenom' ) | (enumLiteral_3= 'metaDonnee' ) | (enumLiteral_4= 'groupe' ) | (enumLiteral_5= 'note' ) | (enumLiteral_6= 'absence' ) | (enumLiteral_7= 'commentaire' ) ) )
            // InternalVueTxt.g:1657:2: ( (enumLiteral_0= 'constante' ) | (enumLiteral_1= 'nom' ) | (enumLiteral_2= 'prenom' ) | (enumLiteral_3= 'metaDonnee' ) | (enumLiteral_4= 'groupe' ) | (enumLiteral_5= 'note' ) | (enumLiteral_6= 'absence' ) | (enumLiteral_7= 'commentaire' ) )
            {
            // InternalVueTxt.g:1657:2: ( (enumLiteral_0= 'constante' ) | (enumLiteral_1= 'nom' ) | (enumLiteral_2= 'prenom' ) | (enumLiteral_3= 'metaDonnee' ) | (enumLiteral_4= 'groupe' ) | (enumLiteral_5= 'note' ) | (enumLiteral_6= 'absence' ) | (enumLiteral_7= 'commentaire' ) )
            int alt28=8;
            switch ( input.LA(1) ) {
            case 65:
                {
                alt28=1;
                }
                break;
            case 66:
                {
                alt28=2;
                }
                break;
            case 67:
                {
                alt28=3;
                }
                break;
            case 68:
                {
                alt28=4;
                }
                break;
            case 22:
                {
                alt28=5;
                }
                break;
            case 69:
                {
                alt28=6;
                }
                break;
            case 23:
                {
                alt28=7;
                }
                break;
            case 70:
                {
                alt28=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 28, 0, input);

                throw nvae;
            }

            switch (alt28) {
                case 1 :
                    // InternalVueTxt.g:1658:3: (enumLiteral_0= 'constante' )
                    {
                    // InternalVueTxt.g:1658:3: (enumLiteral_0= 'constante' )
                    // InternalVueTxt.g:1659:4: enumLiteral_0= 'constante'
                    {
                    enumLiteral_0=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getConstanteEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getTypeColonneAccess().getConstanteEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1666:3: (enumLiteral_1= 'nom' )
                    {
                    // InternalVueTxt.g:1666:3: (enumLiteral_1= 'nom' )
                    // InternalVueTxt.g:1667:4: enumLiteral_1= 'nom'
                    {
                    enumLiteral_1=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getNomEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getTypeColonneAccess().getNomEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:1674:3: (enumLiteral_2= 'prenom' )
                    {
                    // InternalVueTxt.g:1674:3: (enumLiteral_2= 'prenom' )
                    // InternalVueTxt.g:1675:4: enumLiteral_2= 'prenom'
                    {
                    enumLiteral_2=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getPrenomEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getTypeColonneAccess().getPrenomEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalVueTxt.g:1682:3: (enumLiteral_3= 'metaDonnee' )
                    {
                    // InternalVueTxt.g:1682:3: (enumLiteral_3= 'metaDonnee' )
                    // InternalVueTxt.g:1683:4: enumLiteral_3= 'metaDonnee'
                    {
                    enumLiteral_3=(Token)match(input,68,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getMetaDonneeEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getTypeColonneAccess().getMetaDonneeEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalVueTxt.g:1690:3: (enumLiteral_4= 'groupe' )
                    {
                    // InternalVueTxt.g:1690:3: (enumLiteral_4= 'groupe' )
                    // InternalVueTxt.g:1691:4: enumLiteral_4= 'groupe'
                    {
                    enumLiteral_4=(Token)match(input,22,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getGroupeEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getTypeColonneAccess().getGroupeEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalVueTxt.g:1698:3: (enumLiteral_5= 'note' )
                    {
                    // InternalVueTxt.g:1698:3: (enumLiteral_5= 'note' )
                    // InternalVueTxt.g:1699:4: enumLiteral_5= 'note'
                    {
                    enumLiteral_5=(Token)match(input,69,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getNoteEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getTypeColonneAccess().getNoteEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalVueTxt.g:1706:3: (enumLiteral_6= 'absence' )
                    {
                    // InternalVueTxt.g:1706:3: (enumLiteral_6= 'absence' )
                    // InternalVueTxt.g:1707:4: enumLiteral_6= 'absence'
                    {
                    enumLiteral_6=(Token)match(input,23,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getAbsenceEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getTypeColonneAccess().getAbsenceEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalVueTxt.g:1714:3: (enumLiteral_7= 'commentaire' )
                    {
                    // InternalVueTxt.g:1714:3: (enumLiteral_7= 'commentaire' )
                    // InternalVueTxt.g:1715:4: enumLiteral_7= 'commentaire'
                    {
                    enumLiteral_7=(Token)match(input,70,FOLLOW_2); 

                    				current = grammarAccess.getTypeColonneAccess().getCommentaireEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getTypeColonneAccess().getCommentaireEnumLiteralDeclaration_7());
                    			

                    }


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
    // $ANTLR end "ruleTypeColonne"


    // $ANTLR start "ruleAbsence"
    // InternalVueTxt.g:1725:1: ruleAbsence returns [Enumerator current=null] : ( (enumLiteral_0= 'aucune' ) | (enumLiteral_1= 'justifiee' ) | (enumLiteral_2= 'injustifiee' ) ) ;
    public final Enumerator ruleAbsence() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalVueTxt.g:1731:2: ( ( (enumLiteral_0= 'aucune' ) | (enumLiteral_1= 'justifiee' ) | (enumLiteral_2= 'injustifiee' ) ) )
            // InternalVueTxt.g:1732:2: ( (enumLiteral_0= 'aucune' ) | (enumLiteral_1= 'justifiee' ) | (enumLiteral_2= 'injustifiee' ) )
            {
            // InternalVueTxt.g:1732:2: ( (enumLiteral_0= 'aucune' ) | (enumLiteral_1= 'justifiee' ) | (enumLiteral_2= 'injustifiee' ) )
            int alt29=3;
            switch ( input.LA(1) ) {
            case 71:
                {
                alt29=1;
                }
                break;
            case 72:
                {
                alt29=2;
                }
                break;
            case 73:
                {
                alt29=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }

            switch (alt29) {
                case 1 :
                    // InternalVueTxt.g:1733:3: (enumLiteral_0= 'aucune' )
                    {
                    // InternalVueTxt.g:1733:3: (enumLiteral_0= 'aucune' )
                    // InternalVueTxt.g:1734:4: enumLiteral_0= 'aucune'
                    {
                    enumLiteral_0=(Token)match(input,71,FOLLOW_2); 

                    				current = grammarAccess.getAbsenceAccess().getAucuneEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getAbsenceAccess().getAucuneEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalVueTxt.g:1741:3: (enumLiteral_1= 'justifiee' )
                    {
                    // InternalVueTxt.g:1741:3: (enumLiteral_1= 'justifiee' )
                    // InternalVueTxt.g:1742:4: enumLiteral_1= 'justifiee'
                    {
                    enumLiteral_1=(Token)match(input,72,FOLLOW_2); 

                    				current = grammarAccess.getAbsenceAccess().getJustifieeEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getAbsenceAccess().getJustifieeEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalVueTxt.g:1749:3: (enumLiteral_2= 'injustifiee' )
                    {
                    // InternalVueTxt.g:1749:3: (enumLiteral_2= 'injustifiee' )
                    // InternalVueTxt.g:1750:4: enumLiteral_2= 'injustifiee'
                    {
                    enumLiteral_2=(Token)match(input,73,FOLLOW_2); 

                    				current = grammarAccess.getAbsenceAccess().getInjustifieeEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getAbsenceAccess().getInjustifieeEnumLiteralDeclaration_2());
                    			

                    }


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
    // $ANTLR end "ruleAbsence"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000072002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000001D88000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000070002L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000010008000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000060002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000001040008000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000004000008000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x000C000000000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x01F0000000000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0001000000000040L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000200002L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000380L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0600000000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x000000000C000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0xF800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000600000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000800000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000002200000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000C00000000000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000020200000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000040000008000L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000C00000L,0x000000000000007EL});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000300000000002L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000200000000002L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0002000000000002L});

}