"use client"

import { useSearchParams } from "next/navigation"
import Link from "next/link"
import {
  Zap,
  AlertTriangle,
  Lightbulb,
  ArrowRight,
  RotateCcw,
  Share2,
} from "lucide-react"
import { archetypes } from "@/lib/quiz-data"
import { ArchetypeRadar } from "@/components/archetype-radar"
import { Navbar } from "@/components/navbar"
import { Footer } from "@/components/footer"

export function ResultsDashboard() {
  const searchParams = useSearchParams()

  const archetypeKey = searchParams.get("archetype") || "hunter"
  const dynamicTitle = searchParams.get("title")
  const dynamicDescription = searchParams.get("description")

  const scores = {
    hunter: Number(searchParams.get("hunter")) || 2,
    architect: Number(searchParams.get("architect")) || 3,
    artist: Number(searchParams.get("artist")) || 1,
    guardian: Number(searchParams.get("guardian")) || 1,
  }

  const baseArchetype = archetypes[archetypeKey] || archetypes.hunter

  /* New: Parse dynamic fields if present */
  const superpowerParam = searchParams.get("superpower");
  const weaknessParam = searchParams.get("weakness");
  const adviceParam = searchParams.get("advice");

  // Helper to parse newline-separated lists
  const parseList = (text: string | null, fallback: string | string[]) => {
    if (!text) return Array.isArray(fallback) ? fallback : [fallback];
    return text.split("\n").filter(line => line.trim().length > 0);
  };

  const superpowerList = parseList(superpowerParam, [baseArchetype.superpower, baseArchetype.superpowerDesc].filter(Boolean));
  const weaknessList = parseList(weaknessParam, [baseArchetype.fatalFlaw, baseArchetype.fatalFlawDesc].filter(Boolean));

  // Helper to parse advice list
  const adviceList = parseList(adviceParam, baseArchetype.advice);

  const archetype = {
    ...baseArchetype,
    title: dynamicTitle || baseArchetype.title,
    description: dynamicDescription || baseArchetype.description,
    superpower: superpowerList,
    fatalFlaw: weaknessList,
    advice: adviceList
  }
  const total = scores.hunter + scores.architect + scores.artist + scores.guardian

  const percentages = {
    hunter: total > 0 ? Math.round((scores.hunter / total) * 100) : 25,
    architect: total > 0 ? Math.round((scores.architect / total) * 100) : 25,
    artist: total > 0 ? Math.round((scores.artist / total) * 100) : 25,
    guardian: total > 0 ? Math.round((scores.guardian / total) * 100) : 25,
  }

  const barData = [
    { key: "hunter", label: "Hunter", pct: percentages.hunter, color: "bg-hunter" },
    { key: "architect", label: "Architect", pct: percentages.architect, color: "bg-architect" },
    { key: "artist", label: "Artist", pct: percentages.artist, color: "bg-artist" },
    { key: "guardian", label: "Guardian", pct: percentages.guardian, color: "bg-guardian" },
  ]

  /* Helper for color mapping */
  const colorMap: Record<string, string> = {
    RED: "hsl(0, 90%, 60%)",
    BLUE: "hsl(217, 91%, 60%)",
    YELLOW: "hsl(45, 100%, 60%)",
    GREEN: "hsl(142, 71%, 45%)",
  };

  const secondaryColorEnum = searchParams.get("secondaryColor");
  const hasSecondary = !!secondaryColorEnum;

  // Primary color comes from archetype.color (which is HSL string)
  // Secondary color comes from Enum -> HSL map
  const primaryColorValue = archetype.color;
  const secondaryColorValue = secondaryColorEnum ? colorMap[secondaryColorEnum] : null;

  // Custom style for the border
  const borderStyle = hasSecondary && secondaryColorValue
    ? {
      borderColor: `${primaryColorValue} ${secondaryColorValue} ${secondaryColorValue} ${primaryColorValue}`,
      borderWidth: "1px",
      borderStyle: "solid",
      boxShadow: `
        -2px -2px 20px ${primaryColorValue.replace("hsl", "hsla").replace(")", ", 0.3)")}, 
        2px 2px 20px ${secondaryColorValue.replace("hsl", "hsla").replace(")", ", 0.3)")},
        -5px -5px 60px ${primaryColorValue.replace("hsl", "hsla").replace(")", ", 0.1)")},
        5px 5px 60px ${secondaryColorValue.replace("hsl", "hsla").replace(")", ", 0.1)")}
      `
    }
    : {}; // Default style provided by classes

  return (
    <div className="min-h-screen">
      <Navbar />

      <main className="mx-auto max-w-6xl px-6 pt-28 pb-16">
        {/* Header */}
        <div className="mb-12 text-center">
          <p className="mb-3 text-sm font-medium uppercase tracking-widest text-muted-foreground">
            Ihr Archetyp
          </p>
          <h1
            className={`text-balance text-3xl font-bold md:text-5xl ${archetype.colorClass}`}
            style={hasSecondary && secondaryColorValue ? {
              backgroundImage: `linear-gradient(to right, ${primaryColorValue}, ${secondaryColorValue})`,
              WebkitBackgroundClip: 'text',
              WebkitTextFillColor: 'transparent',
              color: 'transparent' // Fallback
            } : {}}
          >
            {archetype.title}
          </h1>
          <p className="mx-auto mt-4 max-w-2xl text-pretty leading-relaxed text-muted-foreground">
            {archetype.description}
          </p>
        </div>

        {/* Main grid */}
        <div className="grid gap-6 lg:grid-cols-5">
          {/* Radar chart card */}
          <div
            className={`glass rounded-2xl p-6 lg:col-span-3 ${!hasSecondary ? archetype.glowClass : ''}`}
            style={borderStyle}
          >
            <h2 className="mb-1 text-lg font-semibold text-foreground">
              Psychologie-Profil
            </h2>
            <p className="mb-4 text-sm text-muted-foreground">
              Ihre Balance über die vier Trading-Archetypen hinweg
            </p>
            <ArchetypeRadar scores={scores} />
          </div>

          {/* Score breakdown */}
          <div className="glass flex flex-col gap-6 rounded-2xl p-6 lg:col-span-2">
            <div>
              <h2 className="mb-1 text-lg font-semibold text-foreground">
                Ergebnisaufschlüsselung
              </h2>
              <p className="text-sm text-muted-foreground">
                Verteilung Ihrer Antworten
              </p>
            </div>
            <div className="flex flex-col gap-4">
              {barData.map((item) => (
                <div key={item.key} className="flex flex-col gap-1.5">
                  <div className="flex items-center justify-between">
                    <span className="text-sm font-medium text-foreground">
                      {item.label}
                    </span>
                    <span className="text-sm font-mono text-muted-foreground">
                      {item.pct}%
                    </span>
                  </div>
                  <div className="h-2 w-full overflow-hidden rounded-full bg-secondary">
                    <div
                      className={`h-full rounded-full ${item.color} transition-all duration-700`}
                      style={{ width: `${item.pct}%` }}
                    />
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>

        {/* Analysis Cards */}
        <div className="mt-6 grid gap-6 md:grid-cols-2 lg:grid-cols-3">
          {/* Superpower Card */}
          <div className="glass rounded-2xl p-6">
            <div className="mb-4 flex items-center gap-3">
              <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-guardian/10">
                <Zap className="h-5 w-5 text-guardian" />
              </div>
              <div>
                <h3 className="text-sm font-semibold text-foreground">
                  Ihre Superkraft
                </h3>
              </div>
            </div>
            <ul className="flex flex-col gap-2.5">
              {(archetype.superpower as unknown as string[]).map((item, i) => (
                <li key={i} className="flex items-start gap-2 text-sm leading-relaxed text-muted-foreground">
                  <span className="mt-1.5 h-1.5 w-1.5 shrink-0 rounded-full bg-guardian" />
                  {item}
                </li>
              ))}
            </ul>
          </div>

          {/* Fatal Flaw Card */}
          <div className="glass rounded-2xl p-6">
            <div className="mb-4 flex items-center gap-3">
              <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-hunter/10">
                <AlertTriangle className="h-5 w-5 text-hunter" />
              </div>
              <div>
                <h3 className="text-sm font-semibold text-foreground">
                  Ihre größte Schwäche
                </h3>
              </div>
            </div>
            <ul className="flex flex-col gap-2.5">
              {(archetype.fatalFlaw as unknown as string[]).map((item, i) => (
                <li key={i} className="flex items-start gap-2 text-sm leading-relaxed text-muted-foreground">
                  <span className="mt-1.5 h-1.5 w-1.5 shrink-0 rounded-full bg-hunter" />
                  {item}
                </li>
              ))}
            </ul>
          </div>

          {/* Actionable Advice Card */}
          <div className="glass rounded-2xl p-6 md:col-span-2 lg:col-span-1">
            <div className="mb-4 flex items-center gap-3">
              <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-artist/10">
                <Lightbulb className="h-5 w-5 text-artist" />
              </div>
              <div>
                <h3 className="text-sm font-semibold text-foreground">
                  Handlungsempfehlungen
                </h3>
                <p className="text-xs text-muted-foreground">
                  Schritte zur Verbesserung Ihres Tradings
                </p>
              </div>
            </div>
            <ul className="flex flex-col gap-2.5">
              {archetype.advice.map((tip, i) => (
                <li
                  key={i}
                  className="flex items-start gap-2 text-sm leading-relaxed text-muted-foreground"
                >
                  <span className="mt-1 flex h-5 w-5 shrink-0 items-center justify-center rounded bg-secondary text-xs font-mono font-semibold text-foreground">
                    {i + 1}
                  </span>
                  {tip}
                </li>
              ))}
            </ul>
          </div>
        </div>

        {/* Actions */}
        <div className="mt-10 flex flex-col items-center justify-center gap-4 sm:flex-row">
          <Link
            href="/quiz"
            className="inline-flex items-center gap-2 rounded-lg border border-border bg-secondary/50 px-6 py-3 text-sm font-medium text-foreground transition-colors hover:bg-secondary"
          >
            <RotateCcw className="h-4 w-4" />
            Quiz wiederholen
          </Link>

        </div>
      </main>

      <Footer />
    </div>
  )
}
