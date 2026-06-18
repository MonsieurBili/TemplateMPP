export default function Notifications({ messages }) {
  return (
    <div>
      <h2>Notificari (WebSocket)</h2>
      <ul>
        {messages.map((m, i) => <li key={i}>{m}</li>)}
      </ul>
    </div>
  )
}