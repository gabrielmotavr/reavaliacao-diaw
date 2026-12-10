import { useEffect, useState } from 'react'
import ParticipanteCard from '../components/ParticipanteCard'
import {
  listarParticipantes,
  adicionarParticipante,
  removerParticipante,
} from '../services/amigoSecretoService'

function Participantes() {
  const [participantes, setParticipantes] = useState([])
  const [carregando, setCarregando] = useState(true)
  const [nome, setNome] = useState('')
  const [sugestao, setSugestao] = useState('')
  const [mensagemSucesso, setMensagemSucesso] = useState('')
  const [mensagemErro, setMensagemErro] = useState('')

  useEffect(() => {
    async function carregar() {
      try {
        const lista = await listarParticipantes()
        setParticipantes(lista)
      } catch (e) {
        setMensagemErro(e.message)
      } finally {
        setCarregando(false)
      }
    }

    carregar()
  }, [])

  async function handleSubmit(evento) {
    evento.preventDefault()
    setMensagemSucesso('')
    setMensagemErro('')

    try {
      const novo = await adicionarParticipante({
        nome: nome.trim(),
        sugestao: sugestao.trim(),
      })
      setParticipantes((atual) => [...atual, novo])
      setNome('')
      setSugestao('')
      setMensagemSucesso(`${novo.nome} foi cadastrado!`)
    } catch (e) {
      setMensagemErro(e.message)
    }
  }

  async function handleRemover(participante) {
    if (!window.confirm(`Remover ${participante.nome} da lista?`)) return

    setMensagemSucesso('')
    setMensagemErro('')

    try {
      await removerParticipante(participante.id)
      setParticipantes((atual) => atual.filter((p) => p.id !== participante.id))
      setMensagemSucesso(`${participante.nome} foi removido.`)
    } catch (e) {
      setMensagemErro(e.message)
    }
  }

  return (
    <main className="pagina">
      <h1>Participantes</h1>

      <form onSubmit={handleSubmit} className="formulario">
        <label>
          Nome
          <input
            id="nome"
            type="text"
            value={nome}
            onChange={(e) => setNome(e.target.value)}
            required
          />
        </label>

        <label>
          Sugestão de presente
          <input
            id="sugestao"
            type="text"
            value={sugestao}
            onChange={(e) => setSugestao(e.target.value)}
          />
        </label>

        <button type="submit" className="botao botao-principal">
          Adicionar participante
        </button>
      </form>

      {mensagemSucesso && <p className="aviso-sucesso">{mensagemSucesso}</p>}
      {mensagemErro && <p className="aviso-erro">{mensagemErro}</p>}

      {carregando ? (
        <p>Carregando participantes...</p>
      ) : (
        <>
          {participantes.length === 0 && <p>Nenhum participante cadastrado ainda.</p>}

          <ul className="grade-participantes">
            {participantes.map((participante) => (
              <li key={participante.id}>
                <ParticipanteCard
                  participante={participante}
                  onRemover={handleRemover}
                />
              </li>
            ))}
          </ul>
        </>
      )}
    </main>
  )
}

export default Participantes
