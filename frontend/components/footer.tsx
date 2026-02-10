import { Activity } from "lucide-react"

export function Footer() {
  return (
    <footer className="border-t border-border bg-secondary/30 px-6 py-8">
      <div className="mx-auto flex max-w-7xl flex-col items-center justify-between gap-4 sm:flex-row">
        <div className="flex items-center gap-2">
          <Activity className="h-4 w-4 text-primary" />
          <span className="text-sm font-medium text-foreground">
            Trader<span className="text-primary">DNA</span>
          </span>
        </div>
        <p className="text-xs text-muted-foreground">
          Trading-Psychologie-Analyse zur Selbstverbesserung. Keine Finanzberatung.
        </p>
      </div>
    </footer>
  )
}
