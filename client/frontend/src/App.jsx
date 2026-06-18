import { login, WS_URL } from './api'
import Login from './components/Login'
import Notifications from './components/Notifications'
import { useEffect, useRef, useState } from 'react'

function App() {
  const [player, setPlayer] = useState(null)
  const [wsReady, setWsReady] = useState(false)
  const [error, setError] = useState('')
  const [messages, setMessages] = useState([])
  const [gameId, setGameId] = useState(null)

  const gameIdRef = useRef(null)
  const playerRef = useRef(null)
  const wsRef = useRef(null)

  const addLog = (msg) => {
    setMessages(prev => [...prev, msg])
  }

  const handleLogin = async (name) => {
    const result = await login(name)
    if (result) {
      setPlayer(result)
      playerRef.current = result

      const ws = new WebSocket(WS_URL)
      wsRef.current = ws

      ws.onopen = () => { setWsReady(true); addLog('WebSocket conectat') }
      ws.onmessage = (event) => {
        const n = JSON.parse(event.data)
        addLog('NOTIFICARE: ' + JSON.stringify(n))
        if (n.gameId) {
          gameIdRef.current = n.gameId
          setGameId(n.gameId)
        }
        if (n.type === 'GAME_STARTED' || n.type === 'ROUND_STARTED') {
          // fetchRundaCurenta(n.gameId)
        }
        if (n.type === 'GAME_FINISHED') {
          // fetchClasament(n.gameId)
        }
      }
      ws.onclose = () => { setWsReady(false); addLog('WebSocket inchis') }
    } else {
      setError('Login esuat!')
    }
  }

  useEffect(() => {
    return () => wsRef.current?.close()
  }, [])

   const handleLogout = () => {
    wsRef.current?.close()
    wsRef.current = null
    playerRef.current = null
    gameIdRef.current = null
    setPlayer(null)
    setGameId(null)
    setMessages([])
    setWsReady(false)
    setError('')
  }

  useEffect(() => {
    return () => wsRef.current?.close()
  }, [])

  return (
    <div>
      <h1>Joc</h1>
      <p>WebSocket: <b>{wsReady ? 'conectat' : 'neconectat'}</b></p>
      {error && <p style={{ color: 'red' }}>{error}</p>}

      {!player && <Login onLogin={handleLogin} />}

      {player && (
        <>
          <p>Logat: <b>{player.name}</b></p>
          <button onClick={handleLogout}>Logout</button>
          <hr />
        </>
      )}
      <hr />
      <Notifications messages={messages} />
    </div>
  )
}

export default App