import React, { useState, useRef, useEffect } from 'react';
import axios from 'axios';

function App() {
  const [tipoDoc, setTipoDoc] = useState('nota');
  const [formato, setFormato] = useState('json');
  const [nome, setNome] = useState('');
  const [status, setStatus] = useState('');
  const [carregando, setCarregando] = useState(false);
  const [conteudoPdf, setConteudoPdf] = useState(''); // Armazena o texto real do PDF
  const canvasRef = useRef(null);

  // Desenha no Canvas apenas quando o conteúdo do PDF muda
  useEffect(() => {
    if (formato === 'pdf' && conteudoPdf) {
      desenharPreview();
    }
  }, [conteudoPdf]);

  const desenharPreview = () => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');

    // Configuração do fundo (Simulando uma folha A4)
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    ctx.fillStyle = "#ffffff";
    ctx.fillRect(0, 0, canvas.width, canvas.height);

    // Estilização do texto vindo do Java
    ctx.fillStyle = "#2c3e50";
    ctx.font = "14px Courier New"; // Fonte monoespaçada para manter a formatação do GeradorPDF

    const linhas = conteudoPdf.split('\n');
    let y = 40;
    linhas.forEach(linha => {
      ctx.fillText(linha, 30, y);
      y += 20;
    });
  };

  const executarBridge = async () => {
    if (!nome) { alert("Digite o nome!"); return; }
    setCarregando(true);
    setStatus("");

    try {
      const response = await axios.get(`http://localhost:8080/api/documentos/gerar`, {
        params: { tipoDoc, formato, nome },
        responseType: 'blob'
      });

      // Transforma o Blob em texto para o Canvas conseguir ler
      const textoReal = await response.data.text();

      if (formato === 'pdf') {
        setConteudoPdf(textoReal);
        setStatus("PDF Gerado! Visualize abaixo e clique em imprimir.");
      } else {
        // Download direto para JSON, HTML e TXT
        const url = window.URL.createObjectURL(new Blob([response.data]));
        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', `${tipoDoc}.${formato}`);
        document.body.appendChild(link);
        link.click();
        link.remove();
        setStatus(`Arquivo .${formato} baixado com sucesso.`);
      }
    } catch (e) {
      console.error(e);
      setStatus("Erro na comunicação com o Java.");
    } finally {
      setCarregando(false);
    }
  };

  const imprimirPdf = () => {
    window.print();
  };

  return (
    <div style={styles.container}>
      <div style={styles.card} className="no-print">
        <h2 style={styles.title}>Sistema Bridge <span style={styles.subtitle}>Gerador de Arquivos</span></h2>

        <div style={styles.inputGroup}>
          <label style={styles.label}>Nome do Cliente</label>
          <input style={styles.input} value={nome} onChange={(e) => setNome(e.target.value)} placeholder="Digite o nome..." />
        </div>

        <div style={styles.row}>
          <div style={{flex: 1, marginRight: '10px'}}>
            <label style={styles.label}>TIPO DE DOCUMENTO</label>
            <select style={styles.select} value={tipoDoc} onChange={(e) => setTipoDoc(e.target.value)}>
              <option value="nota">Nota Fiscal</option>
              <option value="relatorio">Relatório</option>
              <option value="proposta">Proposta</option>
              <option value="contrato">Contrato</option>
            </select>
          </div>

          <div style={{flex: 1}}>
            <label style={styles.label}>Gerador</label>
            <select style={styles.select} value={formato} onChange={(e) => {
              setFormato(e.target.value);
              setConteudoPdf(''); // Limpa o preview ao mudar de formato
            }}>
              <option value="json">JSON</option>
              <option value="html">HTML</option>
              <option value="txt">TXT</option>
              <option value="pdf">PDF</option>
            </select>
          </div>
        </div>

        <button style={carregando ? styles.btnDisabled : styles.btn} onClick={executarBridge} disabled={carregando}>
          {carregando ? "Processando no Java..." : "GERAR CONTEÚDO"}
        </button>

        {status && <p style={styles.status}>{status}</p>}

        {/* Botão de Impressão aparece apenas se houver PDF gerado */}
        {formato === 'pdf' && conteudoPdf && (
          <button onClick={imprimirPdf} style={styles.btnPrint}>
            SALVAR PDF
          </button>
        )}
      </div>

      {/* Preview Condicional: Só aparece se for PDF */}
      {formato === 'pdf' && conteudoPdf && (
        <div style={styles.previewContainer}>
          <canvas ref={canvasRef} width="500" height="600" style={styles.canvas} />
        </div>
      )}

      <style>{`
        @media print {
          .no-print { display: none !important; }
          body { background: white; }
          canvas {
            visibility: visible;
            position: absolute;
            left: 0;
            top: 0;
            width: 100%;
            border: none;
          }
        }
      `}</style>
    </div>
  );
}

const styles = {
  container: { backgroundColor: '#2c3e50', minHeight: '100vh', display: 'flex', flexDirection: 'column', justifyContent: 'center', alignItems: 'center', fontFamily: 'Arial', padding: '20px' },
  card: { backgroundColor: '#fff', padding: '30px', borderRadius: '12px', width: '450px', boxShadow: '0 10px 25px rgba(0,0,0,0.3)', zIndex: 2 },
  title: { margin: '0 0 5px 0', color: '#333', textAlign: 'center' },
  subtitle: { fontSize: '14px', color: '#3498db', display: 'block', fontWeight: 'normal' },
  inputGroup: { marginBottom: '15px' },
  label: { fontSize: '11px', fontWeight: 'bold', color: '#999', textTransform: 'uppercase', display: 'block', marginBottom: '5px' },
  input: { width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #ddd', boxSizing: 'border-box' },
  row: { display: 'flex', marginBottom: '15px' },
  select: { width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #ddd', backgroundColor: '#fff' },
  btn: { width: '100%', padding: '12px', backgroundColor: '#3498db', color: '#fff', border: 'none', borderRadius: '6px', fontWeight: 'bold', cursor: 'pointer' },
  btnDisabled: { width: '100%', padding: '12px', backgroundColor: '#ccc', color: '#fff', border: 'none', borderRadius: '6px' },
  status: { fontSize: '13px', color: '#27ae60', textAlign: 'center', marginTop: '10px' },
  previewContainer: { marginTop: '30px', textAlign: 'center' },
  canvas: { backgroundColor: '#fff', borderRadius: '4px', boxShadow: '0 0 15px rgba(0,0,0,0.2)', border: '1px solid #999' },
  btnPrint: { width: '100%', marginTop: '15px', padding: '12px', backgroundColor: '#e67e22', color: '#fff', border: 'none', borderRadius: '6px', cursor: 'pointer', fontWeight: 'bold' }
};

export default App;