import { BrowserRouter, Routes, Route } from 'react-router-dom'
import './App.css'
import Header from './components/Header'
import Home from './pages/Home'
import Participantes from './pages/Participantes'
import Sorteio from './pages/Sorteio'

function App() {
  return (
    <BrowserRouter>
      <Header />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/participantes" element={<Participantes />} />
        <Route path="/sorteio" element={<Sorteio />} />
      </Routes>

      <footer className="rodape">DIAW 2026, PUC Minas</footer>
    </BrowserRouter>
  )
}

export default App
