import { useEffect, useState } from 'react'
import ParticipanteCard from '../components/ParticipanteCard'
import {
  listarParticipantes,
  obterStatusSorteio,
  realizarSorteio,
  revelarAmigo,
} from '../services/amigoSecretoService'

function Sorteio() {
  const [status, setStatus] = useState(null)
  const [participantes, setParticipantes] = useState([])
  const [carregando, setCarregando] = useState(true)
  const [idSelecionado, setIdSelecionado] = useState('')
  const [revelacao, setRevelacao] = useState(null)
  const [mensagemErro, setMensagemErro] = useState('')

  useEffect(() => {
    async function carregar() {
      try {
        const [situacao, lista] = await Promise.all([
          obterStatusSorteio(),
          listarParticipantes(),
        ])
        setStatus(situacao)
        setParticipantes(lista)
      } catch (e) {
        setMensagemErro(e.message)
      } finally {
        setCarregando(false)
      }
    }

    carregar()
  }, [])

  async function handleRealizarSorteio() {
    if (status?.realizado && !window.confirm('Refazer o sorteio? O resultado atual será substituído.')) {
      return
    }

    setMensagemErro('')

    try {
      const novoStatus = await realizarSorteio()
      setStatus(novoStatus)
      setRevelacao(null)
      setIdSelecionado('')
    } catch (e) {
      setMensagemErro(e.message)
    }
  }

  async function handleRevelar(evento) {
    evento.preventDefault()
    setMensagemErro('')

    try {
      const resultado = await revelarAmigo(Number(idSelecionado))
      setRevelacao(resultado)
    } catch (e) {
      setMensagemErro(e.message)
    }
  }

  function handleEsconder() {
    setRevelacao(null)
    setIdSelecionado('')
  }

  return (
    <main className="pagina">
      <h1>Sorteio</h1>

      {carregando && <p>Carregando...</p>}

      {status && (
        <p>
          {status.realizado
            ? `Sorteio realizado em ${status.dataHora}...`
            : 'O sorteio ainda não foi realizado...'}
        </p>
      )}

      <button
        type="button"
        className="botao botao-principal"
        onClick={handleRealizarSorteio}
        disabled={carregando}
      >
        {status?.realizado ? 'Refazer sorteio' : 'Realizar sorteio'}
      </button>

      {mensagemErro && <p className="aviso-erro">{mensagemErro}</p>}

      {status?.realizado && (
        <section className="revelacao">
          <h2>Quem eu tirei?</h2>

          {revelacao ? (
            <div className="revelacao-resultado">
              <p>
                <strong>{revelacao.participante.nome}</strong>, seu amigo secreto é:
              </p>

              <ParticipanteCard participante={revelacao.amigo} />

              <button
                type="button"
                className="botao botao-secundario"
                onClick={handleEsconder}
              >
                Esconder e passar a vez
              </button>
            </div>
          ) : (
            <form onSubmit={handleRevelar} className="formulario-revelar">
              <select
                value={idSelecionado}
                onChange={(e) => setIdSelecionado(e.target.value)}
                required
              >
                <option value="">Escolha o seu nome</option>
                {participantes.map((participante) => (
                  <option key={participante.id} value={participante.id}>
                    {participante.nome}
                  </option>
                ))}
              </select>

              <button
                type="submit"
                className="botao botao-principal"
                disabled={!idSelecionado}
              >
                Revelar
              </button>
            </form>
          )}
        </section>
      )}
    </main>
  )
}

export default Sorteio
