import React, { useState } from 'react'

export default function App() {
  const [city, setCity] = useState('Delhi')
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const fetchWeather = async (e) => {
    e.preventDefault()
    setLoading(true); setError(null); setData(null)
    try {
      const res = await fetch(`/api/weather?city=${encodeURIComponent(city)}`)
      const json = await res.json()
      if (!res.ok || json.error) {
        throw new Error(json.error || 'Request failed')
      }
      setData(json)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div style={{ fontFamily: 'system-ui, Arial', maxWidth: 600, margin: '40px auto', padding: 24 }}>
      <h1>Weather App</h1>
      <form onSubmit={fetchWeather} style={{ display: 'flex', gap: 8 }}>
        <input
          value={city}
          onChange={(e) => setCity(e.target.value)}
          placeholder="Enter city..."
          style={{ flex: 1, padding: 10, borderRadius: 8, border: '1px solid #ccc' }}
        />
        <button type="submit" style={{ padding: '10px 16px', borderRadius: 8 }}>Get</button>
      </form>

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: 'crimson' }}>Error: {error}</p>}
      {data && (
        <div style={{ marginTop: 16, padding: 16, border: '1px solid #eee', borderRadius: 12 }}>
          <h2>{data.city}, {data.country}</h2>
          <p style={{ fontSize: 24, margin: '8px 0' }}>{Math.round(data.temp)}°C</p>
          <p>{data.description}</p>
          <div style={{ display: 'flex', gap: 16 }}>
            <div>Feels: {Math.round(data.feelsLike)}°C</div>
            <div>Humidity: {data.humidity}%</div>
            <div>Wind: {data.windSpeed} m/s</div>
          </div>
        </div>
      )}
      <p style={{ marginTop: 24, color: '#666' }}>Backend at <code>http://localhost:8080</code> (proxied via Vite)</p>
    </div>
  )
}
