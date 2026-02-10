import type { Metadata } from "next"
import { Suspense } from "react"
import { ResultsDashboard } from "@/components/results-dashboard"

export const metadata: Metadata = {
  title: "Your Results - Trader DNA",
  description: "Discover your unique trading archetype and psychology profile.",
}

export default function ResultsPage() {
  return (
    <Suspense
      fallback={
        <div className="flex min-h-screen items-center justify-center">
          <div className="h-8 w-8 animate-spin rounded-full border-2 border-primary border-t-transparent" />
        </div>
      }
    >
      <ResultsDashboard />
    </Suspense>
  )
}
