"use client"

import {
  Radar,
  RadarChart,
  PolarGrid,
  PolarAngleAxis,
  ResponsiveContainer,
} from "recharts"

interface ArchetypeRadarProps {
  scores: {
    hunter: number
    architect: number
    artist: number
    guardian: number
  }
}

const ARCHETYPE_COLORS = {
  hunter: "#ef4444",
  architect: "#3b82f6",
  artist: "#eab308",
  guardian: "#22c55e",
}

export function ArchetypeRadar({ scores }: ArchetypeRadarProps) {
  const data = [
    {
      archetype: "Hunter",
      value: scores.hunter,
      fullMark: 7,
      fill: ARCHETYPE_COLORS.hunter,
    },
    {
      archetype: "Architect",
      value: scores.architect,
      fullMark: 7,
      fill: ARCHETYPE_COLORS.architect,
    },
    {
      archetype: "Artist",
      value: scores.artist,
      fullMark: 7,
      fill: ARCHETYPE_COLORS.artist,
    },
    {
      archetype: "Guardian",
      value: scores.guardian,
      fullMark: 7,
      fill: ARCHETYPE_COLORS.guardian,
    },
  ]

  return (
    <div className="h-[350px] w-full">
      <ResponsiveContainer width="100%" height="100%">
        <RadarChart cx="50%" cy="50%" outerRadius="75%" data={data}>
          <PolarGrid
            stroke="hsl(217, 33%, 25%)"
            strokeDasharray="3 3"
          />
          <PolarAngleAxis
            dataKey="archetype"
            tick={({ x, y, payload }) => {
              const color =
                ARCHETYPE_COLORS[
                payload.value.toLowerCase() as keyof typeof ARCHETYPE_COLORS
                ] || "#94a3b8"
              return (
                <text
                  x={x}
                  y={y}
                  textAnchor="middle"
                  dominantBaseline="central"
                  fill={color}
                  fontSize={13}
                  fontWeight={600}
                >
                  {payload.value}
                </text>
              )
            }}
          />
          <Radar
            name="Punktzahl"
            dataKey="value"
            stroke="#3b82f6"
            fill="#3b82f6"
            fillOpacity={0.15}
            strokeWidth={2}
          />
        </RadarChart>
      </ResponsiveContainer>
    </div>
  )
}
