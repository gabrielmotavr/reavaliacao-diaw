import { useEffect, useState } from 'react';
import { NavLink } from 'react-router-dom';
import { verificarStatus } from '../services/statusService';

function Header() {
  const [apiOnline, setApiOnline] = useState(null);

  useEffect(() => {
    let ativo = true;

    async function checar() {
      const online = await verificarStatus();
      if (ativo) setApiOnline(online);
    }

    checar();
    const intervalo = setInterval(checar, 5000);

    return () => {
      ativo = false;
      clearInterval(intervalo);
    };
  }, []);

  let textoStatus = 'Verificando API...';
  if (apiOnline === true) textoStatus = 'API online';
  if (apiOnline === false) textoStatus = 'API offline';

  return (
    <header className="topo">
      <NavLink to="/" className="topo-marca">
        <img src="/presente.svg" alt="Presente" className="topo-logo" />
        <span className="topo-titulo">Amigo Secreto 2026</span>
      </NavLink>

      <nav className="topo-menu">
        <NavLink to="/" end>Início</NavLink>
        <NavLink to="/participantes">Participantes</NavLink>
        <NavLink to="/sorteio">Sorteio</NavLink>
      </nav>

      <span
        className={`status-api ${apiOnline ? 'status-online' : 'status-offline'}`}
        title="Situação do back-end Spring Boot (http://localhost:8080/api/status)"
      >
        <span className="status-bolinha" />
        {textoStatus}
      </span>
    </header>
  );
}

export default Header;
