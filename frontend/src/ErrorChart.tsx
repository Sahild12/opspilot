import { type ErrorPoint } from "./api";

export default function ErrorChart({ points }: { points: ErrorPoint[] }) {
  const max = Math.max(10, ...points.map((p) => p.errors));
  const w = 600, h = 120;
  const step = points.length > 1 ? w / (points.length - 1) : w;

  const line = points
    .map((p, i) => `${i * step},${h - (p.errors / max) * h}`)
    .join(" ");

  return (
    <section className="panel">
      <h3>Errors per minute (last 30 min)</h3>
      <svg viewBox={`0 0 ${w} ${h}`} width="100%" height="140" preserveAspectRatio="none">
        <polyline points={line} fill="none" stroke="#ff7b72" strokeWidth="2" />
      </svg>
      <small className="muted">Peak: {max} errors/min</small>
    </section>
  );
}