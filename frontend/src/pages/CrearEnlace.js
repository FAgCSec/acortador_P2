import React, { useState } from 'react';
import enlaceService from '../services/enlaceService';
import './CrearEnlace.css';

function CrearEnlace() {
  const [formData, setFormData] = useState({
    urlOriginal: '',
    urlImagen: '',
    descripcion: ''
  });

  const [enlaceGenerado, setEnlaceGenerado] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const validarDatos = () => {
    setError('');

    if (!formData.urlOriginal.trim()) {
      setError('La URL original es requerida');
      return false;
    }

    if (!formData.urlOriginal.startsWith('http://') && !formData.urlOriginal.startsWith('https://')) {
      setError('La URL original debe comenzar con http:// o https://');
      return false;
    }

    if (!formData.urlImagen.trim()) {
      setError('La URL de imagen es requerida');
      return false;
    }

    if (!formData.urlImagen.startsWith('http://') && !formData.urlImagen.startsWith('https://')) {
      setError('La URL de imagen debe ser válida');
      return false;
    }

    if (!formData.descripcion.trim()) {
      setError('La descripción es requerida');
      return false;
    }

    const palabras = formData.descripcion.trim().split(/\s+/);
    if (palabras.length < 5) {
      setError('La descripción debe tener mínimo 5 palabras');
      return false;
    }

    if (formData.descripcion.length > 500) {
      setError('La descripción no puede exceder 500 caracteres');
      return false;
    }

    return true;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validarDatos()) {
      return;
    }

    setLoading(true);
    setSuccess('');
    setError('');
    setEnlaceGenerado('');

    try {
      const resultado = await enlaceService.crearEnlace(
        formData.urlOriginal,
        formData.urlImagen,
        formData.descripcion
      );

      const enlaceCorto = `http://localhost:8081/api/enlaces/${resultado.urlAcortada}/redirect`;
      setEnlaceGenerado(resultado.urlAcortada);
      setSuccess('¡Enlace creado exitosamente!');
      
      // Mostrar el enlace acortado en el campo de URL Original
      setFormData({
        urlOriginal: enlaceCorto,
        urlImagen: '',
        descripcion: ''
      });

    } catch (err) {
      setError(err.mensaje || 'Error al crear el enlace');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  const copiarAlPortapapeles = () => {
    const enlaceCompleto = `http://localhost:8081/api/enlaces/${enlaceGenerado}/redirect`;
    navigator.clipboard.writeText(enlaceCompleto).then(() => {
      alert('¡Enlace copiado al portapapeles!');
    });
  };

  return (
    <div className="crear-enlace-container">
      <div className="crear-enlace-card">
        <h1>🔗 Acortador de Enlaces</h1>
        <p className="subtitle">Crea enlaces cortos y compartibles</p>

        <form onSubmit={handleSubmit} className="form-crear">
          <div className="form-group">
            <label htmlFor="urlOriginal">URL Original*</label>
            <input
              type="url"
              id="urlOriginal"
              name="urlOriginal"
              value={formData.urlOriginal}
              onChange={handleChange}
              placeholder="https://ejemplo.com/enlace/muy/largo"
              disabled={loading}
            />
            <small>Debe comenzar con http:// o https://</small>
          </div>

          <div className="form-group">
            <label htmlFor="urlImagen">URL de Imagen*</label>
            <input
              type="url"
              id="urlImagen"
              name="urlImagen"
              value={formData.urlImagen}
              onChange={handleChange}
              placeholder="https://ejemplo.com/imagen.jpg"
              disabled={loading}
            />
            <small>Imagen que representará el enlace</small>
          </div>

          <div className="form-group">
            <label htmlFor="descripcion">
              Descripción* 
              <span className="char-count">
                ({formData.descripcion.length}/500)
              </span>
            </label>
            <textarea
              id="descripcion"
              name="descripcion"
              value={formData.descripcion}
              onChange={handleChange}
              placeholder="Escribe una descripción de al menos 5 palabras..."
              rows="4"
              disabled={loading}
              maxLength="500"
            />
            <small>Mínimo 5 palabras, máximo 500 caracteres</small>
          </div>

          {error && <div className="error-message">{error}</div>}
          {success && <div className="success-message">{success}</div>}

          <button type="submit" className="btn-acortar" disabled={loading}>
            {loading ? 'Creando...' : 'ACORTAR'}
          </button>
        </form>

        {enlaceGenerado && (
          <div className="resultado-container">
            <h2>✅ ¡Enlace Creado!</h2>
            <div className="resultado-box">
              <label>Enlace Acortado:</label>
              <div className="enlace-display">
                <input
                  type="text"
                  value={`http://localhost:8080/api/enlaces/${enlaceGenerado}/redirect`}
                  readOnly
                />
                <button
                  type="button"
                  className="btn-copiar"
                  onClick={copiarAlPortapapeles}
                >
                  📋 Copiar
                </button>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

export default CrearEnlace;
