function ParticipanteCard({ participante, onRemover }) {
  const { nome, sugestao } = participante
  const inicial = nome.charAt(0).toUpperCase()

  return (
    <article className="card">
      <span className="avatar">{inicial}</span>

      <div className="participante-info">
        <strong>{nome}</strong>
        <p>{sugestao ? `Sugestão: ${sugestao}` : 'Sem sugestão, pode surpreender!'}</p>
      </div>

      {onRemover && (
        <button
          type="button"
          className="botao botao-secundario"
          onClick={() => onRemover(participante)}
        >
          Remover
        </button>
      )}
    </article>
  )
}

export default ParticipanteCard
