import type { Metadata } from "next"
import { QuizFlow } from "@/components/quiz-flow"

export const metadata: Metadata = {
  title: "Take the Quiz - Trader DNA",
  description: "Answer 7 questions to discover your unique trading archetype.",
}

export default function QuizPage() {
  return <QuizFlow />
}
