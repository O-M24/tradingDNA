"use client"

import { useState } from "react"
import { useRouter } from "next/navigation"
import { Navbar } from "@/components/navbar"
import { Footer } from "@/components/footer"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"
import Link from "next/link"
import { Eye, EyeOff } from "lucide-react"
import { api } from "@/lib/api"
import { toast } from "sonner"

export default function RegisterPage() {
    const router = useRouter()
    const [showPassword, setShowPassword] = useState(false)
    const [showConfirmPassword, setShowConfirmPassword] = useState(false)
    const [firstName, setFirstName] = useState("")
    const [lastName, setLastName] = useState("")
    const [dob, setDob] = useState("")
    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [confirmPassword, setConfirmPassword] = useState("")

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault()

        // if (!firstName.trim()) { toast.error("Vorname ist erforderlich"); return; }
        // if (!lastName.trim()) { toast.error("Nachname ist erforderlich"); return; }
        // if (!dob) { toast.error("Geburtsdatum ist erforderlich"); return; }

        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(email)) { toast.error("Ungültige E-Mail-Adresse"); return; }

        if (password.length < 8) {
            toast.error("Passwort muss mindestens 8 Zeichen lang sein");
            return;
        }

        const passwordRegex = /^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$/;
        if (!passwordRegex.test(password)) {
            toast.error("Passwort muss mindestens 8 Zeichen lang sein und einen Großbuchstaben sowie ein Sonderzeichen enthalten");
            return;
        }

        if (password !== confirmPassword) {
            toast.error("Passwörter stimmen nicht überein")
            return
        }

        try {
            const data = await api.register({
                firstName,
                lastName,
                dob,
                email,
                password
            })
            if (data.token) {
                localStorage.setItem("token", data.token)
                window.dispatchEvent(new Event("auth-change"))
                toast.success("Registrierung erfolgreich!")
                router.push("/")
            }
        } catch (err: any) {
            toast.error(err.message || "Registrierung fehlgeschlagen")
        }
    }

    return (
        <div className="min-h-screen flex flex-col">
            <Navbar />
            <main className="flex-1 flex items-center justify-center pt-28 pb-10 px-4">
                <div className="glass w-full max-w-md p-8 rounded-2xl relative overflow-hidden">
                    {/* Background glow effects matching hero */}
                    <div className="absolute top-0 left-0 w-full h-1 bg-gradient-to-r from-hunter via-architect to-artist opacity-50" />

                    <div className="text-center mb-8">
                        <h1 className="text-2xl font-bold mb-2 text-foreground">Konto erstellen</h1>
                        <p className="text-muted-foreground text-sm">Starten Sie Ihre Reise zur Trading-Meisterschaft</p>
                    </div>

                    <form onSubmit={handleSubmit} className="space-y-4">
                        {/* <div className="grid grid-cols-2 gap-4">
                            <div className="space-y-2">
                                <Label htmlFor="firstname">Vorname</Label>
                                <Input
                                    id="firstname"
                                    placeholder="Max"
                                    value={firstName}
                                    onChange={(e) => setFirstName(e.target.value)}
                                    // required
                                />
                            </div>
                            <div className="space-y-2">
                                <Label htmlFor="lastname">Nachname</Label>
                                <Input
                                    id="lastname"
                                    placeholder="Mustermann"
                                    value={lastName}
                                    onChange={(e) => setLastName(e.target.value)}
                                    // required
                                />
                            </div>
                        </div>

                        <div className="space-y-2">
                            <Label htmlFor="dob">Geburtsdatum</Label>
                            <Input
                                id="dob"
                                type="date"
                                value={dob}
                                onChange={(e) => setDob(e.target.value)}
                                // required
                            />
                        </div> */}

                        <div className="space-y-2">
                            <Label htmlFor="email">E-Mail</Label>
                            <Input
                                id="email"
                                type="email"
                                placeholder="max@beispiel.de"
                                value={email}
                                onChange={(e) => setEmail(e.target.value)}
                                required
                            />
                        </div>

                        <div className="space-y-2">
                            <Label htmlFor="password">Passwort</Label>
                            <div className="relative">
                                <Input
                                    id="password"
                                    type={showPassword ? "text" : "password"}
                                    value={password}
                                    onChange={(e) => setPassword(e.target.value)}
                                    required
                                    className="pr-10"
                                />
                                <Button
                                    type="button"
                                    variant="ghost"
                                    size="icon"
                                    className="absolute right-0 top-0 h-full px-3 py-2 hover:bg-transparent"
                                    onClick={() => setShowPassword(!showPassword)}
                                >
                                    {showPassword ? <EyeOff className="h-4 w-4" /> : <Eye className="h-4 w-4" />}
                                </Button>
                            </div>
                        </div>

                        <div className="space-y-2">
                            <Label htmlFor="confirmPassword">Passwort wiederholen</Label>
                            <div className="relative">
                                <Input
                                    id="confirmPassword"
                                    type={showConfirmPassword ? "text" : "password"}
                                    value={confirmPassword}
                                    onChange={(e) => setConfirmPassword(e.target.value)}
                                    required
                                    className="pr-10"
                                />
                                <Button
                                    type="button"
                                    variant="ghost"
                                    size="icon"
                                    className="absolute right-0 top-0 h-full px-3 py-2 hover:bg-transparent"
                                    onClick={() => setShowConfirmPassword(!showConfirmPassword)}
                                >
                                    {showConfirmPassword ? <EyeOff className="h-4 w-4" /> : <Eye className="h-4 w-4" />}
                                </Button>
                            </div>
                        </div>

                        <Button className="w-full mt-6" type="submit">
                            Registrieren
                        </Button>
                    </form>

                    <div className="mt-6 text-center text-sm text-muted-foreground">
                        Bereits ein Konto?{" "}
                        <Link href="/login" className="text-primary hover:underline transition-colors">
                            Anmelden
                        </Link>
                    </div>
                </div>
            </main>
            <Footer />
        </div>
    )
}
