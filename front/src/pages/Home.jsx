import { Link } from 'react-router-dom';

function Home() {
  return (
    <main className="home">
      <section className="home-hero">
        <figure className="papai-noel">
          <img src="/papai-noel.jpg" alt="Papai Noel João Paulo Aramuni de gorro" />
          <figcaption>Papai Noel João Paulo</figcaption>
        </figure>

        <div className="balao">
          <h1>Ho ho ho! Chegou o amigo secreto da turma!</h1>
          <p>
            Cadastre quem vai participar, faça o sorteio e descubra quem você tirou.
            Ninguém tira a si mesmo, e o segredo fica guardado no back-end Spring Boot.
          </p>
          <div className="home-acoes">
            <Link to="/participantes" className="botao botao-principal">Ver participantes</Link>
            <Link to="/sorteio" className="botao botao-secundario">Ir para o sorteio</Link>
          </div>
        </div>
      </section>

      <section className="home-passos">
        <h2>Como funciona</h2>
        <ol className="passos">
          <li>
            <span className="passo-numero">1</span>
            <strong>Cadastre</strong>
            <p>Inclua o nome de cada participante e uma sugestão de presente.</p>
          </li>
          <li>
            <span className="passo-numero">2</span>
            <strong>Sorteie</strong>
            <p>Com pelo menos 3 pessoas, o Spring Boot faz o sorteio.</p>
          </li>
          <li>
            <span className="passo-numero">3</span>
            <strong>Revele</strong>
            <p>Cada um escolhe o próprio nome e descobre quem tirou. Shhh!</p>
          </li>
        </ol>
      </section>
    </main>
  );
}

export default Home;
