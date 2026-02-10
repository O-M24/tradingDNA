"use client"

import { useState, useCallback, useEffect } from "react"
import { useRouter } from "next/navigation"
import { ArrowLeft, Activity } from "lucide-react"
import Link from "next/link"
import { api } from "@/lib/api"
import { toast } from "sonner"


export function QuizFlow() {
  const router = useRouter()
  const [questions, setQuestions] = useState<any[]>([])
  const [currentQuestion, setCurrentQuestion] = useState(0)
  const [answers, setAnswers] = useState<Record<number, number>>({})
  const [isTransitioning, setIsTransitioning] = useState(false)
  const [selectedOption, setSelectedOption] = useState<number | null>(null)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    const token = localStorage.getItem("token");
    if (!token) {
      toast.error("Bitte melden Sie sich an, um das Quiz zu starten.");
      router.push("/login");
      return;
    }

    const fetchQuestions = async () => {
      try {
        const data = await api.getQuestions()
        setQuestions(data)
      } catch (error) {
        console.error(error);
        toast.error("Fehler beim Laden der Fragen. Bitte melden Sie sich erneut an.");
        // If unauthorized, api/fetch might throw. Ideally check error status if possible, 
        // but for now redirecting on fetch failure is safer if we assume auth issue.
        // Or just let user stay on screen with error? No, redirect is better.
        router.push("/login");
      } finally {
        setLoading(false)
      }
    }
    fetchQuestions()
  }, [router])

  const question = questions[currentQuestion]
  const progress = ((currentQuestion + 1) / questions.length) * 100

  // Check if current question is answered
  const isCurrentAnswered = question && answers[question.id] !== undefined;

  const handleSelect = useCallback(
    (answerId: number, questionId: number) => {
      if (isTransitioning) return

      setSelectedOption(answerId)
      const newAnswers = { ...answers, [questionId]: answerId }
      setAnswers(newAnswers)

      setIsTransitioning(true)

      setTimeout(() => {
        if (currentQuestion < questions.length - 1) {
          setCurrentQuestion((prev) => prev + 1)
          setSelectedOption(null)
          setIsTransitioning(false)
        } else {
          submitQuiz(newAnswers)
        }
      }, 400)
    },
    [answers, currentQuestion, isTransitioning, questions.length]
  )

  const handleNext = () => {
    if (currentQuestion < questions.length - 1) {
      setCurrentQuestion(prev => prev + 1)
      setSelectedOption(null)
    } else if (Object.keys(answers).length === questions.length) {
      submitQuiz(answers)
    }
  }

  const handleBack = () => {
    if (currentQuestion > 0) {
      setCurrentQuestion(prev => prev - 1)
      setSelectedOption(null)
    }
  }

  const submitQuiz = async (finalAnswers: Record<number, number>) => {
    try {
      setLoading(true);
      const response = await api.submitAssessment(finalAnswers);
      // response contains: archetypeName, scores, etc.
      // Map scores (RED/BLUE/GREEN/YELLOW) to query params (hunter/architect/guardian/artist)

      const scores = response.scores || {};

      // Map primary color to archetype key
      const colorToArchetype: Record<string, string> = {
        "RED": "hunter",
        "BLUE": "architect",
        "YELLOW": "artist",
        "GREEN": "guardian"
      };

      // Use primaryColor from response, fallback to hunter
      const archetypeKey = response.primaryColor && colorToArchetype[response.primaryColor]
        ? colorToArchetype[response.primaryColor]
        : "hunter";

      const queryParams = new URLSearchParams({
        archetype: archetypeKey,
        title: response.archetypeName,
        description: response.description,
        superpower: response.superpower || "",
        weakness: response.weakness || "",
        advice: response.advice || "",
        secondaryColor: response.secondaryColor || "",
        hunter: (scores.RED || 0).toString(),
        architect: (scores.BLUE || 0).toString(),
        artist: (scores.YELLOW || 0).toString(),
        guardian: (scores.GREEN || 0).toString(),
      });

      router.push(`/results?${queryParams.toString()}`);
    } catch (e) {
      toast.error("Fehler beim Senden der Antworten.");
      setLoading(false);
    }
  }

  if (loading) return <div className="flex h-screen items-center justify-center">Laden...</div>
  if (!question) return <div className="flex h-screen items-center justify-center">Keine Fragen gefunden.</div>

  const currentAnswerId = answers[question.id];

  return (
    <div className="flex min-h-screen flex-col">
      {/* Top bar */}
      <div className="fixed top-0 left-0 right-0 z-50 glass">
        <div className="mx-auto flex max-w-3xl items-center justify-between px-6 py-4">
          <Link href="/" className="flex items-center gap-2 text-muted-foreground transition-colors hover:text-foreground">
            <ArrowLeft className="h-4 w-4" />
            <span className="text-sm">Beenden</span>
          </Link>
          <div className="flex items-center gap-2">
            <Activity className="h-4 w-4 text-primary" />
            <span className="text-sm font-medium text-foreground">
              Trader<span className="text-primary">DNA</span>
            </span>
          </div>
          <span className="text-sm font-mono text-muted-foreground">
            {currentQuestion + 1}/{questions.length}
          </span>
        </div>
        {/* Progress bar */}
        <div className="h-0.5 w-full bg-secondary">
          <div
            className="h-full bg-primary transition-all duration-500 ease-out"
            style={{ width: `${progress}%` }}
          />
        </div>
      </div>

      {/* Question area */}
      <div className="flex flex-1 flex-col items-center justify-center px-6 pt-24 pb-12">
        <div
          className={`w-full max-w-2xl transition-all duration-300 ${isTransitioning
            ? "translate-y-4 opacity-0"
            : "translate-y-0 opacity-100"
            }`}
        >
          {/* Question text */}
          <h2 className="mb-10 text-center text-balance text-xl font-semibold leading-relaxed text-foreground md:text-2xl">
            {question.text}
          </h2>

          {/* Option cards */}
          <div className="flex flex-col gap-3">
            {question.options.map((option: any) => {
              const isSelected = selectedOption === option.id || currentAnswerId === option.id;

              return (
                <button
                  key={option.id}
                  type="button"
                  onClick={() => handleSelect(option.id, question.id)}
                  disabled={isTransitioning}
                  className={`glass flex items-start gap-4 rounded-xl p-5 text-left transition-all duration-200 ${isSelected
                    ? "border-primary/60 bg-primary/10"
                    : "border-border/50 hover:border-primary/50 hover:bg-primary/5"
                    } ${isTransitioning && !isSelected ? "opacity-40" : ""}`}
                >
                  <div
                    className={`flex h-8 w-8 shrink-0 items-center justify-center rounded-lg text-xs font-bold ${isSelected
                      ? "bg-primary/20 text-primary"
                      : "bg-secondary text-muted-foreground"
                      }`}
                  >
                    {/* Just use A/B/C/D based on index if not present in text */}

                  </div>
                  <span className="text-sm leading-relaxed text-foreground md:text-base">
                    {option.text}
                  </span>
                </button>
              )
            })}
          </div>

          {/* Navigation Buttons */}
          <div className="mt-8 flex justify-between">
            <button
              onClick={handleBack}
              disabled={currentQuestion === 0 || isTransitioning}
              className="px-4 py-2 text-sm font-medium text-muted-foreground hover:text-foreground disabled:opacity-50 transition-colors"
            >
              Zurück
            </button>

            {isCurrentAnswered && currentQuestion < questions.length - 1 && (
              <button
                onClick={handleNext}
                disabled={isTransitioning}
                className="px-4 py-2 text-sm font-medium text-primary hover:text-primary/80 transition-colors"
              >
                Weiter
              </button>
            )}
          </div>

        </div>
      </div>
    </div>
  )
}
