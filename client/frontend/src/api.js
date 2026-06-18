const API = 'http://localhost:8080'

export const WS_URL = 'ws://localhost:8080/chatws'

export async function login(name) {
  const res = await fetch(`${API}/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name })
  })
  if (!res.ok) return null
  return res.json()
}