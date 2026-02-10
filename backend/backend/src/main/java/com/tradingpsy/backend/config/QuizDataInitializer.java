package com.tradingpsy.backend.config;

import com.tradingpsy.backend.entity.AnswerOption;
import com.tradingpsy.backend.entity.Question;
import com.tradingpsy.backend.model.Archetype;
import com.tradingpsy.backend.model.ColorType;
import com.tradingpsy.backend.repository.ArchetypeRepository;
import com.tradingpsy.backend.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuizDataInitializer {

        @Bean
        public CommandLineRunner initQuizData(QuestionRepository questionRepository,
                        ArchetypeRepository archetypeRepository) {
                return args -> {
                        // Seed Archetypes
                        if (archetypeRepository.count() == 0) {
                                // 1. THE 4 PURE TYPES

                                // RED: The Aggressive Hunter
                                createArchetype(archetypeRepository, ColorType.RED, null,
                                                "Der Aggressive Jäger",
                                                "Action und Momentum sind Ihre Droge.",
                                                "Du handelst mit Überzeugung und Geschwindigkeit. Du siehst Chancen, wo andere Chaos sehen. Dein Risikoappetit ist hoch, aber ohne Disziplin überhandelst du dich oft.",
                                                "Furchtlose Exekution: Während andere noch zögern, sind Sie bereits im Profit.\nChaos-Kompetenz: Sie blühen auf, wenn Märkte schnell und volatil sind – hier machen Sie Ihr Geld.\nMentales Reset: Sie nehmen Verluste nicht persönlich und sind sofort bereit für die nächste Chance.\nSkalierbarkeit: Sie haben keine Angst vor großen Positionsgrößen, wenn es läuft.",
                                                "Overtrading: Sie wissen oft nicht, wann Schluss ist, und geben Tagesgewinne abends wieder ab.\nRache-Trading (Tilt): Ein Verlust triggert den sofortigen, aggressiven Drang, das Geld zurückzuholen.\nLangeweile-Intoleranz: In ruhigen Märkten erzwingen Sie Trades, die nicht da sind, nur um 'im Spiel' zu sein.\nBlindes Vertrauen: Sie verwechseln oft einen Bullrun mit eigenem Genie.",
                                                "Setzen Sie ein technisches Tages-Verlust-Limit bei Ihrem Broker (Hard Stop).\nNutzen Sie Limit-Orders statt Market-Orders, um Ihre Impulsivität zu bremsen.\nRegel: Nach 3 Verlust-Trades in Folge wird der PC sofort ausgeschaltet.\nZiehen Sie Gewinne regelmäßig ab, um sie vor sich selbst zu schützen.");

                                // BLUE: The Disciplined Architect
                                createArchetype(archetypeRepository, ColorType.BLUE, null,
                                                "Der Disziplinierte Architekt",
                                                "Daten schlagen Emotionen.",
                                                "Du rätst nie. Du planst. Deine analytischen Fähigkeiten sind dein Schild, aber Perfektionismus hält dich oft an der Seitenlinie, wenn du einsteigen solltest.",
                                                "Analytische Präzision: Ihre Vorbereitung ist Weltklasse, Sie überlassen nichts dem Zufall.\nRisikokontrolle: Sie wissen vor dem Einstieg auf den Cent genau, was Sie riskieren.\nKonsistenz: Sie halten sich an Ihren Plan, wenn er einmal steht.\nDaten-Driven: Sie lassen sich nicht von Hype oder Panik anstecken.",
                                                "Paralysis by Analysis: Sie suchen den 'perfekten' Trade, den es nicht gibt.\nStarre: Sie tun sich schwer, Ihre Meinung zu ändern, wenn der Markt dreht.\nNachtrauern: Sie ärgern sich tagelang über verpasste Chancen und analysieren sie zu Tode.\nAngst vor Unschärfe: Sie brauchen 100% Bestätigung, aber dann ist der Move oft schon vorbei.",
                                                "Akzeptieren Sie Unschärfe: Ein '80% Setup' ist gut genug für einen Entry.\nAutomatisieren Sie den Einstieg (Buy Stop Orders), um das Zögern zu umgehen.\nFühren Sie ein Journal über verpasste Trades, um die 'Kosten des Zögerns' zu sehen.\nLegen Sie eine maximale Analyse-Zeit fest (z.B. 15 Min), danach müssen Sie entscheiden.");

                                // YELLOW: The Intuitive Artist
                                createArchetype(archetypeRepository, ColorType.YELLOW, null,
                                                "Der Intuitive Künstler",
                                                "Sie spüren den Herzschlag des Marktes.",
                                                "Du hast ein Bauchgefühl für Umkehrungen, die Daten nicht erfassen können. Aber ohne Regeln wird deine Freiheit zum Chaos.",
                                                "Markt-Gespür: Sie erkennen Trendwechsel intuitiv, bevor Indikatoren sie anzeigen.\nFlexibilität: Sie können Ihre Meinung in Sekunden ändern (Long auf Short).\nOut-of-the-Box Thinking: Sie sehen Zusammenhänge, die anderen entgehen.\nFlow-State: Wenn Sie 'in the zone' sind, ist Ihre Trefferquote fast magisch.",
                                                "Mangelnde Struktur: Sie hassen Regeln, Journaling und Routine.\nGambler-Fallacy: Sie verwechseln Glück oft mit Können und erhöhen das Risiko nach Gewinnen zu schnell.\nEmotionalität: Ihre Stimmung schwankt extrem mit Ihrem Kontostand.\nRegelbruch: Sie neigen dazu, Stops zu weitern, weil Sie 'fühlen', dass es noch dreht.",
                                                "Erstellen Sie eine physische Checkliste, die Sie vor JEDEM Klick abhaken müssen.\nTraden Sie niemals aus Langeweile oder für den 'Kick'.\nNutzen Sie fest programmierte Hard-Stops im Broker, keine 'mentalen' Stops.\nVerbot von Trades auf dem Smartphone (zu impulsiv).");

                                // GREEN: The Prudent Guardian
                                createArchetype(archetypeRepository, ColorType.GREEN, null,
                                                "Der Bedachte Bewahrer",
                                                "Kapitalerhalt ist Ihre Religion.",
                                                "Du bist der Fels. Du vermeidest unnötige Risiken um jeden Preis. Dein Überlebensinstinkt ist stark, aber Angst hält dich oft davon ab, Gewinn-Trades einzugehen.",
                                                "Überlebensinstinkt: Sie gehen fast nie pleite (Bust), weil Sie Risiko hassen.\nGeduld: Sie können tagelang an der Seitenlinie warten, bis alles perfekt passt.\nSelektivität: Sie nehmen nur die allerbesten A+ Setups.\nRealismus: Sie fallen nicht auf 'Get Rich Quick' Versprechen herein.",
                                                "Scared Money: Sie schneiden Gewinne viel zu früh ab, aus Angst, dass sie verschwinden.\nHesitation: Sie trauen sich oft nicht, Positionen aufzustocken oder den Trigger zu drücken.\nSchmerz-Vermeidung: Sie nehmen kleine Verluste persönlich und fühlen sich als Versager.\nPerformance-Bremse: Ihr Konto wächst zu langsam, weil Sie Risiko scheuen.",
                                                "Handeln Sie so klein, dass der Verlustbetrag Ihnen emotional absolut egal ist.\nNutzen Sie 'Set & Forget': Einstieg und Stop setzen, dann für 1 Stunde weggehen.\nVerkaufen Sie Teilpositionen schnell, um den Rest stressfrei laufen zu lassen.\nFokussieren Sie sich auf das CRV (Chance), nicht nur auf das Risiko.");

                                // 2. THE 6 HYBRID TYPES (Variable Length Content)

                                // RED + BLUE: The Strategic Hunter
                                createHybridArchetype(archetypeRepository, ColorType.RED, ColorType.BLUE,
                                                "Der Strategische Jäger",
                                                "Kontrollierte Aggression (Der Profi-Typ).",
                                                "Die ultimative Balance. Du hast den Mut abzudrücken (Rot), aber nur wenn das Setup deinem strikten Plan entspricht (Blau). Dein Feind ist das Ignorieren deiner eigenen Regeln.",
                                                "Die Gold-Kombination: Mut zur Lücke (Rot) mit perfektem Plan (Blau).\nSchnelle Adaption: Sie planen wie ein Architekt und exekutieren wie ein Jäger.\nHohes CRV: Sie finden Trades mit hohem Gewinnpotenzial und trauen sich rein.",
                                                "Der innere Konflikt: Wenn es schlecht läuft, wirft der 'Jäger' den Plan des 'Architekten' aus dem Fenster.\nArroganz: Nach einer Gewinnserie denken Sie, Sie brauchen den Plan nicht mehr.\nZerstörungswut: Sie können eine Woche diszipliniertes Trading in 10 Minuten Wut zerstören.",
                                                "Trennen Sie Planung (morgens) und Ausführung (tagsüber) strikt.\nVisualisieren Sie Ihre Regeln vor dem Start ('Mental Rehearsal').\nBei Disziplinverlust: Sofortige 24h Handelspause als unumgängliche Strafe.\nFühren Sie ein Fehler-Journal, nicht nur ein Trade-Journal.");

                                // RED + YELLOW: The Momentum Maverick
                                createHybridArchetype(archetypeRepository, ColorType.RED, ColorType.YELLOW,
                                                "Der Momentum-Maverick",
                                                "Adrenalin ist Ihr Treibstoff.",
                                                "Vollgas, keine Bremse. Du liebst Volatilität und machst schnell Geld, gibst es aber oft genauso schnell wieder ab mangels Struktur.",
                                                "Explosive Performance: Im 'Flow' können Sie Ihr Konto in Tagen verdoppeln.\nVolatilitäts-Junkie: Wo andere Angst haben, sehen Sie Chancen.\nAggressives Pyramidisieren: Sie pressen das Maximum aus Gewinnern heraus.",
                                                "Die große Katastrophe: Sie geben Monatsgewinne oft an einem Tag wieder ab.\nSelbstüberschätzung: Sie halten sich für unbesiegbar und ignorieren Risiken.\nKein Risikomanagement: 'All in' ist für Sie leider eine valide Strategie.\nSucht-Faktor: Sie brauchen den Trade für das Dopamin, nicht für den Profit.",
                                                "Zahlen Sie Gewinne regelmäßig auf Ihr Bankkonto aus ('Real machen'), sonst sind sie weg.\nNutzen Sie Trailing-Stops, um Gewinne automatisch zu sichern.\nHören Sie sofort auf, wenn Sie Ihr Tagesziel erreicht haben ('Winner's Curse').\nSetzen Sie sich ein maximales tägliches Verlustlimit beim Broker.");

                                // RED + GREEN: The Conflicted Striker
                                createHybridArchetype(archetypeRepository, ColorType.RED, ColorType.GREEN,
                                                "Der Zerrissene Angreifer",
                                                "Der ewige Kampf zwischen Gier und Angst.",
                                                "Du willst gewinnen (Rot), hast aber panische Angst zu verlieren (Grün). Du zögerst oft beim Einstieg und jagst dem Trade dann zu spät hinterher.",
                                                "Selektive Aggression: Sie wollen gewinnen, sind aber nicht leichtsinnig.\nHohe Trefferquote: Wenn Sie feuern, ist das Setup meist wirklich gut.\nRealismus: Sie träumen nicht, Sie wollen Ergebnisse.",
                                                "FOMO & Chasing: Erst zögern Sie (Grün), dann rennen Sie dem Kurs hinterher (Rot).\nFrust-Ausstiege: Sie lassen sich oft am Tiefpunkt ausstoppen, weil die Angst übernimmt.\nZick-Zack-Kurs: An einem Tag extrem vorsichtig, am nächsten Tag Harakiri.\nEntry-Blockade: Sie sehen den Trade, aber der Finger klickt nicht.",
                                                "Regel: 'Mein Preis oder gar nicht' (Verbot von Market-Orders beim Hinterherlaufen).\nNutzen Sie Limit-Pullback-Orders für den Einstieg.\nAnalysieren Sie Ihre Einstiege: Waren Sie zu spät?\nHandeln Sie kleiner, um die Angst (Grün) zu beruhigen, damit Sie agieren können (Rot).");

                                // BLUE + YELLOW: The System Visionary
                                createHybridArchetype(archetypeRepository, ColorType.BLUE, ColorType.YELLOW,
                                                "Der System-Visionär",
                                                "Wenn Logik auf Intuition trifft.",
                                                "Du erkennst Muster, die andere übersehen (Gelb) und versuchst sofort, ein System darum zu bauen (Blau). Du bist wahrscheinlich ein großartiger Algo-Trader.",
                                                "Mustererkennung: Sie sehen Struktur im Chaos (Smart Money Concepts).\nSystem-Bau: Sie können Strategien entwickeln, die andere nicht verstehen.\nObjektivität: Sie können Marktphasen sehr nüchtern einschätzen.",
                                                "Über-Optimierung: Sie basteln ständig am System (Curve Fitting) statt zu traden.\nKomplexität: Ihre Charts sind oft voll mit Indikatoren, die sich widersprechen.\nRegel-Hopping: Sie ändern die Regeln mitten im Trade, weil Sie 'etwas gesehen haben'.\nSuche nach dem Heiligen Gral: Sie glauben, es gibt eine Strategie ohne Verluste.",
                                                "Verbot von System-Hopping: Eine Strategie muss 20 Trades lang gehandelt werden.\nKeine Regeländerungen während der Markt offen ist.\nVertrauen Sie Ihrem Backtest mehr als Ihrem Bauchgefühl im Moment.\nLöschen Sie alle Indikatoren, die Sie nicht zwingend brauchen.");

                                // BLUE + GREEN: The Conservative Analyst
                                createHybridArchetype(archetypeRepository, ColorType.BLUE, ColorType.GREEN,
                                                "Der Konservative Analyst",
                                                "Sicherheit zuerst, Profit später.",
                                                "Du analysierst alles zu Tode. Du verlierst selten Geld, machst aber selten große Gewinne, weil du auf 'perfekte' Sicherheit wartest.",
                                                "Beständigkeit: Ihr Konto zeigt selten große Drawdowns.\nFehlerfreiheit: Sie machen fast keine dummen Flüchtigkeitsfehler.\nRuhe: Sie lassen sich vom Marktlärm nicht stressen.\nKapitalschutz: Sie sind der Meister der Defensive.",
                                                "Ertrags-Armut: Sie gewinnen oft, aber zu wenig, um davon zu leben.\nPerfektions-Falle: Sie warten auf Bestätigungen, bis der Move vorbei ist.\nRisiko-Scheu: Sie trauen sich nicht, Größe zu handeln, auch wenn das Setup A+ ist.\nLangeweile: Ihr Trading ist so sicher, dass Sie manchmal das Interesse verlieren.",
                                                "Lassen Sie Trades länger laufen (Ziel erweitern), auch wenn es schmerzt.\nErhöhen Sie schrittweise Ihr Risiko pro Trade (z.B. von 0.5% auf 1%).\nFokussieren Sie sich auf das 'Reward' im Risk/Reward, nicht nur auf das Risk.\nZwingen Sie sich, bei A+ Setups aggressiver zu sein.");

                                // YELLOW + GREEN: The Flow Guardian
                                createHybridArchetype(archetypeRepository, ColorType.YELLOW, ColorType.GREEN,
                                                "Der Flow-Wächter",
                                                "Hoffnung ist keine Strategie.",
                                                "Du verlässt dich auf Intuition, sehnst dich aber nach Sicherheit. Du hältst oft an Verlust-Trades fest in der Hoffnung, dass sie drehen, anstatt sie zu cutten.",
                                                "Gefahren-Instinkt: Ihr Bauchgefühl warnt Sie oft vor Verlusten.\nKreative Absicherung: Sie finden Wege, Trades abzusichern (Hedging).\nEmpathie: Sie spüren die Schmerzen der anderen Marktteilnehmer.",
                                                "Hoffnungs-Trading: Sie realisieren Verluste nicht, weil Sie 'fühlen', dass es dreht.\nEinfrieren: In Stresssituationen tun Sie gar nichts (Deer in Headlights).\nAbhängigkeit: Sie brauchen Bestätigung von außen (Gurus, News), bevor Sie handeln.\nVerlust-Aversion: Ein Verlust fühlt sich für Sie 10x schlimmer an als ein Gewinn.",
                                                "Hard Stop Loss ist absolute Pflicht – ohne Ausnahme.\nWenn Sie das Wort 'hoffen' denken, müssen Sie sofort schließen.\nDefinieren Sie den Ausstieg schriftlich VOR dem Einstieg.\nTraden Sie keine News-Events, das ist zu viel Stress für Ihren Typ.");

                                System.out.println("Archetypen erfolgreich angelegt (16 Profile).");
                        }

                        if (questionRepository.count() == 0) {
                                // Teil 1: Die Basis-Kalibrierung (Allgemeine Persönlichkeit)

                                // Q1
                                Question q1 = new Question(
                                                "Wie gehst du im Alltag an neue Herausforderungen oder Projekte heran?",
                                                "BASIS", 1);
                                q1.addOption(new AnswerOption("Ich lege einfach los. Pläne entstehen beim Machen.",
                                                ColorType.YELLOW));
                                q1.addOption(new AnswerOption(
                                                "Ich analysiere erst die Fakten. Ich will Risiken minimieren.",
                                                ColorType.BLUE));
                                q1.addOption(new AnswerOption(
                                                "Ich übernehme die Führung. Ich setze mir ein klares Ziel.",
                                                ColorType.RED));
                                q1.addOption(new AnswerOption("Ich greife auf Bewährtes zurück. Schritt für Schritt.",
                                                ColorType.GREEN));
                                questionRepository.save(q1);

                                // Q2
                                Question q2 = new Question("Was stört dich in einer Arbeitsumgebung am meisten?",
                                                "BASIS", 2);
                                q2.addOption(new AnswerOption(
                                                "Routine und Langeweile. Wenn jeden Tag alles gleich ist.",
                                                ColorType.YELLOW));
                                q2.addOption(new AnswerOption("Chaos und Ungenauigkeit. Wenn Regeln fehlen.",
                                                ColorType.BLUE));
                                q2.addOption(new AnswerOption(
                                                "Stillstand und Ineffizienz. Wenn Dinge unnötig lange dauern.",
                                                ColorType.RED));
                                q2.addOption(new AnswerOption(
                                                "Plötzliche Veränderungen und Druck. Wenn ich gehetzt werde.",
                                                ColorType.GREEN));
                                questionRepository.save(q2);

                                // Teil 2: Das Trading-Verhalten (Die Druck-Situation)

                                // Q3
                                Question q3 = new Question(
                                                "Reaktion auf einen Verlust (Der Tilt-Test) - Szenario: Du wurdest ausgestoppt.",
                                                "TRADING", 3);
                                q3.addOption(new AnswerOption(
                                                "Re-Entry suchen. Ich sehe das als Bestätigung meiner Analyse.",
                                                ColorType.RED));
                                q3.addOption(new AnswerOption("Akzeptanz. Ich verbuche es als Wahrscheinlichkeit.",
                                                ColorType.BLUE));
                                q3.addOption(new AnswerOption("Ablenkung. Ich merke, wie ich den Fokus verliere.",
                                                ColorType.YELLOW));
                                q3.addOption(new AnswerOption("Vorsicht. Ich halte mich eher zurück.",
                                                ColorType.GREEN));
                                questionRepository.save(q3);

                                // Q4
                                Question q4 = new Question(
                                                "Der Einstieg (Der Execution-Test) - Szenario: Checkliste zu 80% erfüllt.",
                                                "TRADING", 4);
                                q4.addOption(new AnswerOption("Intuition. Ich vertraue meiner Erfahrung.",
                                                ColorType.YELLOW));
                                q4.addOption(new AnswerOption("Disziplin. Ohne 100% Signal gibt es keinen Trade.",
                                                ColorType.BLUE));
                                q4.addOption(new AnswerOption("Sicherheit. Ich warte lieber ab.", ColorType.GREEN));
                                q4.addOption(new AnswerOption(
                                                "Skalieren. Ich gehe mit einer kleinen Test-Position rein.",
                                                ColorType.RED));
                                questionRepository.save(q4);

                                // Q5
                                Question q5 = new Question(
                                                "Gewinn-Management (Der Gier-Test) - Szenario: Trade im Plus, stockt.",
                                                "TRADING", 5);
                                q5.addOption(new AnswerOption("Sichern. Ich realisiere den Gewinn jetzt.",
                                                ColorType.GREEN));
                                q5.addOption(new AnswerOption("Durchhalten. Mein Ziel ist mein Ziel.", ColorType.RED));
                                q5.addOption(new AnswerOption("Risiko rausnehmen. Stop Loss auf Break-Even.",
                                                ColorType.BLUE));
                                q5.addOption(new AnswerOption("Überprüfen. Ich werde unsicher und checke News.",
                                                ColorType.YELLOW));
                                questionRepository.save(q5);

                                // Q6
                                Question q6 = new Question(
                                                "Umgang mit Verlustserien (Der Strategie-Check) - Szenario: Eine Woche nur Minus.",
                                                "TRADING", 6);
                                q6.addOption(new AnswerOption("System-Check. Ich muss meine Strategie anpassen.",
                                                ColorType.YELLOW));
                                q6.addOption(new AnswerOption("Daten-Analyse. Ich muss meine Performance-Daten prüfen.",
                                                ColorType.BLUE));
                                q6.addOption(new AnswerOption("Selbst-Disziplin. Ich muss härter arbeiten.",
                                                ColorType.RED));
                                q6.addOption(new AnswerOption("Zweifel. Ich reduziere das Risiko massiv.",
                                                ColorType.GREEN));
                                questionRepository.save(q6);

                                // Q7
                                Question q7 = new Question(
                                                "Dein größtes Hindernis (Die Ehrlichkeit) - Was hindert dich am meisten?",
                                                "TRADING", 7);
                                q7.addOption(new AnswerOption("Perfektionismus. Ich warte zu lange auf Bestätigung.",
                                                ColorType.BLUE));
                                q7.addOption(new AnswerOption("Maximierung. Ich gebe Gewinne oft wieder ab.",
                                                ColorType.RED));
                                q7.addOption(new AnswerOption("Aktionsdrang. Ich lasse mich verleiten.",
                                                ColorType.YELLOW));
                                q7.addOption(new AnswerOption(
                                                "Verlustangst. Ich tue mich schwer, Verluste zu realisieren.",
                                                ColorType.GREEN));
                                questionRepository.save(q7);

                                System.out.println("Quiz-Daten erfolgreich angelegt (7 Fragen).");
                        }
                };
        }

        private void createArchetype(ArchetypeRepository repository, ColorType primary, ColorType secondary,
                        String name, String headline, String description, String superpower,
                        String weakness, String advice) {
                repository.save(new Archetype(name, headline, description, superpower, weakness, advice, primary,
                                secondary));
        }

        private void createHybridArchetype(ArchetypeRepository repository, ColorType primary, ColorType secondary,
                        String name, String headline, String description, String superpower,
                        String weakness, String advice) {
                // Save both combinations
                createArchetype(repository, primary, secondary, name, headline, description, superpower, weakness,
                                advice);
                createArchetype(repository, secondary, primary, name, headline, description, superpower, weakness,
                                advice);
        }
}
