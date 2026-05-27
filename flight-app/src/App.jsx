import React, { useState, useEffect } from 'react';
import './App.css'; // This imports your new custom UI layout rules!

function App() {
  const API_URL = "http://localhost:53543/api/flights";

  const [flights, setFlights] = useState([]);
  const [form, setForm] = useState({ code: '', carrier: '', source: '', destination: '', cost: '' });

  useEffect(() => { 
    getFlights(); 
  }, []);

  const getFlights = () => {
    fetch(API_URL)
      .then(res => res.json())
      .then(data => setFlights(data))
      .catch(err => console.log(err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.id]: e.target.value });
  };

  const handleSave = (e) => {
    e.preventDefault();
    fetch(API_URL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ ...form, cost: parseFloat(form.cost) })
    }).then(() => {
      setForm({ code: '', carrier: '', source: '', destination: '', cost: '' });
      getFlights();
    });
  };

  const searchCode = () => {
    const c = prompt("Enter Unique Flight Code:");
    if (!c) return;
    fetch(`${API_URL}/${c}`)
      .then(res => {
        if (res.status === 404) return [];
        return res.json().then(data => Array.isArray(data) ? data : [data]);
      })
      .then(data => setFlights(data));
  };

  const searchRoute = () => {
    const s = prompt("Enter Source:");
    const d = prompt("Enter Destination:");
    if (!s || !d) return;
    fetch(`${API_URL}/route?source=${s}&destination=${d}`)
      .then(res => res.json())
      .then(data => setFlights(data));
  };

  const searchPrice = () => {
    const min = prompt("Enter Min Cost:");
    const max = prompt("Enter Max Cost:");
    if (!min || !max) return;
    fetch(`${API_URL}/price?min=${min}&max=${max}`)
      .then(res => res.json())
      .then(data => setFlights(data));
  };

  const searchCarrier = () => {
    const c = prompt("Enter Carrier Name:");
    if (!c) return;
    fetch(`${API_URL}/carrier/${c}`)
      .then(res => res.json())
      .then(data => setFlights(data));
  };

  const deleteFlight = (code) => {
    if (window.confirm(`Are you sure you want to delete flight ${code}?`)) {
      fetch(`${API_URL}/${code}`, { method: 'DELETE' })
        .then(() => getFlights());
    }
  };

  return (
    <div className="dashboard-container">
      <h1>Flight Management Dashboard</h1>

      {/* FORM CARD SECTION */}
      <fieldset className="form-section">
        <legend><h3>Add New Flight Journey</h3></legend>
        <form onSubmit={handleSave} className="flight-form">
          <input type="text" id="code" placeholder="Flight Code (e.g., 6E-202)" value={form.code} onChange={handleChange} required />
          <input type="text" id="carrier" placeholder="Carrier (e.g., IndiGo)" value={form.carrier} onChange={handleChange} required />
          <input type="text" id="source" placeholder="Source Airport" value={form.source} onChange={handleChange} required />
          <input type="text" id="destination" placeholder="Destination Airport" value={form.destination} onChange={handleChange} required />
          <input type="number" id="cost" placeholder="Price (₹)" value={form.cost} onChange={handleChange} required />
          <button type="submit" className="btn-primary">Save Flight</button>
        </form>
      </fieldset>

      {/* CONTROL & FILTER BUTTON ROW */}
      <div className="button-group">
        <button onClick={searchCode} className="btn-filter" style={{ fontWeight: 'bold', borderColor: '#2563eb', color: '#2563eb' }}>Search Code</button>
        <button onClick={searchRoute} className="btn-filter">Search Route</button>
        <button onClick={searchPrice} className="btn-filter">Filter Price</button>
        <button onClick={searchCarrier} className="btn-filter">Search Carrier</button>
        <button onClick={getFlights} className="btn-reset">View All Flights</button>
      </div>

      {/* RENDER TABLE */}
      <table className="data-table">
        <thead>
          <tr>
            <th>Flight Code</th>
            <th>Carrier</th>
            <th>Source</th>
            <th>Destination</th>
            <th>Ticket Price</th>
            <th>Management Action</th>
          </tr>
        </thead>
        <tbody>
          {flights.length === 0 ? (
            <tr><td colSpan="6" className="empty-row">No active flights found matching criteria.</td></tr>
          ) : (
            flights.map(f => (
              <tr key={f.code}>
                <td><strong>{f.code}</strong></td>
                <td>{f.carrier}</td>
                <td>{f.source}</td>
                <td>{f.destination}</td>
                <td>₹{f.cost}</td>
                <td>
                  <button onClick={() => deleteFlight(f.code)} className="btn-delete">Delete</button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}

export default App;