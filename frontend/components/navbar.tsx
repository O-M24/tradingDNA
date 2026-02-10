"use client"

import Link from "next/link"

import { Activity, User } from "lucide-react"
import { Button } from "@/components/ui/button"
import { useEffect, useState } from "react"
import { useRouter } from "next/navigation"
import { toast } from "sonner"
import { api } from "@/lib/api"

export function Navbar() {
  const router = useRouter()
  const [isLoading, setIsLoading] = useState(false)
  const [isLoggedIn, setIsLoggedIn] = useState(false)

  useEffect(() => {
    // Check initial auth state
    const token = localStorage.getItem("token")
    setIsLoggedIn(!!token)

    // Listen for storage events (in case login/logout happens in another tab or component)
    const handleStorageChange = () => {
      const token = localStorage.getItem("token")
      setIsLoggedIn(!!token)
    }

    window.addEventListener("storage", handleStorageChange)

    // Custom event for same-tab updates (since storage event doesn't fire for same tab)
    window.addEventListener("auth-change", handleStorageChange)

    return () => {
      window.removeEventListener("storage", handleStorageChange)
      window.removeEventListener("auth-change", handleStorageChange)
    }
  }, [])

  const handleLogout = () => {
    localStorage.removeItem("token")
    setIsLoggedIn(false)
    window.dispatchEvent(new Event("auth-change")) // Notify other components
    toast.success("Erfolgreich abgemeldet")
    router.push("/")
  }

  const handleProfileClick = async () => {
    setIsLoading(true);
    try {
      const result = await api.getLatestResult();
      if (result) {
        // Map Primary Color to Archetype Key
        const colorToArchetype: Record<string, string> = {
          RED: 'hunter',
          BLUE: 'architect',
          YELLOW: 'artist',
          GREEN: 'guardian'
        };
        const archetypeKey = colorToArchetype[result.primaryType] || 'hunter';

        // Construct URL params
        const params = new URLSearchParams();
        params.set("archetype", archetypeKey);
        params.set("title", result.archetypeName);
        params.set("description", result.description);
        params.set("superpower", result.superpower);
        params.set("weakness", result.weakness);
        if (result.advice) {
          params.set("advice", result.advice);
        }

        // Add scores
        if (result.scores) {
          if (result.scores.RED) params.set("hunter", result.scores.RED);
          if (result.scores.BLUE) params.set("architect", result.scores.BLUE);
          if (result.scores.YELLOW) params.set("artist", result.scores.YELLOW);
          if (result.scores.GREEN) params.set("guardian", result.scores.GREEN);
        }

        if (result.secondaryType) {
          params.set("secondaryColor", result.secondaryType);
        }

        router.push(`/results?${params.toString()}`);
      } else {
        toast.info("Sie haben das Quiz noch nicht gemacht. Starten Sie jetzt!", {
          action: {
            label: "Zum Quiz",
            onClick: () => router.push("/quiz")
          }
        });
        // Optional: Auto-redirect or just let the toast handle it.
        // The user asked to show a message.
      }
    } catch (e) {
      console.error(e);
      toast.error("Fehler beim Laden des Profils");
    } finally {
      setIsLoading(false);
    }
  }

  return (
    <header className="fixed top-0 left-0 right-0 z-50 glass">
      <nav className="mx-auto flex max-w-7xl items-center justify-between px-6 py-4">
        {/* Left: Logo */}
        <Link href="/" className="flex items-center gap-2 z-50">
          <div className="flex h-8 w-8 items-center justify-center rounded-lg bg-primary/10">
            <Activity className="h-5 w-5 text-primary" />
          </div>
          <span className="text-lg font-semibold text-foreground">
            Trader<span className="text-primary">DNA</span>
          </span>
        </Link>

        {/* Center: Navigation Links */}
        <div className="absolute left-1/2 top-1/2 -translate-x-1/2 -translate-y-1/2 hidden md:flex items-center gap-6">
          <Link
            href="/quiz"
            className="text-sm font-medium text-muted-foreground transition-colors hover:text-foreground"
          >
            Quiz starten
          </Link>
          <Link
            href="/results"
            className="text-sm font-medium text-muted-foreground transition-colors hover:text-foreground"
          >
            Beispielergebnisse
          </Link>
        </div>

        {/* Right: Auth Buttons */}
        <div className="flex items-center gap-4">
          {isLoggedIn ? (
            <>
              <Button onClick={handleProfileClick} variant="ghost" size="icon" disabled={isLoading} title="Mein Profil">
                <User className="h-5 w-5" />
              </Button>
              <Button onClick={handleLogout} variant="ghost">
                Abmelden
              </Button>
            </>
          ) : (
            <>
              <Link href="/login">
                <Button variant="ghost">Anmelden</Button>
              </Link>
              <Link href="/register">
                <Button>Registrieren</Button>
              </Link>
            </>
          )}
        </div>
      </nav>
    </header>
  )
}
