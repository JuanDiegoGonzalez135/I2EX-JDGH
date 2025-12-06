import { useState } from 'react'
import 'bootstrap/dist/css/bootstrap.min.css';
import { Descuento } from './services/Services';


function App() {
  const [usuario, setUsuario] = useState({ des: "", cant: ""});
  const [result, setResult] = useState();

  const handleSubmit = async (e) => {
    e.preventDefault();
    const res = await Descuento(usuario);
    setResult(res.data);
    console.log(res);
  }

  return (
    <div>
      <nav class="navbar bg-body-tertiary">
        <div class="container-fluid">
          <a class="navbar-brand" href="#">Navbar</a>
        </div>
      </nav>
      <h1>Descuento</h1>
      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label className="form-label">Descuento</label>
          <input
            type="text"
            className="form-control"
            value={usuario.des}
            onChange={(e) => setUsuario({ ...usuario, des: e.target.value })}
            required
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Cantidad </label>
          <input
            type="text"
            className="form-control"
            value={usuario.cant}
            onChange={(e) => setUsuario({ ...usuario, cant: e.target.value })}
            required
          />
        </div>

        <button type="submit" className="btn btn-success me-2">
          Enviar
        </button>
      
      </form>

      {result && (
          <div className="alert alert-info" role="alert">
            Resultado: {result}
          </div>
        )}

    </div>
  )
}

export default App