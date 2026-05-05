import axios from 'axios';

const API_BASE_URL = 'http://localhost:8081/api/enlaces';

const enlaceService = {
  crearEnlace: async (urlOriginal, urlImagen, descripcion) => {
    try {
      const response = await axios.post(API_BASE_URL, {
        urlOriginal,
        urlImagen,
        descripcion
      });
      return response.data;
    } catch (error) {
      throw error.response?.data || error.message;
    }
  },

  obtenerTodos: async () => {
    try {
      const response = await axios.get(API_BASE_URL);
      return response.data;
    } catch (error) {
      throw error.response?.data || error.message;
    }
  },

  obtenerDetalles: async (urlAcortada) => {
    try {
      const response = await axios.get(`${API_BASE_URL}/${urlAcortada}/detalles`);
      return response.data;
    } catch (error) {
      throw error.response?.data || error.message;
    }
  },

  redirigir: async (urlAcortada) => {
    try {
      const response = await axios.get(`${API_BASE_URL}/${urlAcortada}/redirect`);
      return response.data;
    } catch (error) {
      throw error.response?.data || error.message;
    }
  }
};

export default enlaceService;
