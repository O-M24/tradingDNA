"use client"

import Link from "next/link"
import { ArrowRight, TrendingUp, Brain, Shield, Zap } from "lucide-react"
import { DnaHelix } from "@/components/dna-helix"

const archetypeCards = [
  {
    icon: Zap,
    title: "The Hunter",
    desc: "Aggressiv, momentum-getrieben",
    color: "text-hunter",
    border: "border-hunter/20",
    bg: "bg-hunter/5",
  },
  {
    icon: Brain,
    title: "The Architect",
    desc: "Analytisch, daten-getrieben",
    color: "text-architect",
    border: "border-architect/20",
    bg: "bg-architect/5",
  },
  {
    icon: TrendingUp,
    title: "The Artist",
    desc: "Intuitiv, muster-getrieben",
    color: "text-artist",
    border: "border-artist/20",
    bg: "bg-artist/5",
  },
  {
    icon: Shield,
    title: "The Guardian",
    desc: "Risikoavers, erhaltungs-getrieben",
    color: "text-guardian",
    border: "border-guardian/20",
    bg: "bg-guardian/5",
  },
]

export function HeroSection() {
  return (
    <section className="relative flex min-h-screen flex-col items-center justify-center overflow-hidden px-6 pt-20">
      {/* Background gradient orbs */}
      <div className="pointer-events-none absolute inset-0 overflow-hidden">
        <div className="absolute -left-32 -top-32 h-96 w-96 rounded-full bg-primary/5 blur-3xl" />
        <div className="absolute -bottom-32 -right-32 h-96 w-96 rounded-full bg-hunter/5 blur-3xl" />
      </div>

      <div className="relative mx-auto flex w-full max-w-7xl flex-col items-center gap-16 lg:flex-row lg:items-center lg:justify-between">
        {/* Left content */}
        <div className="flex max-w-xl flex-col items-center text-center lg:items-start lg:text-left">
          <div className="mb-6 inline-flex items-center gap-2 rounded-full border border-border bg-secondary/50 px-4 py-1.5 text-sm text-muted-foreground">
            <span className="h-2 w-2 rounded-full bg-guardian animate-pulse" />
            7 Fragen, um Ihre Trading-Psychologie aufzudecken
          </div>

          <h1 className="text-balance text-4xl font-bold leading-tight tracking-tight text-foreground md:text-5xl lg:text-6xl">
            Entdecken Sie Ihre{" "}
            <span className="bg-gradient-to-r from-hunter via-architect to-artist bg-clip-text text-transparent">
              Trader DNA
            </span>
            .
          </h1>

          <p className="mt-6 max-w-lg text-pretty text-lg leading-relaxed text-muted-foreground">
            Beherrschen Sie Ihre Psychologie. Verstehen Sie Ihre Instinkte. Jeder Trader hat
            einen einzigartigen Archetyp, der seine Entscheidungen prägt. Finden Sie Ihren in unter
            3 Minuten.
          </p>

          <div className="mt-8 flex flex-col gap-4 sm:flex-row">
            <Link
              href="/quiz"
              className="group inline-flex items-center justify-center gap-2 rounded-lg bg-primary px-8 py-3.5 text-sm font-semibold text-primary-foreground transition-all hover:brightness-110 glow-blue"
            >
              Analyse starten
              <ArrowRight className="h-4 w-4 transition-transform group-hover:translate-x-1" />
            </Link>
            <Link
              href="/results"
              className="inline-flex items-center justify-center gap-2 rounded-lg border border-border bg-secondary/50 px-8 py-3.5 text-sm font-medium text-foreground transition-colors hover:bg-secondary"
            >
              Beispielergebnisse ansehen
            </Link>
          </div>
        </div>

        {/* Right visual - DNA Helix */}
        <div className="relative h-[400px] w-full max-w-md lg:h-[500px]">
          <div className="absolute inset-0 rounded-2xl">
            <DnaHelix />
          </div>
        </div>
      </div>

      {/* Archetype cards */}
      <div className="relative mt-16 w-full max-w-5xl pb-20">
        <h2 className="mb-8 text-center text-sm font-medium uppercase tracking-widest text-muted-foreground">
          Vier Archetypen
        </h2>
        <div className="grid grid-cols-2 gap-4 lg:grid-cols-4">
          {archetypeCards.map((card) => (
            <div
              key={card.title}
              className={`glass flex flex-col items-center gap-3 rounded-xl p-6 text-center transition-all hover:scale-[1.02] ${card.border}`}
            >
              <div className={`rounded-lg ${card.bg} p-2.5`}>
                <card.icon className={`h-5 w-5 ${card.color}`} />
              </div>
              <h3 className={`text-sm font-semibold ${card.color}`}>
                {card.title}
              </h3>
              <p className="text-xs leading-relaxed text-muted-foreground">
                {card.desc}
              </p>
            </div>
          ))}
        </div>
      </div>
    </section>
  )
}
