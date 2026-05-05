import React, { useState, useEffect } from 'react';
import enlaceService from '../services/enlaceService';
import './ListadoEnlaces.css';

function ListadoEnlaces() {
  const [enlaces, setEnlaces] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    cargarEnlaces();
  }, []);

  const cargarEnlaces = async () => {
    setLoading(true);
    setError('');
    try {
      const resultado = await enlaceService.obtenerTodos();
      setEnlaces(resultado);
    } catch (err) {
      setError('Error al cargar los enlaces');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  const copiarEnlace = (enlaceAcortado) => {
    const enlaceCompleto = `http://localhost:8081/api/enlaces/${enlaceAcortado}/redirect`;
    navigator.clipboard.writeText(enlaceCompleto).then(() => {
      alert('¡Enlace copiado al portapapeles!');
    });
  };

  const abrirEnlace = (enlaceAcortado) => {
    const enlaceCompleto = `http://localhost:8081/api/enlaces/${enlaceAcortado}/redirect`;
    window.open(enlaceCompleto, '_blank');
  };

  return (
    <div className="listado-enlaces-container">
      <div className="listado-enlaces-card">
        <h1>📊 Listado de Enlaces</h1>
        <p className="subtitle">Todos tus enlaces acortados</p>

        <div className="actions">
          <button className="btn-recargar" onClick={cargarEnlaces} disabled={loading}>
            🔄 Recargar
          </button>
        </div>

        {error && <div className="error-message">{error}</div>}

        {loading ? (
          <div className="loading">Cargando enlaces...</div>
        ) : enlaces.length === 0 ? (
          <div className="empty-state">
            <p>No hay enlaces creados aún</p>
            <small>Ve a "Crear Enlace" para empezar</small>
          </div>
        ) : (
          <div className="tabla-responsive">
            <table className="tabla-enlaces">
              <thead>
                <tr>
                  <th>Imagen</th>
                  <th>URL Original</th>
                  <th>Enlace Acortado</th>
                  <th>Descripción</th>
                  <th>Accesos</th>
                  <th>Acciones</th>
                </tr>
              </thead>
              <tbody>
                {enlaces.map((enlace) => (
                  <tr key={enlace.id} className="tabla-fila">
                    <td className="col-imagen">
                      <img
                        src={enlace.urlImagen}
                        alt="preview"
                        className="imagen-preview"
                        onError={(e) => {
                          e.target.src = 'data:image/svg+xml,%3Csvg xmlns="http://www.w3.org/2000/svg" width="40" height="40"%3E%3Crect fill="%23e0e0e0" width="40" height="40"/%3E%3Ctext x="50%25" y="50%25" text-anchor="middle" dy=".3em" fill="%23999" font-size="20"%3E?%3C/text%3E%3C/svg%3E';
                        }}
                      />
                    </td>
                    <td className="col-url-original">
                      <a href={enlace.urlOriginal} target="_blank" rel="noopener noreferrer" title={enlace.urlOriginal}>
                        {enlace.urlOriginal.substring(0, 50)}...
                      </a>
                    </td>
                    <td className="col-enlace-acortado">
                      <code>{enlace.urlAcortada}</code>
                    </td>
                    <td className="col-descripcion">
                      {enlace.descripcion.substring(0, 40)}...
                    </td>
                    <td className="col-accesos">
                      <span className="badge">{enlace.numeroAccesos}</span>
                    </td>
                    <td className="col-acciones">
                      <button
                        className="btn-accion btn-copiar-sm"
                        onClick={() => copiarEnlace(enlace.urlAcortada)}
                        title="Copiar"
                      >
                        📋
                      </button>
                      <button
                        className="btn-accion btn-abrir"
                        onClick={() => abrirEnlace(enlace.urlAcortada)}
                        title="Abrir"
                      >
                        🔗
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

export default ListadoEnlaces;
