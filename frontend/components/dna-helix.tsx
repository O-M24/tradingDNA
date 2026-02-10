"use client"

import { useEffect, useRef } from "react"

export function DnaHelix() {
  const canvasRef = useRef<HTMLCanvasElement>(null)

  useEffect(() => {
    const canvas = canvasRef.current
    if (!canvas) return

    const ctx = canvas.getContext("2d")
    if (!ctx) return

    let animationId: number
    let time = 0

    const colors = [
      "hsl(0, 90%, 60%)",
      "hsl(217, 91%, 60%)",
      "hsl(45, 100%, 60%)",
      "hsl(142, 71%, 45%)",
    ]

    const resize = () => {
      canvas.width = canvas.offsetWidth * window.devicePixelRatio
      canvas.height = canvas.offsetHeight * window.devicePixelRatio
      ctx.scale(window.devicePixelRatio, window.devicePixelRatio)
    }

    resize()
    window.addEventListener("resize", resize)

    const animate = () => {
      const w = canvas.offsetWidth
      const h = canvas.offsetHeight
      ctx.clearRect(0, 0, w, h)

      const centerX = w / 2
      const centerY = h / 2
      const amplitude = Math.min(w, h) * 0.18
      const verticalSpacing = 20
      const numPoints = 24

      for (let i = 0; i < numPoints; i++) {
        const y = centerY - ((numPoints / 2) * verticalSpacing) + i * verticalSpacing
        const phase = time + i * 0.3
        const x1 = centerX + Math.sin(phase) * amplitude
        const x2 = centerX - Math.sin(phase) * amplitude

        const colorIndex = i % colors.length
        const depth1 = (Math.sin(phase) + 1) / 2
        const depth2 = (Math.sin(phase + Math.PI) + 1) / 2

        // Connection line
        ctx.beginPath()
        ctx.moveTo(x1, y)
        ctx.lineTo(x2, y)
        ctx.strokeStyle = `hsla(217, 33%, 40%, ${0.15 + depth1 * 0.1})`
        ctx.lineWidth = 1
        ctx.stroke()

        // Strand 1 dot
        ctx.beginPath()
        ctx.arc(x1, y, 3 + depth1 * 3, 0, Math.PI * 2)
        ctx.fillStyle = colors[colorIndex]
        ctx.globalAlpha = 0.3 + depth1 * 0.7
        ctx.fill()
        ctx.globalAlpha = 1

        // Strand 2 dot
        ctx.beginPath()
        ctx.arc(x2, y, 3 + depth2 * 3, 0, Math.PI * 2)
        ctx.fillStyle = colors[(colorIndex + 2) % colors.length]
        ctx.globalAlpha = 0.3 + depth2 * 0.7
        ctx.fill()
        ctx.globalAlpha = 1
      }

      // Strand lines
      ctx.beginPath()
      for (let i = 0; i < numPoints; i++) {
        const y = centerY - ((numPoints / 2) * verticalSpacing) + i * verticalSpacing
        const phase = time + i * 0.3
        const x = centerX + Math.sin(phase) * amplitude
        if (i === 0) ctx.moveTo(x, y)
        else ctx.lineTo(x, y)
      }
      ctx.strokeStyle = "hsla(0, 90%, 60%, 0.15)"
      ctx.lineWidth = 1.5
      ctx.stroke()

      ctx.beginPath()
      for (let i = 0; i < numPoints; i++) {
        const y = centerY - ((numPoints / 2) * verticalSpacing) + i * verticalSpacing
        const phase = time + i * 0.3
        const x = centerX - Math.sin(phase) * amplitude
        if (i === 0) ctx.moveTo(x, y)
        else ctx.lineTo(x, y)
      }
      ctx.strokeStyle = "hsla(217, 91%, 60%, 0.15)"
      ctx.lineWidth = 1.5
      ctx.stroke()

      time += 0.015
      animationId = requestAnimationFrame(animate)
    }

    animate()

    return () => {
      window.removeEventListener("resize", resize)
      cancelAnimationFrame(animationId)
    }
  }, [])

  return (
    <canvas
      ref={canvasRef}
      className="h-full w-full"
      style={{ width: "100%", height: "100%" }}
    />
  )
}
