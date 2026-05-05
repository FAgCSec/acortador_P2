import React, { useState } from 'react';
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';
import CrearEnlace from './pages/CrearEnlace';
import ListadoEnlaces from './pages/ListadoEnlaces';
import './App.css';

function App() {
  const [activeTab, setActiveTab] = useState('crear');

  return (
    <BrowserRouter>
      <div className="app-container">
        <nav className="navbar">
          <div className="nav-content">
            <h2 className="nav-brand">🔗 Acortador de Enlaces</h2>
            <ul className="nav-links">
              <li>
                <Link
                  to="/"
                  onClick={() => setActiveTab('crear')}
                  className={`nav-link ${activeTab === 'crear' ? 'active' : ''}`}
                >
                  ✏️ Crear Enlace
                </Link>
              </li>
              <li>
                <Link
                  to="/listado"
                  onClick={() => setActiveTab('listado')}
                  className={`nav-link ${activeTab === 'listado' ? 'active' : ''}`}
                >
                  📊 Listado
                </Link>
              </li>
            </ul>
          </div>
        </nav>

        <main className="main-content">
          <Routes>
            <Route path="/" element={<CrearEnlace />} />
            <Route path="/listado" element={<ListadoEnlaces />} />
          </Routes>
        </main>

        <footer className="footer">
          <p>© 2024 Acortador de Enlaces | Arquitectura Hexagonal</p>
        </footer>
      </div>
    </BrowserRouter>
  );
}

export default App;
