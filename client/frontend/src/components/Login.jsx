import { useState } from 'react'

export default function Login({ onLogin }) {
  const [name, setName] = useState('')

  return (
    <div>
      <h2>Login</h2>
      <p>Jucatori</p>
      <input value={name} onChange={(e) => setName(e.target.value)} placeholder="nume" />
      <button onClick={() => onLogin(name)}>Login</button>
    </div>
  )
}